package com.wizardg.funcconnected.mixin;

import com.buuz135.functionalstorage.block.tile.StorageControllerTile;
import com.buuz135.functionalstorage.util.ConnectedDrawers;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.wizardg.funcconnected.network.TouchingDrawers;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// A controller's network is every drawer touching it, plus Linking Tool links while it has a Wireless Upgrade
@Mixin(ConnectedDrawers.class)
public abstract class ConnectedDrawersMixin {
    @Shadow @Final private StorageControllerTile<?> controllerTile;
    @Shadow private List<Long> connectedDrawers;
    @Shadow private Level level;
    @Shadow private boolean rebuilding;
    @Shadow private VoxelShape cachedVoxelShape;

    @Unique
    private Set<Long> funcConnected$touching = Set.of();

    @Unique
    private @Nullable Set<Long> funcConnected$before;

    @Unique
    private Set<Long> funcConnected$assigned = Set.of();

    @Unique
    private boolean funcConnected$rescan;

    @Inject(method = "rebuild", at = @At("HEAD"))
    private void funcConnected$connectTouching(CallbackInfo ci) {
        if (level == null || level.isClientSide()) return;

        // Functional Storage reruns a queued rebuild without coming back through here
        if (rebuilding) {
            funcConnected$rescan = true;
            return;
        }

        BlockPos origin = controllerTile.getBlockPos();
        Set<Long> touching = TouchingDrawers.find(level, origin);
        boolean wireless = TouchingDrawers.hasWireless(controllerTile);

        List<Long> connected = new ArrayList<>(touching);
        if (wireless) {
            for (Long pos : connectedDrawers) {
                if (touching.contains(pos)) continue;

                // Unloaded links are left for Functional Storage to handle
                BlockPos at = BlockPos.of(pos);
                if (!level.isLoaded(at)) {
                    connected.add(pos);
                    continue;
                }

                // A broken drawer's block entity is still found while it is being removed
                BlockEntity drawer = level.getBlockEntity(at);
                if (drawer != null && !drawer.isRemoved()) connected.add(pos);
            }
        }

        Set<Long> kept = Set.copyOf(connected);
        for (Long pos : connectedDrawers) {
            if (!kept.contains(pos)) TouchingDrawers.release(level, BlockPos.of(pos), origin);
        }

        for (Long pos : touching) TouchingDrawers.claim(level, BlockPos.of(pos), origin);

        funcConnected$before = Set.copyOf(connectedDrawers);
        funcConnected$assigned = kept;
        funcConnected$touching = touching;
        connectedDrawers = connected;
    }

    @Inject(method = "rebuild", at = @At("TAIL"))
    private void funcConnected$afterRebuild(CallbackInfo ci) {
        Set<Long> before = funcConnected$before;
        funcConnected$before = null;
        if (before == null) return;

        // Drawers Functional Storage dropped, like ones out of range, stop pointing at this controller
        Set<Long> after = Set.copyOf(connectedDrawers);
        for (Long pos : funcConnected$assigned) {
            if (!after.contains(pos)) TouchingDrawers.release(level, BlockPos.of(pos), controllerTile.getBlockPos());
        }

        // Not every rebuild sends the controller to the client, which leaves its outline stale
        if (!before.equals(after)) controllerTile.markForUpdate();

        if (funcConnected$rescan) {
            funcConnected$rescan = false;
            ((ConnectedDrawers) (Object) this).rebuild();
        }
    }

    // The outline otherwise keeps showing drawers that were cut off until its 20-second refresh
    @Inject(method = "deserializeNBT(Lnet/minecraft/core/HolderLookup$Provider;Lnet/minecraft/nbt/CompoundTag;)V", at = @At("TAIL"))
    private void funcConnected$refreshOutline(CallbackInfo ci) {
        cachedVoxelShape = null;
    }

    // Range only limits wireless links, touching drawers connect from any distance
    @WrapOperation(method = "rebuild", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/AABB;contains(Lnet/minecraft/world/phys/Vec3;)Z"))
    private boolean funcConnected$ignoreRangeWhenTouching(AABB area, Vec3 center, Operation<Boolean> original) {
        return original.call(area, center) || funcConnected$touching.contains(BlockPos.containing(center).asLong());
    }
}

package com.wizardg.funcconnected.mixin;

import com.buuz135.functionalstorage.block.tile.ControllableDrawerTile;
import com.buuz135.functionalstorage.block.tile.StorageControllerTile;
import com.wizardg.funcconnected.network.TouchingDrawers;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// A newly placed drawer or controller gets the network to look for touching drawers
@Mixin(ControllableDrawerTile.class)
public abstract class ControllableDrawerTileMixin {
    @Inject(method = "onLoad", at = @At("TAIL"))
    private void funcConnected$joinTouching(CallbackInfo ci) {
        ControllableDrawerTile<?> self = (ControllableDrawerTile<?>) (Object) this;
        Level level = self.getLevel();
        if (level == null || level.isClientSide()) return;

        if (self instanceof StorageControllerTile<?> controller) {
            TouchingDrawers.refresh(controller);
            return;
        }

        BlockPos owner = self.getControllerPos();
        if (owner == null) {
            TouchingDrawers.refreshNear(level, self.getBlockPos());
            return;
        }

        // A drawer loading after its controller was left off its list, so the controller looks again
        if (!level.isLoaded(owner) || !(level.getBlockEntity(owner) instanceof StorageControllerTile<?> controller)) return;

        long pos = self.getBlockPos().asLong();
        if (controller.getConnectedDrawers().getConnectedDrawers().contains(pos)) return;

        TouchingDrawers.refresh(controller);
        if (!controller.getConnectedDrawers().getConnectedDrawers().contains(pos)) self.clearControllerPos();
    }
}

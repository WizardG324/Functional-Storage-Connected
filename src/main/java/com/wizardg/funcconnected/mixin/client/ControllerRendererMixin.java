package com.wizardg.funcconnected.mixin.client;

import com.buuz135.functionalstorage.block.tile.StorageControllerTile;
import com.buuz135.functionalstorage.client.ControllerRenderer;
import com.wizardg.funcconnected.network.TouchingDrawers;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Range only matters for wireless links, so the range box hides without a Wireless Upgrade
@Mixin(ControllerRenderer.class)
public abstract class ControllerRendererMixin {
    @Inject(method = "extractRenderState(Lcom/buuz135/functionalstorage/block/tile/StorageControllerTile;Lcom/buuz135/functionalstorage/client/ControllerRenderer$State;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V", at = @At("TAIL"))
    private void funcConnected$hideRange(StorageControllerTile<?> controller, ControllerRenderer.State state, float partialTick, Vec3 camera, ModelFeatureRenderer.CrumblingOverlay crumbling, CallbackInfo ci) {
        if (!TouchingDrawers.hasWireless(controller)) ((ControllerRenderStateAccessor) (Object) state).funcConnected$setArea(null);
    }
}

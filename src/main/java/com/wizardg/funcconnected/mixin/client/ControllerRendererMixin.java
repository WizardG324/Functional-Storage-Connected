package com.wizardg.funcconnected.mixin.client;

import com.buuz135.functionalstorage.block.tile.StorageControllerTile;
import com.buuz135.functionalstorage.client.ControllerRenderer;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.wizardg.funcconnected.network.TouchingDrawers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Range only matters for wireless links, so the range box hides without a Wireless Upgrade
@Mixin(ControllerRenderer.class)
public abstract class ControllerRendererMixin {
    private static final String RENDER = "render(Lcom/buuz135/functionalstorage/block/tile/StorageControllerTile;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V";

    // The third outline drawn is the range box, after the area selection and the connected drawers
    @WrapWithCondition(method = RENDER, at = @At(value = "INVOKE", target = "Lcom/buuz135/functionalstorage/client/ControllerRenderer;renderShape(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/world/phys/shapes/VoxelShape;DDDFFFF)V", ordinal = 2))
    private boolean funcConnected$hideRangeOutline(PoseStack pose, VertexConsumer consumer, VoxelShape shape, double x, double y, double z, float r, float g, float b, float a, StorageControllerTile<?> controller) {
        return TouchingDrawers.hasWireless(controller);
    }

    @WrapWithCondition(method = RENDER, at = @At(value = "INVOKE", target = "Lcom/buuz135/functionalstorage/client/ControllerRenderer;renderFaces(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/world/phys/AABB;DDDFFFF)V"))
    private boolean funcConnected$hideRangeFaces(ControllerRenderer renderer, PoseStack pose, MultiBufferSource buffers, AABB area, double x, double y, double z, float r, float g, float b, float a, StorageControllerTile<?> controller) {
        return TouchingDrawers.hasWireless(controller);
    }
}

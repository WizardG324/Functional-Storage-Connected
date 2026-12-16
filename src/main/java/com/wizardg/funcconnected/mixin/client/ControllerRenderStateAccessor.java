package com.wizardg.funcconnected.mixin.client;

import com.buuz135.functionalstorage.client.ControllerRenderer;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ControllerRenderer.State.class)
public interface ControllerRenderStateAccessor {
    @Accessor("area")
    void funcConnected$setArea(AABB area);
}

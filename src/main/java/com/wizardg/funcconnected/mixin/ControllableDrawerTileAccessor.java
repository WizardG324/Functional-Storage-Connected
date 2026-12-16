package com.wizardg.funcconnected.mixin;

import com.buuz135.functionalstorage.block.tile.ControllableDrawerTile;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ControllableDrawerTile.class)
public interface ControllableDrawerTileAccessor {
    @Accessor("controllerPos")
    void funcConnected$setControllerPos(BlockPos pos);
}

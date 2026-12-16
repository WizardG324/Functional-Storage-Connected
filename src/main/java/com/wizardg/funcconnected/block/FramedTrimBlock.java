package com.wizardg.funcconnected.block;

import com.buuz135.functionalstorage.block.FramedBlock;
import com.wizardg.funcconnected.block.entity.FramedTrimBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

// A trim that takes its look from other blocks, through Functional Storage's framed recipe
public class FramedTrimBlock extends TrimBlock implements EntityBlock, FramedBlock {
    public FramedTrimBlock(Properties props) {
        super(props);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new FramedTrimBlockEntity(pos, state);
    }

    // Picking the block keeps its look, like framed drawers
    @Override
    protected ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData) {
        ItemStack stack = super.getCloneItemStack(level, pos, state, includeData);
        if (level.getBlockEntity(pos) instanceof FramedTrimBlockEntity trim) stack.applyComponents(trim.collectComponents());

        return stack;
    }
}

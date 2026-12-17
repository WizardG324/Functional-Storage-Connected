package com.wizardg.funcconnected.item;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;

// Explains how to restyle the framed trim, like Functional Storage does for framed drawers
public class FramedTrimItem extends BlockItem {
    public FramedTrimItem(Block block, Properties props) {
        super(block, props);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("item.func_connected.framed_trim.desc").withStyle(ChatFormatting.GRAY));
    }
}

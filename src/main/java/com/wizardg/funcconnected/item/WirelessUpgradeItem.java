package com.wizardg.funcconnected.item;

import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

// Goes in a Storage Controller's upgrade slots so the Linking Tool can link drawers that don't touch it
public class WirelessUpgradeItem extends Item {
    public WirelessUpgradeItem(Properties props) {
        super(props);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        builder.accept(Component.translatable("upgrade.type").withStyle(ChatFormatting.YELLOW)
                .append(Component.translatable("upgrade.type.storage").withStyle(ChatFormatting.WHITE)));
        builder.accept(Component.translatable("item.func_connected.wireless_upgrade.desc").withStyle(ChatFormatting.GRAY));
    }
}

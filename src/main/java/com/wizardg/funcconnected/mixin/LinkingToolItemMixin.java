package com.wizardg.funcconnected.mixin;

import com.buuz135.functionalstorage.block.tile.ControllableDrawerTile;
import com.buuz135.functionalstorage.block.tile.StorageControllerTile;
import com.buuz135.functionalstorage.item.FSAttachments;
import com.buuz135.functionalstorage.item.LinkingToolItem;
import com.wizardg.funcconnected.network.TouchingDrawers;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Linking drawers to a controller needs a Wireless Upgrade in it, removing links never does
@Mixin(LinkingToolItem.class)
public abstract class LinkingToolItemMixin {
    @Inject(method = "useOn", at = @At("HEAD"), cancellable = true)
    private void funcConnected$needWireless(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        ItemStack stack = context.getItemInHand();
        Level level = context.getLevel();
        BlockPos controllerPos = stack.get(FSAttachments.CONTROLLER);
        if (controllerPos == null || stack.has(FSAttachments.ENDER_FREQUENCY) || LinkingToolItem.getActionMode(stack) != LinkingToolItem.ActionMode.ADD) return;
        if (!(level.getBlockEntity(context.getClickedPos()) instanceof ControllableDrawerTile<?> drawer) || drawer instanceof StorageControllerTile) return;

        if (level.getBlockEntity(controllerPos) instanceof StorageControllerTile<?> controller && !TouchingDrawers.hasWireless(controller)) {
            if (!level.isClientSide() && context.getPlayer() != null) {
                context.getPlayer().displayClientMessage(Component.translatable("func_connected.linking_tool.needs_wireless").withStyle(ChatFormatting.RED), true);
            }

            cir.setReturnValue(InteractionResult.FAIL);
        }
    }
}

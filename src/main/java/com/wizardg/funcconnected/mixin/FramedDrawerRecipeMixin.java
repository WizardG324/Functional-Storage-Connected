package com.wizardg.funcconnected.mixin;

import com.buuz135.functionalstorage.block.FramedDrawerBlock;
import com.buuz135.functionalstorage.recipe.FramedDrawerRecipe;
import com.wizardg.funcconnected.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// A framed trim only shows one texture, so it restyles from a block and the trim alone
@Mixin(FramedDrawerRecipe.class)
public abstract class FramedDrawerRecipeMixin {
    @Inject(method = "matches(Lnet/minecraft/world/item/crafting/CraftingInput;Lnet/minecraft/world/level/Level;)Z", at = @At("HEAD"), cancellable = true)
    private void funcConnected$matchTrim(CraftingInput input, Level level, CallbackInfoReturnable<Boolean> cir) {
        if (funcConnected$isTrimInput(input)) cir.setReturnValue(true);
    }

    @Inject(method = "assemble(Lnet/minecraft/world/item/crafting/CraftingInput;Lnet/minecraft/core/HolderLookup$Provider;)Lnet/minecraft/world/item/ItemStack;", at = @At("HEAD"), cancellable = true)
    private void funcConnected$assembleTrim(CraftingInput input, HolderLookup.Provider registries, CallbackInfoReturnable<ItemStack> cir) {
        if (!funcConnected$isTrimInput(input)) return;

        ItemStack block = input.getItem(0);
        cir.setReturnValue(FramedDrawerBlock.fill(block, block, input.getItem(1).copy(), ItemStack.EMPTY));
    }

    @Unique
    private static boolean funcConnected$isTrimInput(CraftingInput input) {
        return input.size() == 2 && FramedDrawerRecipe.isBlockItem(input.getItem(0)) && input.getItem(1).is(ModBlocks.FRAMED_TRIM.asItem());
    }
}

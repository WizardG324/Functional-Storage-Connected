package com.wizardg.funcconnected.mixin;

import com.buuz135.functionalstorage.block.tile.StorageControllerTile;
import com.buuz135.functionalstorage.item.FSAttachments;
import com.hrznstudio.titanium.component.inventory.InventoryComponent;
import com.wizardg.funcconnected.item.ModItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// The controller's upgrade slots take the Wireless Upgrade alongside the range upgrades
@Mixin(StorageControllerTile.class)
public abstract class StorageControllerTileMixin {
    @Inject(method = "getStorageUpgradesConstructor", at = @At("RETURN"))
    private void funcConnected$acceptWireless(CallbackInfoReturnable<InventoryComponent<?>> cir) {
        cir.getReturnValue().setInputFilter((stack, slot) -> stack.has(FSAttachments.CONTROLLER_RANGE_MODIFIER) || stack.is(ModItems.WIRELESS_UPGRADE.get()));
    }
}

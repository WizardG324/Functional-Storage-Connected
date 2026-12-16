package com.wizardg.funcconnected.item;

import com.wizardg.funcconnected.block.ModBlocks;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.wizardg.funcconnected.FunctionalStorageConnected.MODID;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    private ModItems() {}

    public static final DeferredItem<WirelessUpgradeItem> WIRELESS_UPGRADE = ITEMS.registerItem("wireless_upgrade", WirelessUpgradeItem::new,
            p -> p.stacksTo(16));

    static {
        ModBlocks.TRIMS.values().forEach(ITEMS::registerSimpleBlockItem);
        ITEMS.registerItem("framed_trim", p -> new FramedTrimItem(ModBlocks.FRAMED_TRIM.get(), p), Item.Properties::useBlockDescriptionPrefix);
    }
}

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
            new Item.Properties().stacksTo(16));

    static {
        ModBlocks.TRIMS.values().forEach(ITEMS::registerSimpleBlockItem);
        ITEMS.register("framed_trim", () -> new FramedTrimItem(ModBlocks.FRAMED_TRIM.get(), new Item.Properties()));
    }
}

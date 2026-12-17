package com.wizardg.funcconnected;

import com.buuz135.functionalstorage.FunctionalStorage;
import com.mojang.logging.LogUtils;
import com.wizardg.funcconnected.block.ModBlocks;
import com.wizardg.funcconnected.item.ModItems;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.slf4j.Logger;

@Mod(FunctionalStorageConnected.MODID)
public class FunctionalStorageConnected {
    public static final String MODID = "func_connected";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FunctionalStorageConnected(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModBlocks.BLOCK_ENTITIES.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        modEventBus.addListener(FunctionalStorageConnected::creativeTab);
        modEventBus.addListener(EventPriority.LOWEST, FunctionalStorageConnected::addFramedBlocks);
    }

    // Everything sits in Functional Storage's own tab, next to its drawers and upgrades
    private static void creativeTab(BuildCreativeModeTabContentsEvent event) {
        if (!event.getTabKey().location().equals(FunctionalStorage.TAB.getResourceLocation())) return;

        event.accept(ModItems.WIRELESS_UPGRADE.get());
        ModBlocks.TRIMS.values().forEach(event::accept);
        event.accept(ModBlocks.FRAMED_TRIM.get());
    }

    // Functional Storage only retextures and tints the blocks in this list, which it fills while registering its own
    private static void addFramedBlocks(RegisterEvent event) {
        if (event.getRegistryKey() != Registries.BLOCK) return;

        List<Block> framed = new ArrayList<>(FunctionalStorage.FRAMED_BLOCKS);
        framed.add(ModBlocks.FRAMED_TRIM.get());
        FunctionalStorage.FRAMED_BLOCKS = framed;
    }
}

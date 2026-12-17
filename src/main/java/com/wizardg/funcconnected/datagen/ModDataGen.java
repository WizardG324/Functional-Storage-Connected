package com.wizardg.funcconnected.datagen;

import com.wizardg.funcconnected.FunctionalStorageConnected;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = FunctionalStorageConnected.MODID)
public class ModDataGen {
    @SubscribeEvent
    static void gather(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput out = generator.getPackOutput();
        ExistingFileHelper files = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();

        generator.addProvider(event.includeClient(), new ModBlockStateProvider(out, files));
        generator.addProvider(event.includeClient(), new ModItemModelProvider(out, files));
        generator.addProvider(event.includeClient(), new ModLanguageProvider(out));
        generator.addProvider(event.includeServer(), new ModBlockTagsProvider(out, lookup, files));
        generator.addProvider(event.includeServer(), new LootTableProvider(out, Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(ModBlockLootProvider::new, LootContextParamSets.BLOCK)), lookup));
        generator.addProvider(event.includeServer(), new ModRecipeProvider(out, lookup));
    }
}

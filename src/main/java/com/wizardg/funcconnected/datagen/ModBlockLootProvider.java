package com.wizardg.funcconnected.datagen;

import com.buuz135.functionalstorage.item.FSAttachments;
import java.util.Set;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import static com.wizardg.funcconnected.block.ModBlocks.*;

public class ModBlockLootProvider extends BlockLootSubProvider {
    public ModBlockLootProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        TRIMS.values().forEach(trim -> dropSelf(trim.get()));

        // Keeps the framed look on the dropped item
        add(FRAMED_TRIM.get(), LootTable.lootTable().withPool(applyExplosionCondition(FRAMED_TRIM.get(), LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1.0f)).add(LootItem.lootTableItem(FRAMED_TRIM.get())
                        .apply(CopyComponentsFunction.copyComponentsFromBlockEntity(LootContextParams.BLOCK_ENTITY).include(FSAttachments.STYLE.get()))))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return BLOCKS.getEntries().stream().<Block>map(Holder::value).toList();
    }
}

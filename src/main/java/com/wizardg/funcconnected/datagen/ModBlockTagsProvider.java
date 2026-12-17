package com.wizardg.funcconnected.datagen;

import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import static com.wizardg.funcconnected.FunctionalStorageConnected.MODID;
import static com.wizardg.funcconnected.block.ModBlocks.*;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput out, CompletableFuture<HolderLookup.Provider> lookup, ExistingFileHelper files) {
        super(out, lookup, MODID, files);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        TRIMS.values().forEach(trim -> tag(BlockTags.MINEABLE_WITH_AXE).add(trim.get()));
        tag(BlockTags.MINEABLE_WITH_AXE).add(FRAMED_TRIM.get());
    }
}

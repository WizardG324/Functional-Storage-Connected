package com.wizardg.funcconnected.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import static com.wizardg.funcconnected.FunctionalStorageConnected.MODID;
import static com.wizardg.funcconnected.block.ModBlocks.*;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput out, ExistingFileHelper files) {
        super(out, MODID, files);
    }

    @Override
    protected void registerStatesAndModels() {
        // Trims reuse the side texture of the matching drawer
        TRIMS.forEach((type, trim) -> simpleBlockWithItem(trim.get(),
                models().cubeAll(type.getName() + "_trim", ResourceLocation.fromNamespaceAndPath("functionalstorage", "block/" + type.getName() + "_side"))));

        // Hand written, since Functional Storage's framed loader swaps its texture for the chosen look
        simpleBlockWithItem(FRAMED_TRIM.get(), models().getExistingFile(modLoc("block/framed_trim")));
    }
}

package com.wizardg.funcconnected.datagen;

import com.buuz135.functionalstorage.client.item.FramedSpecialRenderer;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

import static com.wizardg.funcconnected.FunctionalStorageConnected.MODID;
import static com.wizardg.funcconnected.block.ModBlocks.*;
import static com.wizardg.funcconnected.item.ModItems.*;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput out) {
        super(out, MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blocks, ItemModelGenerators items) {
        items.generateFlatItem(WIRELESS_UPGRADE.get(), ModelTemplates.FLAT_ITEM);

        // Trims reuse the side texture of the matching drawer
        TRIMS.forEach((type, trim) -> blocks.createTrivialBlock(trim.get(),
                block -> TexturedModel.createAllSame(new Material(Identifier.fromNamespaceAndPath("functionalstorage", "block/" + type.getName() + "_side")))));

        // Functional Storage swaps the framed side texture for the chosen look, in the world and in hand
        blocks.createTrivialBlock(FRAMED_TRIM.get(), block -> TexturedModel.createAllSame(new Material(Identifier.fromNamespaceAndPath("functionalstorage", "block/framed_side"))));
        items.itemModelOutput.accept(FRAMED_TRIM.asItem(), ItemModelUtils.specialModel(Identifier.fromNamespaceAndPath(MODID, "block/framed_trim"), FramedSpecialRenderer.Unbaked.INSTANCE));
    }
}

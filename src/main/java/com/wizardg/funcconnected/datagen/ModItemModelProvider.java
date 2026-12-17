package com.wizardg.funcconnected.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import static com.wizardg.funcconnected.FunctionalStorageConnected.MODID;
import static com.wizardg.funcconnected.item.ModItems.*;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput out, ExistingFileHelper files) {
        super(out, MODID, files);
    }

    @Override
    protected void registerModels() {
        basicItem(WIRELESS_UPGRADE.get());
    }
}

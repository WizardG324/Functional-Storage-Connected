package com.wizardg.funcconnected.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import org.apache.commons.lang3.text.WordUtils;

import static com.wizardg.funcconnected.FunctionalStorageConnected.MODID;
import static com.wizardg.funcconnected.block.ModBlocks.*;
import static com.wizardg.funcconnected.item.ModItems.*;

public class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput out) {
        super(out, MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addItem(WIRELESS_UPGRADE, "Wireless Upgrade");
        add("item.func_connected.wireless_upgrade.desc", "Lets a Storage Controller link drawers that don't touch it");
        TRIMS.forEach((type, trim) -> addBlock(trim, WordUtils.capitalizeFully(type.getName().replace('_', ' ')) + " Drawer Trim"));
        addBlock(FRAMED_TRIM, "Framed Drawer Trim");
        add("item.func_connected.framed_trim.desc", "How 2 Change Texture: \nInside a crafting window place the block you want to use the texture of in the first slot and a framed trim in the second slot");
        add("func_connected.linking_tool.needs_wireless", "The controller needs a Wireless Upgrade, touching drawers connect on their own");
    }
}

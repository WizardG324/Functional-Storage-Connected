package com.wizardg.funcconnected.datagen;

import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;

import static com.wizardg.funcconnected.FunctionalStorageConnected.MODID;
import static com.wizardg.funcconnected.block.ModBlocks.*;
import static com.wizardg.funcconnected.item.ModItems.*;

public class ModRecipeProvider extends RecipeProvider {
    private static final TagKey<Item> DRAWERS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("functionalstorage", "drawer"));

    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.MISC, WIRELESS_UPGRADE.get())
                .pattern("GEG")
                .pattern("EDE")
                .pattern("GEG")
                .define('G', Items.GOLD_INGOT)
                .define('E', Items.ENDER_PEARL)
                .define('D', DRAWERS)
                .unlockedBy("has_ender_pearl", has(Items.ENDER_PEARL))
                .save(output);

        TRIMS.forEach((type, trim) -> shaped(RecipeCategory.BUILDING_BLOCKS, trim.get(), 4)
                .pattern("SPS")
                .pattern("PPP")
                .pattern("SPS")
                .define('S', Items.STICK)
                .define('P', type.getPlanks())
                .unlockedBy("has_planks", has(type.getPlanks()))
                .save(output));

        // Iron nuggets, like Functional Storage's framed drawers
        shaped(RecipeCategory.BUILDING_BLOCKS, FRAMED_TRIM.get(), 4)
                .pattern("SNS")
                .pattern("NNN")
                .pattern("SNS")
                .define('S', Items.STICK)
                .define('N', Tags.Items.NUGGETS_IRON)
                .unlockedBy("has_iron_nugget", has(Tags.Items.NUGGETS_IRON))
                .save(output);
    }

    static class Runner extends RecipeProvider.Runner {
        Runner(PackOutput out, CompletableFuture<HolderLookup.Provider> lookup) {
            super(out, lookup);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return MODID + " recipes";
        }
    }
}

package com.wizardg.funcconnected.datagen;

import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;

import static com.wizardg.funcconnected.FunctionalStorageConnected.MODID;
import static com.wizardg.funcconnected.block.ModBlocks.*;
import static com.wizardg.funcconnected.item.ModItems.*;

public class ModRecipeProvider extends RecipeProvider {
    private static final TagKey<Item> DRAWERS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("functionalstorage", "drawer"));

    public ModRecipeProvider(PackOutput out, CompletableFuture<HolderLookup.Provider> lookup) {
        super(out, lookup);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, WIRELESS_UPGRADE.get())
                .pattern("GEG")
                .pattern("EDE")
                .pattern("GEG")
                .define('G', Items.GOLD_INGOT)
                .define('E', Items.ENDER_PEARL)
                .define('D', DRAWERS)
                .unlockedBy("has_ender_pearl", has(Items.ENDER_PEARL))
                .save(output);

        TRIMS.forEach((type, trim) -> ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, trim.get(), 4)
                .pattern("SPS")
                .pattern("PPP")
                .pattern("SPS")
                .define('S', Items.STICK)
                .define('P', type.getPlanks())
                .unlockedBy("has_planks", has(type.getPlanks()))
                .save(output));

        // Iron nuggets, like Functional Storage's framed drawers
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, FRAMED_TRIM.get(), 4)
                .pattern("SNS")
                .pattern("NNN")
                .pattern("SNS")
                .define('S', Items.STICK)
                .define('N', Tags.Items.NUGGETS_IRON)
                .unlockedBy("has_iron_nugget", has(Tags.Items.NUGGETS_IRON))
                .save(output);
    }
}

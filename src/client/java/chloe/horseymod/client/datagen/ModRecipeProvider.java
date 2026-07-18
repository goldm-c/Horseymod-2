package chloe.horseymod.client.datagen;

import chloe.horseymod.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput recipeOutput) {
        return new RecipeProvider(registries, recipeOutput) {
            @Override
            public void buildRecipes() {

                planksFromLog(ModBlocks.WILLOW_PLANKS, ModItemTagsProvider.WILLOW_LOGS, 4);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WILLOW_SLAB, ModBlocks.WILLOW_PLANKS);
                stairBuilder(ModBlocks.WILLOW_STAIRS, Ingredient.of(ModBlocks.WILLOW_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.WILLOW_PLANKS), has(ModBlocks.WILLOW_PLANKS))
                        .save(recipeOutput);

                oreSmelting(
                        List.of(Blocks.BRICKS),
                        RecipeCategory.BUILDING_BLOCKS, // Category
                        CookingBookCategory.BLOCKS, // Category
                        ModBlocks.AGED_BRICKS, // Output
                        0.1f, // Experience
                        300, // Cooking time
                        "aged_bricks" // group
                );
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AGED_BRICK_SLAB, ModBlocks.AGED_BRICKS);
                stairBuilder(ModBlocks.AGED_BRICK_STAIRS, Ingredient.of(ModBlocks.AGED_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.AGED_BRICKS), has(ModBlocks.AGED_BRICKS))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AGED_BRICK_WALL, ModBlocks.AGED_BRICKS);
            }
        };
    }

    @Override
    public String getName() {
        return "Horseymod Recipes";
    }
}

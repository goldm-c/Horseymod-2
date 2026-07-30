package chloe.horseymod.client.datagen;

import chloe.horseymod.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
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
                buttonBuilder(ModBlocks.WILLOW_BUTTON, Ingredient.of(ModBlocks.WILLOW_PLANKS));
                pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.WILLOW_PRESSURE_PLATE, Ingredient.of(ModBlocks.WILLOW_PLANKS));
                fenceBuilder(ModBlocks.WILLOW_FENCE, Ingredient.of(ModBlocks.WILLOW_PLANKS));
                fenceGateBuilder(ModBlocks.WILLOW_FENCE_GATE, Ingredient.of(ModBlocks.WILLOW_PLANKS));
                doorBuilder(ModBlocks.WILLOW_DOOR, Ingredient.of(ModBlocks.WILLOW_PLANKS));
                trapdoorBuilder(ModBlocks.WILLOW_TRAPDOOR, Ingredient.of(ModBlocks.WILLOW_PLANKS));
                shelf(ModBlocks.WILLOW_SHELF, ModBlocks.STRIPPED_WILLOW_LOG);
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

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_SLAB, ModBlocks.MALACHITE);
                stairBuilder(ModBlocks.MALACHITE_STAIRS, Ingredient.of(ModBlocks.MALACHITE))
                        .unlockedBy(getHasName(ModBlocks.MALACHITE), has(ModBlocks.MALACHITE))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_WALL, ModBlocks.MALACHITE);

                polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE, Ingredient.of(ModBlocks.MALACHITE));

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_SLAB, ModBlocks.POLISHED_MALACHITE);
                stairBuilder(ModBlocks.POLISHED_MALACHITE_STAIRS, Ingredient.of(ModBlocks.POLISHED_MALACHITE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_MALACHITE), has(ModBlocks.POLISHED_MALACHITE))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_WALL, ModBlocks.POLISHED_MALACHITE);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_SLAB, Blocks.DRIPSTONE_BLOCK);
                stairBuilder(ModBlocks.DRIPSTONE_STAIRS, Ingredient.of(Blocks.DRIPSTONE_BLOCK))
                        .unlockedBy(getHasName(Blocks.DRIPSTONE_BLOCK), has(Blocks.DRIPSTONE_BLOCK))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_WALL, Blocks.DRIPSTONE_BLOCK);

                polishedBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE, Ingredient.of(Blocks.DRIPSTONE_BLOCK));

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_SLAB, ModBlocks.POLISHED_DRIPSTONE);
                stairBuilder(ModBlocks.POLISHED_DRIPSTONE_STAIRS, Ingredient.of(ModBlocks.POLISHED_DRIPSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_DRIPSTONE), has(ModBlocks.POLISHED_DRIPSTONE))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_WALL, ModBlocks.POLISHED_DRIPSTONE);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BIG_FLOWER_POT, 1)
                        .pattern("b b")
                        .pattern("b#b")
                        .pattern("bbb")
                        .define('b', (ItemLike) Items.BRICK)
                        .define('#', ItemTags.DIRT)
                        .unlockedBy(getHasName(Items.BRICK), has(Items.BRICK))
                        .save(output);

                oreSmelting(
                        List.of(Items.IRON_INGOT),
                        RecipeCategory.BUILDING_BLOCKS, // Category
                        CookingBookCategory.BLOCKS, // Category
                        ModBlocks.STEEL_BLOCK, // Output
                        0.1f, // Experience
                        300, // Cooking time
                        "steel_block" // group
                );
                oreBlasting(
                        List.of(Items.IRON_INGOT),
                        RecipeCategory.BUILDING_BLOCKS, // Category
                        CookingBookCategory.BLOCKS, // Category
                        ModBlocks.STEEL_BLOCK, // Output
                        0.1f, // Experience
                        100, // Cooking time
                        "steel_block" // group
                );

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_BEAM, 2)
                        .pattern("s")
                        .pattern("s")
                        .define('s', (ItemLike) ModBlocks.STEEL_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.STEEL_BLOCK), has(ModBlocks.STEEL_BLOCK))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GRATE, 4)
                        .pattern(" s ")
                        .pattern("s s")
                        .pattern(" s ")
                        .define('s', (ItemLike) ModBlocks.STEEL_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.STEEL_BLOCK), has(ModBlocks.STEEL_BLOCK))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RUSTED_STEEL_BEAM, 2)
                        .pattern("s")
                        .pattern("s")
                        .define('s', (ItemLike) ModBlocks.RUSTED_STEEL)
                        .unlockedBy(getHasName(ModBlocks.RUSTED_STEEL), has(ModBlocks.RUSTED_STEEL))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RUSTED_STEEL_GRATE, 4)
                        .pattern(" s ")
                        .pattern("s s")
                        .pattern(" s ")
                        .define('s', (ItemLike) ModBlocks.RUSTED_STEEL)
                        .unlockedBy(getHasName(ModBlocks.RUSTED_STEEL), has(ModBlocks.RUSTED_STEEL))
                        .save(output);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_SLAB, ModBlocks.STEEL_BLOCK);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GRATE_SLAB, ModBlocks.STEEL_GRATE);
                stairBuilder(ModBlocks.STEEL_GRATE_STAIRS, Ingredient.of(ModBlocks.STEEL_GRATE))
                        .unlockedBy(getHasName(ModBlocks.STEEL_GRATE), has(ModBlocks.STEEL_GRATE))
                        .save(recipeOutput);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RUSTED_STEEL_SLAB, ModBlocks.RUSTED_STEEL);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RUSTED_STEEL_GRATE_SLAB, ModBlocks.RUSTED_STEEL_GRATE);
                stairBuilder(ModBlocks.RUSTED_STEEL_GRATE_STAIRS, Ingredient.of(ModBlocks.RUSTED_STEEL_GRATE))
                        .unlockedBy(getHasName(ModBlocks.RUSTED_STEEL_GRATE), has(ModBlocks.RUSTED_STEEL_GRATE))
                        .save(recipeOutput);

                shaped(RecipeCategory.DECORATIONS, ModBlocks.MULCH, 2)
                        .pattern(" / ")
                        .pattern("/#/")
                        .pattern(" / ")
                        .define('/', (ItemLike) Items.STICK)
                        .define('#', ItemTags.DIRT)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(output);

                shapeless(RecipeCategory.MISC, Items.DYE.brown(), 2)
                        .requires(ModBlocks.CATTAILS)
                        .unlockedBy(getHasName(ModBlocks.CATTAILS), has(ModBlocks.CATTAILS))
                        .save(output);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_STAIRS, ModBlocks.MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_WALL, ModBlocks.MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_SLAB, ModBlocks.MALACHITE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE, ModBlocks.MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_STAIRS, ModBlocks.MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_WALL, ModBlocks.MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_SLAB, ModBlocks.MALACHITE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_STAIRS, ModBlocks.POLISHED_MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_WALL, ModBlocks.POLISHED_MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_SLAB, ModBlocks.POLISHED_MALACHITE, 2);

                stonecutterResultFromBase(RecipeCategory.DECORATIONS, Blocks.POINTED_DRIPSTONE, Blocks.DRIPSTONE_BLOCK, 4);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_STAIRS, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_WALL, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_SLAB, Blocks.DRIPSTONE_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_STAIRS, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_WALL, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_SLAB, Blocks.DRIPSTONE_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_STAIRS, ModBlocks.POLISHED_DRIPSTONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_WALL, ModBlocks.POLISHED_DRIPSTONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_SLAB, ModBlocks.POLISHED_DRIPSTONE, 2);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AGED_BRICK_STAIRS, ModBlocks.AGED_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AGED_BRICK_WALL, ModBlocks.AGED_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.AGED_BRICK_SLAB, ModBlocks.AGED_BRICKS, 2);
            }
        };
    }

    @Override
    public String getName() {
        return "Horseymod Recipes";
    }
}

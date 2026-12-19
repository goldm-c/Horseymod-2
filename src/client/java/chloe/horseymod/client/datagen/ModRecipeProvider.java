package chloe.horseymod.client.datagen;

import chloe.horseymod.blocks.ModBlocks;
import chloe.horseymod.items.ModItemTags;
import chloe.horseymod.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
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

            public void tableBuilder(Block result, Block planks)
            {
                shaped(RecipeCategory.BUILDING_BLOCKS, result, 1)
                        .pattern("www")
                        .pattern("/ /")
                        .pattern("/ /")
                        .define('w', (ItemLike) planks)
                        .define('/', Items.STICK)
                        .unlockedBy(getHasName(planks), has(planks))
                        .group("tables")
                        .save(output);
            }
            public void squareBuilder(Block result, Block input)
            {
                shaped(RecipeCategory.BUILDING_BLOCKS, result, 4)
                        .pattern("xx")
                        .pattern("xx")
                        .define('x', (ItemLike) input)
                        .unlockedBy(getHasName(input), has(input))
                        .save(output);
            }

            public void rustBuilder(Block result, Block input) {
                shapeless(RecipeCategory.BUILDING_BLOCKS, result, 1)
                        .requires(input)
                        .requires(ModItems.SALT)
                        .unlockedBy(getHasName(input), has(input))
                        .group("oxidise_with_salt")
                        .save(output, (getItemName(result) + "_salting"));
            }

            @Override
            public void buildRecipes() {
                tableBuilder(ModBlocks.OAK_TABLE, Blocks.OAK_PLANKS);
                tableBuilder(ModBlocks.BIRCH_TABLE, Blocks.BIRCH_PLANKS);
                tableBuilder(ModBlocks.SPRUCE_TABLE, Blocks.SPRUCE_PLANKS);
                tableBuilder(ModBlocks.JUNGLE_TABLE, Blocks.JUNGLE_PLANKS);
                tableBuilder(ModBlocks.ACACIA_TABLE, Blocks.ACACIA_PLANKS);
                tableBuilder(ModBlocks.DARK_OAK_TABLE, Blocks.DARK_OAK_PLANKS);
                tableBuilder(ModBlocks.CRIMSON_TABLE, Blocks.CRIMSON_PLANKS);
                tableBuilder(ModBlocks.WARPED_TABLE, Blocks.WARPED_PLANKS);
                tableBuilder(ModBlocks.MANGROVE_TABLE, Blocks.MANGROVE_PLANKS);
                tableBuilder(ModBlocks.CHERRY_TABLE, Blocks.CHERRY_PLANKS);
                tableBuilder(ModBlocks.BAMBOO_TABLE, Blocks.BAMBOO_PLANKS);
                tableBuilder(ModBlocks.PALE_OAK_TABLE, Blocks.PALE_OAK_PLANKS);
                tableBuilder(ModBlocks.WILLOW_TABLE, ModBlocks.WILLOW_PLANKS);
                planksFromLog(ModBlocks.WILLOW_PLANKS, ModItemTags.WILLOW_LOGS, 4);
                slabBuilder(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WILLOW_SLAB, Ingredient.of(ModBlocks.WILLOW_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.WILLOW_PLANKS), has(ModBlocks.WILLOW_PLANKS))
                        .group("wooden_slab")
                        .save(recipeOutput);
                stairBuilder(ModBlocks.WILLOW_STAIRS, Ingredient.of(ModBlocks.WILLOW_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.WILLOW_PLANKS), has(ModBlocks.WILLOW_PLANKS))
                        .group("wooden_stairs")
                        .save(recipeOutput);

                buttonBuilder(ModBlocks.WILLOW_BUTTON, Ingredient.of(ModBlocks.WILLOW_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.WILLOW_PLANKS), has(ModBlocks.WILLOW_PLANKS))
                        .group("wooden_button")
                        .save(recipeOutput);
                pressurePlateBuilder(RecipeCategory.REDSTONE, ModBlocks.WILLOW_PRESSURE_PLATE, Ingredient.of(ModBlocks.WILLOW_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.WILLOW_PLANKS), has(ModBlocks.WILLOW_PLANKS))
                        .group("wooden_pressure_plate")
                        .save(recipeOutput);
                fenceBuilder(ModBlocks.WILLOW_FENCE, Ingredient.of(ModBlocks.WILLOW_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.WILLOW_PLANKS), has(ModBlocks.WILLOW_PLANKS))
                        .group("wooden_fence")
                        .save(recipeOutput);
                fenceGateBuilder(ModBlocks.WILLOW_FENCE_GATE, Ingredient.of(ModBlocks.WILLOW_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.WILLOW_PLANKS), has(ModBlocks.WILLOW_PLANKS))
                        .group("wooden_fence_gate")
                        .save(recipeOutput);
                doorBuilder(ModBlocks.WILLOW_DOOR, Ingredient.of(ModBlocks.WILLOW_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.WILLOW_PLANKS), has(ModBlocks.WILLOW_PLANKS))
                        .group("wooden_door")
                        .save(recipeOutput);
                trapdoorBuilder(ModBlocks.WILLOW_TRAPDOOR, Ingredient.of(ModBlocks.WILLOW_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.WILLOW_PLANKS), has(ModBlocks.WILLOW_PLANKS))
                        .group("wooden_trapdoor")
                        .save(recipeOutput);
                shelf(ModBlocks.WILLOW_SHELF, ModBlocks.STRIPPED_WILLOW_LOG);
                signBuilder(ModItems.WILLOW_SIGN, Ingredient.of(ModBlocks.WILLOW_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.WILLOW_PLANKS), has(ModBlocks.WILLOW_PLANKS))
                        .group("wooden_sign")
                        .save(recipeOutput);
                hangingSignBuilder(ModItems.WILLOW_HANGING_SIGN, Ingredient.of(ModBlocks.STRIPPED_WILLOW_LOG))
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_WILLOW_LOG), has(ModBlocks.STRIPPED_WILLOW_LOG))
                        .group("wooden_hanging_sign")
                        .save(recipeOutput);

                woodenBoat(ModItems.WILLOW_BOAT, ModBlocks.WILLOW_PLANKS);
                chestBoat(ModItems.WILLOW_CHEST_BOAT, ModItems.WILLOW_BOAT);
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

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE, 4)
                        .pattern("cd")
                        .pattern("dc")
                        .define('d', (ItemLike) Blocks.COBBLED_DEEPSLATE)
                        .define('c', (ItemLike) Items.RAW_COPPER)
                        .unlockedBy(getHasName(Items.RAW_COPPER), has(Items.RAW_COPPER))
                        .save(output);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_SLAB, ModBlocks.MALACHITE);
                stairBuilder(ModBlocks.MALACHITE_STAIRS, Ingredient.of(ModBlocks.MALACHITE))
                        .unlockedBy(getHasName(ModBlocks.MALACHITE), has(ModBlocks.MALACHITE))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_WALL, ModBlocks.MALACHITE);

                squareBuilder(ModBlocks.POLISHED_MALACHITE, ModBlocks.MALACHITE);
                squareBuilder(ModBlocks.MALACHITE_BRICKS, ModBlocks.POLISHED_MALACHITE);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_SLAB, ModBlocks.POLISHED_MALACHITE);
                stairBuilder(ModBlocks.POLISHED_MALACHITE_STAIRS, Ingredient.of(ModBlocks.POLISHED_MALACHITE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_MALACHITE), has(ModBlocks.POLISHED_MALACHITE))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_WALL, ModBlocks.POLISHED_MALACHITE);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICK_SLAB, ModBlocks.MALACHITE_BRICKS);
                stairBuilder(ModBlocks.MALACHITE_BRICK_STAIRS, Ingredient.of(ModBlocks.MALACHITE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.MALACHITE_BRICKS), has(ModBlocks.MALACHITE_BRICKS))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICK_WALL, ModBlocks.MALACHITE_BRICKS);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_SLAB, Blocks.DRIPSTONE_BLOCK);
                stairBuilder(ModBlocks.DRIPSTONE_STAIRS, Ingredient.of(Blocks.DRIPSTONE_BLOCK))
                        .unlockedBy(getHasName(Blocks.DRIPSTONE_BLOCK), has(Blocks.DRIPSTONE_BLOCK))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_WALL, Blocks.DRIPSTONE_BLOCK);

                squareBuilder(ModBlocks.POLISHED_DRIPSTONE, Blocks.DRIPSTONE_BLOCK);
                squareBuilder(ModBlocks.DRIPSTONE_BRICKS, ModBlocks.POLISHED_DRIPSTONE);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_SLAB, ModBlocks.POLISHED_DRIPSTONE);
                stairBuilder(ModBlocks.POLISHED_DRIPSTONE_STAIRS, Ingredient.of(ModBlocks.POLISHED_DRIPSTONE))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_DRIPSTONE), has(ModBlocks.POLISHED_DRIPSTONE))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_WALL, ModBlocks.POLISHED_DRIPSTONE);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_SLAB, ModBlocks.DRIPSTONE_BRICKS);
                stairBuilder(ModBlocks.DRIPSTONE_BRICK_STAIRS, Ingredient.of(ModBlocks.DRIPSTONE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.DRIPSTONE_BRICKS), has(ModBlocks.DRIPSTONE_BRICKS))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_WALL, ModBlocks.DRIPSTONE_BRICKS);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BLOCK, 1)
                        .pattern("ss")
                        .pattern("ss")
                        .define('s', (ItemLike) ModItems.SALT)
                        .unlockedBy(getHasName(ModItems.SALT), has(ModItems.SALT))
                        .save(output);

                squareBuilder(ModBlocks.POLISHED_SALT, ModBlocks.SALT_BLOCK);
                squareBuilder(ModBlocks.SALT_BRICKS, ModBlocks.POLISHED_SALT);

                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICK_SLAB, ModBlocks.SALT_BRICKS);
                stairBuilder(ModBlocks.SALT_BRICK_STAIRS, Ingredient.of(ModBlocks.SALT_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.SALT_BRICKS), has(ModBlocks.SALT_BRICKS))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICK_WALL, ModBlocks.SALT_BRICKS);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_SLAB, ModBlocks.SALT_BLOCK);
                stairBuilder(ModBlocks.SALT_STAIRS, Ingredient.of(ModBlocks.SALT_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.SALT_BLOCK), has(ModBlocks.SALT_BLOCK))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_WALL, ModBlocks.SALT_BLOCK);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_SLAB, ModBlocks.POLISHED_SALT);
                stairBuilder(ModBlocks.POLISHED_SALT_STAIRS, Ingredient.of(ModBlocks.POLISHED_SALT))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_SALT), has(ModBlocks.POLISHED_SALT))
                        .save(recipeOutput);
                wall(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_WALL, ModBlocks.POLISHED_SALT);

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
                stairBuilder(ModBlocks.STEEL_STAIRS, Ingredient.of(ModBlocks.STEEL_BLOCK))
                        .unlockedBy(getHasName(ModBlocks.STEEL_BLOCK), has(ModBlocks.STEEL_BLOCK))
                        .save(recipeOutput);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GRATE_SLAB, ModBlocks.STEEL_GRATE);
                stairBuilder(ModBlocks.STEEL_GRATE_STAIRS, Ingredient.of(ModBlocks.STEEL_GRATE))
                        .unlockedBy(getHasName(ModBlocks.STEEL_GRATE), has(ModBlocks.STEEL_GRATE))
                        .save(recipeOutput);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RUSTED_STEEL_SLAB, ModBlocks.RUSTED_STEEL);
                stairBuilder(ModBlocks.RUSTED_STEEL_STAIRS, Ingredient.of(ModBlocks.RUSTED_STEEL))
                        .unlockedBy(getHasName(ModBlocks.RUSTED_STEEL), has(ModBlocks.RUSTED_STEEL))
                        .save(recipeOutput);
                slab(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RUSTED_STEEL_GRATE_SLAB, ModBlocks.RUSTED_STEEL_GRATE);
                stairBuilder(ModBlocks.RUSTED_STEEL_GRATE_STAIRS, Ingredient.of(ModBlocks.RUSTED_STEEL_GRATE))
                        .unlockedBy(getHasName(ModBlocks.RUSTED_STEEL_GRATE), has(ModBlocks.RUSTED_STEEL_GRATE))
                        .save(recipeOutput);

                rustBuilder(ModBlocks.RUSTED_STEEL, ModBlocks.STEEL_BLOCK);
                rustBuilder(ModBlocks.RUSTED_STEEL_STAIRS, ModBlocks.STEEL_STAIRS);
                rustBuilder(ModBlocks.RUSTED_STEEL_SLAB, ModBlocks.STEEL_SLAB);
                rustBuilder(ModBlocks.RUSTED_STEEL_BEAM, ModBlocks.STEEL_BEAM);
                rustBuilder(ModBlocks.RUSTED_STEEL_GRATE, ModBlocks.STEEL_GRATE);
                rustBuilder(ModBlocks.RUSTED_STEEL_GRATE_SLAB, ModBlocks.STEEL_GRATE_SLAB);
                rustBuilder(ModBlocks.RUSTED_STEEL_GRATE_STAIRS, ModBlocks.STEEL_GRATE_STAIRS);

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
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICKS, ModBlocks.MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICKS, ModBlocks.POLISHED_MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_STAIRS, ModBlocks.MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_WALL, ModBlocks.MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_SLAB, ModBlocks.MALACHITE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICK_STAIRS, ModBlocks.MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICK_WALL, ModBlocks.MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICK_SLAB, ModBlocks.MALACHITE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_STAIRS, ModBlocks.POLISHED_MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_WALL, ModBlocks.POLISHED_MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_MALACHITE_SLAB, ModBlocks.POLISHED_MALACHITE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICK_STAIRS, ModBlocks.POLISHED_MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICK_WALL, ModBlocks.POLISHED_MALACHITE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICK_SLAB, ModBlocks.POLISHED_MALACHITE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICK_STAIRS, ModBlocks.MALACHITE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICK_WALL, ModBlocks.MALACHITE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MALACHITE_BRICK_SLAB, ModBlocks.MALACHITE_BRICKS, 2);

                stonecutterResultFromBase(RecipeCategory.DECORATIONS, Blocks.POINTED_DRIPSTONE, Blocks.DRIPSTONE_BLOCK, 4);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_STAIRS, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_WALL, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_SLAB, Blocks.DRIPSTONE_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICKS, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICKS, ModBlocks.POLISHED_DRIPSTONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_STAIRS, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_WALL, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_SLAB, Blocks.DRIPSTONE_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_STAIRS, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_WALL, Blocks.DRIPSTONE_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_SLAB, Blocks.DRIPSTONE_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_STAIRS, ModBlocks.POLISHED_DRIPSTONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_WALL, ModBlocks.POLISHED_DRIPSTONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRIPSTONE_SLAB, ModBlocks.POLISHED_DRIPSTONE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_STAIRS, ModBlocks.POLISHED_DRIPSTONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_WALL, ModBlocks.POLISHED_DRIPSTONE);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_SLAB, ModBlocks.POLISHED_DRIPSTONE, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_STAIRS, ModBlocks.DRIPSTONE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_WALL, ModBlocks.DRIPSTONE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_BRICK_SLAB, ModBlocks.DRIPSTONE_BRICKS, 2);

                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_STAIRS, ModBlocks.SALT_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_WALL, ModBlocks.SALT_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_SLAB, ModBlocks.SALT_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT, ModBlocks.SALT_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICKS, ModBlocks.SALT_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICKS, ModBlocks.POLISHED_SALT);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_STAIRS, ModBlocks.SALT_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_WALL, ModBlocks.SALT_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_SLAB, ModBlocks.SALT_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICK_STAIRS, ModBlocks.SALT_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICK_WALL, ModBlocks.SALT_BLOCK);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICK_SLAB, ModBlocks.SALT_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_STAIRS, ModBlocks.POLISHED_SALT);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_WALL, ModBlocks.POLISHED_SALT);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_SALT_SLAB, ModBlocks.POLISHED_SALT, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICK_STAIRS, ModBlocks.POLISHED_SALT);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICK_WALL, ModBlocks.POLISHED_SALT);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICK_SLAB, ModBlocks.POLISHED_SALT, 2);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICK_STAIRS, ModBlocks.SALT_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICK_WALL, ModBlocks.SALT_BRICKS);
                stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SALT_BRICK_SLAB, ModBlocks.SALT_BRICKS, 2);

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

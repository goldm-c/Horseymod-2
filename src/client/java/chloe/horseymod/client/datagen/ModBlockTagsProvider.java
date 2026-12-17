package chloe.horseymod.client.datagen;

import chloe.horseymod.Horseymod2;
import chloe.horseymod.blocks.ModBlockTags;
import chloe.horseymod.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {


    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture)
    {
        super(output, registryLookupFuture);
    }
    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModBlockTags.STEEL_GRATES)
                .add(ModBlocks.getRK(ModBlocks.STEEL_GRATE))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_GRATE))
                .add(ModBlocks.getRK(ModBlocks.STEEL_GRATE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_GRATE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.STEEL_GRATE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_GRATE_STAIRS));

        tag(ModBlockTags.TABLES)
                .add(ModBlocks.getRK(ModBlocks.OAK_TABLE))
                .add(ModBlocks.getRK(ModBlocks.BIRCH_TABLE))
                .add(ModBlocks.getRK(ModBlocks.SPRUCE_TABLE))
                .add(ModBlocks.getRK(ModBlocks.JUNGLE_TABLE))
                .add(ModBlocks.getRK(ModBlocks.ACACIA_TABLE))
                .add(ModBlocks.getRK(ModBlocks.DARK_OAK_TABLE))
                .add(ModBlocks.getRK(ModBlocks.CRIMSON_TABLE))
                .add(ModBlocks.getRK(ModBlocks.WARPED_TABLE))
                .add(ModBlocks.getRK(ModBlocks.MANGROVE_TABLE))
                .add(ModBlocks.getRK(ModBlocks.CHERRY_TABLE))
                .add(ModBlocks.getRK(ModBlocks.BAMBOO_TABLE))
                .add(ModBlocks.getRK(ModBlocks.PALE_OAK_TABLE))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_TABLE));

        tag(ModBlockTags.SALT_REPLACEABLE)
                .add(BlockItemIds.STONE.block())
                .add(BlockItemIds.GRAVEL.block())
                .add(BlockItemIds.SAND.block());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.MALACHITE))
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_MALACHITE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_MALACHITE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_MALACHITE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_MALACHITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.AGED_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.AGED_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.AGED_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.AGED_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.STEEL_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL))
                .add(ModBlocks.getRK(ModBlocks.STEEL_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.STEEL_SLAB))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_SLAB))
                .add(ModBlocks.getRK(ModBlocks.STEEL_BEAM))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_BEAM))
                .add(ModBlocks.getRK(ModBlocks.STEEL_GRATE))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_GRATE))
                .add(ModBlocks.getRK(ModBlocks.STEEL_GRATE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_GRATE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.STEEL_GRATE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_GRATE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.BIG_FLOWER_POT))
                .add(ModBlocks.getRK(ModBlocks.SALT_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.SALT_SLAB))
                .add(ModBlocks.getRK(ModBlocks.SALT_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.SALT_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_SALT))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_SALT_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_SALT_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_SALT_WALL))
                .add(ModBlocks.getRK(ModBlocks.SALT_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.SALT_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.SALT_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.SALT_BRICK_WALL));
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_LOG))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_WOOD))
                .add(ModBlocks.getRK(ModBlocks.NATURAL_WILLOW_WOOD))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_WILLOW_LOG))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_WILLOW_WOOD))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_PLANKS))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_SLAB))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_BUTTON))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_PRESSURE_PLATE))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_FENCE))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_FENCE_GATE))
                .addOptionalTag(ModBlockTags.TABLES);

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.getRK(ModBlocks.MULCH));
        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_LEAVES))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_VINES));

        tag(BlockTags.OVERWORLD_NATURAL_LOGS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_LOG))
                .add(ModBlocks.getRK(ModBlocks.NATURAL_WILLOW_WOOD));

        tag(BlockTags.LOGS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_LOG))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_WOOD))
                .add(ModBlocks.getRK(ModBlocks.NATURAL_WILLOW_WOOD))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_WILLOW_LOG))
                .add(ModBlocks.getRK(ModBlocks.STRIPPED_WILLOW_WOOD));

        tag(BlockTags.LEAVES)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_LEAVES))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_VINES));

        tag(BlockTags.FLOWERS)
                .add(ModBlocks.getRK(ModBlocks.CATTAILS));

        tag(BlockTags.FLOWER_POTS)
                .add(ModBlocks.getRK(ModBlocks.POTTED_WILLOW_SAPLING));

        tag(BlockTags.SLABS)
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_MALACHITE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.SALT_SLAB))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_SALT_SLAB))
                .add(ModBlocks.getRK(ModBlocks.SALT_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.AGED_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.STEEL_GRATE_SLAB))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_GRATE_SLAB));

        tag(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_SLAB));

        tag(BlockTags.STAIRS)
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_MALACHITE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.SALT_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_SALT_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.SALT_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.AGED_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.STEEL_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.STEEL_GRATE_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.RUSTED_STEEL_GRATE_STAIRS));

        tag(BlockTags.WOODEN_STAIRS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_STAIRS));

        tag(BlockTags.WALLS)
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_MALACHITE_WALL))
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_DRIPSTONE_WALL))
                .add(ModBlocks.getRK(ModBlocks.DRIPSTONE_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.SALT_WALL))
                .add(ModBlocks.getRK(ModBlocks.POLISHED_SALT_WALL))
                .add(ModBlocks.getRK(ModBlocks.SALT_BRICK_WALL))
                .add(ModBlocks.getRK(ModBlocks.AGED_BRICK_WALL));

        tag(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_FENCE));

        tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_FENCE_GATE));

        tag(BlockTags.WOODEN_BUTTONS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_BUTTON));

        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_PRESSURE_PLATE));

        tag(BlockTags.WOODEN_DOORS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_DOOR));

        tag(BlockTags.WOODEN_TRAPDOORS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_TRAPDOOR));

        tag(BlockTags.WOODEN_SHELVES)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_SHELF));

        tag(BlockTags.STANDING_SIGNS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_SIGN));
        tag(BlockTags.WALL_SIGNS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_WALL_SIGN));
        tag(BlockTags.CEILING_HANGING_SIGNS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_HANGING_SIGN));
        tag(BlockTags.WALL_HANGING_SIGNS)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_WALL_HANGING_SIGN));

        tag(BlockTags.DIRT)
                .add(ModBlocks.getRK(ModBlocks.MULCH))
                .add(ModBlocks.getRK(ModBlocks.BIG_FLOWER_POT));
        tag(BlockTags.OVERRIDES_MUSHROOM_LIGHT_REQUIREMENT)
                .add(ModBlocks.getRK(ModBlocks.MULCH));
        tag(BlockTags.SUPPORTS_CACTUS)
                .add(ModBlocks.getRK(ModBlocks.BIG_FLOWER_POT));
        tag(BlockTags.UNSTABLE_BOTTOM_CENTER)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_VINES));
    }
}

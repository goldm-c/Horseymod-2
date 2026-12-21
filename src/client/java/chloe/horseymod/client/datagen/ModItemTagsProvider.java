package chloe.horseymod.client.datagen;

import chloe.horseymod.Horseymod2;
import chloe.horseymod.blocks.ModBlockTags;
import chloe.horseymod.blocks.ModBlocks;
import chloe.horseymod.items.ModItemTags;
import chloe.horseymod.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {



    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture, null);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModItemTags.WILLOW_LOGS)
                .add(ModItems.getRK(ModBlocks.WILLOW_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.WILLOW_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_WILLOW_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_WILLOW_WOOD.asItem()))
                .setReplace(true);
        tag(ModItemTags.STRIPPED_WILLOW_LOGS)
                .add(ModItems.getRK(ModBlocks.STRIPPED_WILLOW_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_WILLOW_WOOD.asItem()))
                .setReplace(true);
        tag(ModItemTags.TABLES)
                .add(ModItems.getRK(ModBlocks.OAK_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.BIRCH_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.SPRUCE_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.JUNGLE_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.ACACIA_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.DARK_OAK_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.CRIMSON_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.WARPED_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.MANGROVE_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.CHERRY_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.BAMBOO_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.PALE_OAK_TABLE.asItem()))
                .add(ModItems.getRK(ModBlocks.WILLOW_TABLE.asItem()));
        tag(ModItemTags.STEEL_BLOCKS)
                .add(ModItems.getRK(ModBlocks.STEEL_BLOCK.asItem()))
                .add(ModItems.getRK(ModBlocks.RUSTED_STEEL.asItem()))
                .add(ModItems.getRK(ModBlocks.STEEL_STAIRS.asItem()))
                .add(ModItems.getRK(ModBlocks.RUSTED_STEEL_STAIRS.asItem()))
                .add(ModItems.getRK(ModBlocks.STEEL_SLAB.asItem()))
                .add(ModItems.getRK(ModBlocks.RUSTED_STEEL_SLAB.asItem()))
                .add(ModItems.getRK(ModBlocks.STEEL_BEAM.asItem()))
                .add(ModItems.getRK(ModBlocks.RUSTED_STEEL_BEAM.asItem()))
                .add(ModItems.getRK(ModBlocks.STEEL_GRATE.asItem()))
                .add(ModItems.getRK(ModBlocks.RUSTED_STEEL_GRATE.asItem()))
                .add(ModItems.getRK(ModBlocks.STEEL_GRATE_STAIRS.asItem()))
                .add(ModItems.getRK(ModBlocks.RUSTED_STEEL_GRATE_STAIRS.asItem()))
                .add(ModItems.getRK(ModBlocks.STEEL_GRATE_SLAB.asItem()))
                .add(ModItems.getRK(ModBlocks.RUSTED_STEEL_GRATE_SLAB.asItem()));

        tag(ItemTags.LOGS_THAT_BURN)
                .addOptionalTag(ModItemTags.WILLOW_LOGS);

        tag(ItemTags.PLANKS)
                .add(ModItems.getRK(ModBlocks.WILLOW_PLANKS.asItem()));

        tag(ItemTags.WOODEN_SLABS)
                .add(ModItems.getRK(ModBlocks.WILLOW_SLAB.asItem()));

        tag(ItemTags.WOODEN_STAIRS)
                .add(ModItems.getRK(ModBlocks.WILLOW_STAIRS.asItem()));

        tag(ItemTags.WOODEN_FENCES)
                .add(ModItems.getRK(ModBlocks.WILLOW_FENCE.asItem()));

        tag(ItemTags.FENCE_GATES)
                .add(ModItems.getRK(ModBlocks.WILLOW_FENCE_GATE.asItem()));

        tag(ItemTags.WOODEN_DOORS)
                .add(ModItems.getRK(ModBlocks.WILLOW_DOOR.asItem()));

        tag(ItemTags.WOODEN_TRAPDOORS)
                .add(ModItems.getRK(ModBlocks.WILLOW_TRAPDOOR.asItem()));

        tag(ItemTags.WOODEN_BUTTONS)
                .add(ModItems.getRK(ModBlocks.WILLOW_BUTTON.asItem()));

        tag(ItemTags.WOODEN_PRESSURE_PLATES)
                .add(ModItems.getRK(ModBlocks.WILLOW_PRESSURE_PLATE.asItem()));

        tag(ItemTags.WOODEN_SHELVES)
                .add(ModItems.getRK(ModBlocks.WILLOW_SHELF.asItem()));

        tag(ItemTags.SAPLINGS)
                .add(ModItems.getRK(ModBlocks.WILLOW_SAPLING.asItem()));

        tag(ItemTags.SIGNS)
                .add(ModItems.getRK(ModBlocks.WILLOW_SIGN.asItem()));
        tag(ItemTags.HANGING_SIGNS)
                .add(ModItems.getRK(ModBlocks.WILLOW_HANGING_SIGN.asItem()));

        tag(ItemTags.WALLS)
                .add(ModItems.getRK(ModBlocks.AGED_BRICK_WALL.asItem()))
                .add(ModItems.getRK(ModBlocks.MALACHITE_WALL.asItem()))
                .add(ModItems.getRK(ModBlocks.POLISHED_MALACHITE_WALL.asItem()))
                .add(ModItems.getRK(ModBlocks.MALACHITE_BRICK_WALL.asItem()))
                .add(ModItems.getRK(ModBlocks.DRIPSTONE_WALL.asItem()))
                .add(ModItems.getRK(ModBlocks.POLISHED_DRIPSTONE_WALL.asItem()))
                .add(ModItems.getRK(ModBlocks.DRIPSTONE_BRICK_WALL.asItem()))
                .add(ModItems.getRK(ModBlocks.SALT_WALL.asItem()))
                .add(ModItems.getRK(ModBlocks.POLISHED_SALT_WALL.asItem()))
                .add(ModItems.getRK(ModBlocks.SALT_BRICK_WALL.asItem()));

        tag(ItemTags.BOATS)
                .add(ModItems.getRK(ModItems.WILLOW_BOAT));
        tag(ItemTags.CHEST_BOATS)
                .add(ModItems.getRK(ModItems.WILLOW_CHEST_BOAT));

        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_SLOW_FLAT)
                .add(ModItems.getRK(ModBlocks.STEEL_BLOCK.asItem()))
                .add(ModItems.getRK(ModBlocks.RUSTED_STEEL.asItem()))
                .add(ModItems.getRK(ModBlocks.STEEL_BEAM.asItem()))
                .add(ModItems.getRK(ModBlocks.RUSTED_STEEL_BEAM.asItem()));
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_REGULAR)
                .add(ModItems.getRK(ModBlocks.MULCH.asItem()));
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_SLOW_BOUNCY)
                .add(ModItems.getRK(ModBlocks.AGED_BRICKS.asItem()))
                .add(ModItems.getRK(ModBlocks.MALACHITE.asItem()))
                .add(ModItems.getRK(ModBlocks.MALACHITE_BRICKS.asItem()))
                .add(ModItems.getRK(ModBlocks.POLISHED_MALACHITE.asItem()))
                .add(ModItems.getRK(ModBlocks.POLISHED_DRIPSTONE.asItem()))
                .add(ModItems.getRK(ModBlocks.DRIPSTONE_BRICKS.asItem()))
                .add(ModItems.getRK(ModBlocks.SALT_BLOCK.asItem()))
                .add(ModItems.getRK(ModBlocks.POLISHED_SALT.asItem()))
                .add(ModItems.getRK(ModBlocks.SALT_BRICKS.asItem()));
    }
}

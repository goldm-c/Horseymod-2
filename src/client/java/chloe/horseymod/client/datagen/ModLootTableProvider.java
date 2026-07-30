package chloe.horseymod.client.datagen;


import chloe.horseymod.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootSubProvider {

    public ModLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.MALACHITE);
        add(ModBlocks.MALACHITE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.MALACHITE_STAIRS);
        dropSelf(ModBlocks.MALACHITE_WALL);
        dropSelf(ModBlocks.POLISHED_MALACHITE);
        add(ModBlocks.POLISHED_MALACHITE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.POLISHED_MALACHITE_STAIRS);
        dropSelf(ModBlocks.POLISHED_MALACHITE_WALL);
        add(ModBlocks.DRIPSTONE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.DRIPSTONE_STAIRS);
        dropSelf(ModBlocks.DRIPSTONE_WALL);
        dropSelf(ModBlocks.POLISHED_DRIPSTONE);
        add(ModBlocks.POLISHED_DRIPSTONE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.POLISHED_DRIPSTONE_STAIRS);
        dropSelf(ModBlocks.POLISHED_DRIPSTONE_WALL);
        dropSelf(ModBlocks.AGED_BRICKS);
        add(ModBlocks.AGED_BRICK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.AGED_BRICK_STAIRS);
        dropSelf(ModBlocks.AGED_BRICK_WALL);
        dropSelf(ModBlocks.STEEL_BLOCK);
        add(ModBlocks.STEEL_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.STEEL_BEAM);
        dropSelf(ModBlocks.STEEL_GRATE);
        add(ModBlocks.STEEL_GRATE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.STEEL_GRATE_STAIRS);
        dropSelf(ModBlocks.RUSTED_STEEL);
        add(ModBlocks.RUSTED_STEEL_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.RUSTED_STEEL_BEAM);
        dropSelf(ModBlocks.RUSTED_STEEL_GRATE);
        add(ModBlocks.RUSTED_STEEL_GRATE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.RUSTED_STEEL_GRATE_STAIRS);
        dropSelf(ModBlocks.MULCH);
        dropSelf(ModBlocks.BIG_FLOWER_POT);
        dropSelf(ModBlocks.WILLOW_LOG);
        dropSelf(ModBlocks.WILLOW_WOOD);
        dropOther(ModBlocks.NATURAL_WILLOW_WOOD, ModBlocks.WILLOW_LOG);
        dropSelf(ModBlocks.STRIPPED_WILLOW_LOG);
        dropSelf(ModBlocks.STRIPPED_WILLOW_WOOD);
        dropSelf(ModBlocks.WILLOW_PLANKS);
        dropSelf(ModBlocks.WILLOW_STAIRS);
        add(ModBlocks.WILLOW_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.WILLOW_BUTTON);
        dropSelf(ModBlocks.WILLOW_PRESSURE_PLATE);
        dropSelf(ModBlocks.WILLOW_FENCE);
        dropSelf(ModBlocks.WILLOW_FENCE_GATE);
        dropSelf(ModBlocks.WILLOW_SAPLING);
        createPotFlowerItemTable(ModBlocks.WILLOW_SAPLING);
        createLeavesDrops(ModBlocks.WILLOW_LEAVES, ModBlocks.WILLOW_SAPLING, 0.05f);
        createLeavesDrops(ModBlocks.WILLOW_VINES, ModBlocks.WILLOW_SAPLING, 0.05f);
        createDoorTable(ModBlocks.WILLOW_DOOR);
        dropSelf(ModBlocks.WILLOW_TRAPDOOR);
        createShearsOnlyDrop(ModBlocks.FROGBIT);
    }
}

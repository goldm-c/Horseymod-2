package chloe.horseymod.client.datagen;


import chloe.horseymod.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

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
        dropSelf(ModBlocks.AGED_BRICKS);
        add(ModBlocks.AGED_BRICK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.AGED_BRICK_STAIRS);
        dropSelf(ModBlocks.AGED_BRICK_WALL);
        dropSelf(ModBlocks.MULCH);
        dropSelf(ModBlocks.BIG_FLOWER_POT);
        dropSelf(ModBlocks.WILLOW_LOG);
        dropSelf(ModBlocks.WILLOW_WOOD);
        dropSelf(ModBlocks.STRIPPED_WILLOW_LOG);
        dropSelf(ModBlocks.STRIPPED_WILLOW_WOOD);
        dropSelf(ModBlocks.WILLOW_PLANKS);
        dropSelf(ModBlocks.WILLOW_STAIRS);
        add(ModBlocks.WILLOW_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.WILLOW_BUTTON);
        dropSelf(ModBlocks.WILLOW_PRESSURE_PLATE);
        dropSelf(ModBlocks.WILLOW_FENCE);
        dropSelf(ModBlocks.WILLOW_FENCE_GATE);
    }
}

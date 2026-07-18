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
        dropSelf(ModBlocks.AGED_BRICKS);
        add(ModBlocks.AGED_BRICK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.AGED_BRICK_STAIRS);
        dropSelf(ModBlocks.AGED_BRICK_WALL);
        dropSelf(ModBlocks.WILLOW_LOG);
        dropSelf(ModBlocks.WILLOW_PLANKS);
        dropSelf(ModBlocks.WILLOW_STAIRS);
        add(ModBlocks.WILLOW_SLAB, this::createSlabItemTable);
    }
}

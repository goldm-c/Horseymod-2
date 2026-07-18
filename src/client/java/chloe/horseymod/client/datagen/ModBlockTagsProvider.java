package chloe.horseymod.client.datagen;

import chloe.horseymod.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture)
    {
        super(output, registryLookupFuture);
    }
    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.AGED_BRICKS))
                .add(ModBlocks.getRK(ModBlocks.AGED_BRICK_SLAB))
                .add(ModBlocks.getRK(ModBlocks.AGED_BRICK_STAIRS))
                .add(ModBlocks.getRK(ModBlocks.AGED_BRICK_WALL));
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModBlocks.getRK(ModBlocks.WILLOW_LOG))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_PLANKS))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_SLAB))
                .add(ModBlocks.getRK(ModBlocks.WILLOW_STAIRS));
    }
}

package chloe.horseymod.client.datagen;

import chloe.horseymod.blocks.ModBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.TexturedModel;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.family(ModBlocks.AGED_BRICKS)
                .stairs(ModBlocks.AGED_BRICK_STAIRS)
                .slab(ModBlocks.AGED_BRICK_SLAB)
                .wall(ModBlocks.AGED_BRICK_WALL);

        blockModelGenerators.family(ModBlocks.WILLOW_PLANKS)
                .stairs(ModBlocks.WILLOW_STAIRS)
                .slab(ModBlocks.WILLOW_SLAB);

        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.WILLOW_LOG, TexturedModel.COLUMN_ALT);


    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }

    @Override
    public String getName() {
        return "ModModelProvider";
    }
}

package chloe.horseymod.client.datagen;

import chloe.horseymod.blocks.ModBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.Blocks;
import org.w3c.dom.Text;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.family(ModBlocks.MALACHITE)
                .stairs(ModBlocks.MALACHITE_STAIRS)
                .slab(ModBlocks.MALACHITE_SLAB)
                .wall(ModBlocks.MALACHITE_WALL);

        blockModelGenerators.family(ModBlocks.POLISHED_MALACHITE)
                .stairs(ModBlocks.POLISHED_MALACHITE_STAIRS)
                .slab(ModBlocks.POLISHED_MALACHITE_SLAB)
                .wall(ModBlocks.POLISHED_MALACHITE_WALL);

        blockModelGenerators.family(Blocks.DRIPSTONE_BLOCK)
                .stairs(ModBlocks.DRIPSTONE_STAIRS)
                .slab(ModBlocks.DRIPSTONE_SLAB)
                .wall(ModBlocks.DRIPSTONE_WALL);

        blockModelGenerators.family(ModBlocks.POLISHED_DRIPSTONE)
                .stairs(ModBlocks.POLISHED_DRIPSTONE_STAIRS)
                .slab(ModBlocks.POLISHED_DRIPSTONE_SLAB)
                .wall(ModBlocks.POLISHED_DRIPSTONE_WALL);

        blockModelGenerators.family(ModBlocks.AGED_BRICKS)
                .stairs(ModBlocks.AGED_BRICK_STAIRS)
                .slab(ModBlocks.AGED_BRICK_SLAB)
                .wall(ModBlocks.AGED_BRICK_WALL);

        blockModelGenerators.family(ModBlocks.WILLOW_PLANKS)
                .stairs(ModBlocks.WILLOW_STAIRS)
                .slab(ModBlocks.WILLOW_SLAB)
                .button(ModBlocks.WILLOW_BUTTON)
                .pressurePlate(ModBlocks.WILLOW_PRESSURE_PLATE)
                .fence(ModBlocks.WILLOW_FENCE)
                .fenceGate(ModBlocks.WILLOW_FENCE_GATE);

        blockModelGenerators.createDoor(ModBlocks.WILLOW_DOOR);
        blockModelGenerators.createTrapdoor(ModBlocks.WILLOW_TRAPDOOR);
        blockModelGenerators.createShelf(ModBlocks.WILLOW_SHELF, ModBlocks.STRIPPED_WILLOW_LOG);

        blockModelGenerators.createTrivialCube(ModBlocks.STEEL_BLOCK);

        blockModelGenerators.createTrivialCube(ModBlocks.RUSTED_STEEL);
        blockModelGenerators.family(ModBlocks.STEEL_GRATE)
                .stairs(ModBlocks.STEEL_GRATE_STAIRS)
                .slab(ModBlocks.STEEL_GRATE_SLAB);
        blockModelGenerators.family(ModBlocks.RUSTED_STEEL_GRATE)
                .stairs(ModBlocks.RUSTED_STEEL_GRATE_STAIRS)
                .slab(ModBlocks.RUSTED_STEEL_GRATE_SLAB);

        blockModelGenerators.createTrivialCube(ModBlocks.MULCH);
        blockModelGenerators.createTrivialBlock(ModBlocks.BIG_FLOWER_POT, TexturedModel.CUBE_TOP_BOTTOM);

        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.WILLOW_LOG, TexturedModel.COLUMN_ALT);
        //blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.WILLOW_WOOD, TexturedModel.);
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.STRIPPED_WILLOW_LOG, TexturedModel.COLUMN_ALT);
        //blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.STRIPPED_WILLOW_WOOD, TexturedModel.COLUMN_ALT);
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.STEEL_BEAM, TexturedModel.COLUMN_ALT);
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.RUSTED_STEEL_BEAM, TexturedModel.COLUMN_ALT);

        //blockModelGenerators.createTintedLeaves(ModBlocks.WILLOW_LEAVES, TexturedModel.LEAVES, ARGB.opaque(0xA0FF60));
        //blockModelGenerators.createDoublePlant(ModBlocks.CATTAILS, BlockModelGenerators.PlantType.NOT_TINTED);
        //blockModelGenerators.createPlant(ModBlocks.WILLOW_SAPLING, ModBlocks.POTTED_WILLOW_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }

    @Override
    public String getName() {
        return "ModModelProvider";
    }
}

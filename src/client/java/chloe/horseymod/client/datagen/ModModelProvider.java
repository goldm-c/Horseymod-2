package chloe.horseymod.client.datagen;

import chloe.horseymod.Horseymod2;
import chloe.horseymod.blocks.ModBlocks;
import chloe.horseymod.items.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.BlockFamily;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;

import java.util.Optional;

import static net.minecraft.client.data.models.BlockModelGenerators.createSimpleBlock;
import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    public static final BlockFamily WILLOW_FAMILY =
            new BlockFamily.Builder(ModBlocks.WILLOW_PLANKS)
                    .log(ModBlocks.WILLOW_LOG)
                    .strippedLog(ModBlocks.STRIPPED_WILLOW_LOG)
                    .stairs(ModBlocks.WILLOW_STAIRS)
                    .slab(ModBlocks.WILLOW_SLAB)
                    .button(ModBlocks.WILLOW_BUTTON)
                    .pressurePlate(ModBlocks.WILLOW_PRESSURE_PLATE)
                    .door(ModBlocks.WILLOW_DOOR)
                    .trapdoor(ModBlocks.WILLOW_TRAPDOOR)
                    .fence(ModBlocks.WILLOW_FENCE)
                    .fenceGate(ModBlocks.WILLOW_FENCE_GATE)
                    .sign(ModBlocks.WILLOW_SIGN, ModBlocks.WILLOW_WALL_SIGN)
                    .hangingSign(ModBlocks.WILLOW_HANGING_SIGN, ModBlocks.WILLOW_WALL_HANGING_SIGN)
                    .getFamily();

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.family(ModBlocks.WILLOW_PLANKS).generateFor(ModModelProvider.WILLOW_FAMILY);
        blockModelGenerators.createShelf(ModBlocks.WILLOW_SHELF, ModBlocks.STRIPPED_WILLOW_LOG);

        blockModelGenerators.family(ModBlocks.MALACHITE)
                .stairs(ModBlocks.MALACHITE_STAIRS)
                .slab(ModBlocks.MALACHITE_SLAB)
                .wall(ModBlocks.MALACHITE_WALL);

        blockModelGenerators.family(ModBlocks.POLISHED_MALACHITE)
                .stairs(ModBlocks.POLISHED_MALACHITE_STAIRS)
                .wall(ModBlocks.POLISHED_MALACHITE_WALL);

        blockModelGenerators.family(ModBlocks.MALACHITE_BRICKS)
                .stairs(ModBlocks.MALACHITE_BRICK_STAIRS)
                .slab(ModBlocks.MALACHITE_BRICK_SLAB)
                .wall(ModBlocks.MALACHITE_BRICK_WALL);

        blockModelGenerators.family(Blocks.DRIPSTONE_BLOCK)
                .stairs(ModBlocks.DRIPSTONE_STAIRS)
                .slab(ModBlocks.DRIPSTONE_SLAB)
                .wall(ModBlocks.DRIPSTONE_WALL);

        blockModelGenerators.family(ModBlocks.POLISHED_DRIPSTONE)
                .stairs(ModBlocks.POLISHED_DRIPSTONE_STAIRS)
                .wall(ModBlocks.POLISHED_DRIPSTONE_WALL);

        blockModelGenerators.family(ModBlocks.DRIPSTONE_BRICKS)
                .stairs(ModBlocks.DRIPSTONE_BRICK_STAIRS)
                .slab(ModBlocks.DRIPSTONE_BRICK_SLAB)
                .wall(ModBlocks.DRIPSTONE_BRICK_WALL);

        blockModelGenerators.family(ModBlocks.SALT_BLOCK)
                .stairs(ModBlocks.SALT_STAIRS)
                .slab(ModBlocks.SALT_SLAB)
                .wall(ModBlocks.SALT_WALL);

        blockModelGenerators.family(ModBlocks.POLISHED_SALT)
                .stairs(ModBlocks.POLISHED_SALT_STAIRS)
                .wall(ModBlocks.POLISHED_SALT_WALL);

        blockModelGenerators.family(ModBlocks.SALT_BRICKS)
                .stairs(ModBlocks.SALT_BRICK_STAIRS)
                .slab(ModBlocks.SALT_BRICK_SLAB)
                .wall(ModBlocks.SALT_BRICK_WALL);

        blockModelGenerators.family(ModBlocks.AGED_BRICKS)
                .stairs(ModBlocks.AGED_BRICK_STAIRS)
                .slab(ModBlocks.AGED_BRICK_SLAB)
                .wall(ModBlocks.AGED_BRICK_WALL);

        blockModelGenerators.family(ModBlocks.STEEL_BLOCK)
                .stairs(ModBlocks.STEEL_STAIRS);

        blockModelGenerators.family(ModBlocks.RUSTED_STEEL)
                .stairs(ModBlocks.RUSTED_STEEL_STAIRS);

        blockModelGenerators.family(ModBlocks.STEEL_GRATE)
                .stairs(ModBlocks.STEEL_GRATE_STAIRS)
                .slab(ModBlocks.STEEL_GRATE_SLAB);
        blockModelGenerators.family(ModBlocks.RUSTED_STEEL_GRATE)
                .stairs(ModBlocks.RUSTED_STEEL_GRATE_STAIRS)
                .slab(ModBlocks.RUSTED_STEEL_GRATE_SLAB);

        blockModelGenerators.createTrivialCube(ModBlocks.MULCH);

        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.WILLOW_LOG, TexturedModel.COLUMN_ALT);
        //blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.WILLOW_WOOD, TexturedModel.);
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.STRIPPED_WILLOW_LOG, TexturedModel.COLUMN_ALT);
        //blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.STRIPPED_WILLOW_WOOD, TexturedModel.COLUMN_ALT);
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.STEEL_BEAM, TexturedModel.COLUMN_ALT);
        blockModelGenerators.createAxisAlignedPillarBlock(ModBlocks.RUSTED_STEEL_BEAM, TexturedModel.COLUMN_ALT);

        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.OAK_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.OAK_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.BIRCH_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.BIRCH_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.SPRUCE_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.SPRUCE_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.JUNGLE_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.JUNGLE_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.ACACIA_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.ACACIA_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.DARK_OAK_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.DARK_OAK_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.CRIMSON_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.CRIMSON_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.WARPED_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.WARPED_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.MANGROVE_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.MANGROVE_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.CHERRY_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.CHERRY_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.BAMBOO_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.BAMBOO_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.PALE_OAK_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.PALE_OAK_TABLE));
        CustomBlockStateModelGenerator.registerTable(blockModelGenerators, ModBlocks.WILLOW_TABLE, CustomBlockStateModelGenerator.cubeTopBottomMapping(ModBlocks.WILLOW_TABLE));

        //blockModelGenerators.createTintedLeaves(ModBlocks.WILLOW_LEAVES, TexturedModel.LEAVES, ARGB.opaque(0xA0FF60));
        //blockModelGenerators.createDoublePlant(ModBlocks.CATTAILS, BlockModelGenerators.PlantType.NOT_TINTED);
        //blockModelGenerators.createPlant(ModBlocks.WILLOW_SAPLING, ModBlocks.POTTED_WILLOW_SAPLING, BlockModelGenerators.PlantType.NOT_TINTED);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.WILLOW_BOAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WILLOW_CHEST_BOAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SALT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DUCK_SPAWN_EGG, ModelTemplates.FLAT_ITEM);
    }

    public static class CustomBlockStateModelGenerator {
        public static final ModelTemplate TABLE = block("table_template", TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);

        private static ModelTemplate block(String parent, TextureSlot... requiredTextureKeys) {
            return new ModelTemplate(Optional.of(Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "block/" + parent)), Optional.empty(), requiredTextureKeys);
        }

        public static TextureMapping cubeTopBottomMapping(Block block) {
            return new TextureMapping()
                    .put(TextureSlot.TOP, new Material(ModelLocationUtils.getModelLocation(block, "_top")))
                    .put(TextureSlot.BOTTOM, new Material(ModelLocationUtils.getModelLocation(block, "_bottom")))
                    .put(TextureSlot.SIDE, new Material(ModelLocationUtils.getModelLocation(block, "_side")));
        }

        public static void registerTable(BlockModelGenerators generator, Block table, TextureMapping textures) {
            Identifier tableModel = TABLE.create(table, textures, generator.modelOutput);
            generator.blockStateOutput.accept(createSimpleBlock(table, plainVariant(tableModel)));
            generator.registerSimpleItemModel(table, tableModel);
        }
    }
    @Override
    public String getName() {
        return "ModModelProvider";
    }
}

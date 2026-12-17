package chloe.horseymod.blocks;

import chloe.horseymod.Horseymod2;
import chloe.horseymod.world.ModTreeGrower;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PlaceOnWaterBlockItem;
import net.minecraft.world.level.block.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;


public class ModBlocks {
    public static final Identifier WILLOW_TYPE_ID = Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "willow");
    public static final BlockSetType WILLOW_BLOCK_SET_TYPE = BlockSetTypeBuilder.copyOf(BlockSetType.ACACIA).build(WILLOW_TYPE_ID);
    public static final WoodType WILLOW_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.ACACIA).register(WILLOW_TYPE_ID, WILLOW_BLOCK_SET_TYPE);

    public static final Block MALACHITE = registerBlock("malachite",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF).mapColor(MapColor.WARPED_NYLIUM));
    public static final Block MALACHITE_SLAB = registerBlock("malachite_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.MALACHITE));
    public static final Block MALACHITE_STAIRS = registerBlock("malachite_stairs",
            settings -> new StairBlock(ModBlocks.MALACHITE.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.MALACHITE));
    public static final Block MALACHITE_WALL = registerBlock("malachite_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.MALACHITE));
    public static final Block POLISHED_MALACHITE = registerBlock("polished_malachite",
            Block::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.MALACHITE));
    public static final Block POLISHED_MALACHITE_SLAB = registerBlock("polished_malachite_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.MALACHITE));
    public static final Block POLISHED_MALACHITE_STAIRS = registerBlock("polished_malachite_stairs",
            settings -> new StairBlock(ModBlocks.MALACHITE.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.MALACHITE));
    public static final Block POLISHED_MALACHITE_WALL = registerBlock("polished_malachite_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.MALACHITE));
    public static final Block MALACHITE_BRICKS = registerBlock("malachite_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.MALACHITE));
    public static final Block MALACHITE_BRICK_SLAB = registerBlock("malachite_brick_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.MALACHITE));
    public static final Block MALACHITE_BRICK_STAIRS = registerBlock("malachite_brick_stairs",
            settings -> new StairBlock(ModBlocks.MALACHITE.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.MALACHITE));
    public static final Block MALACHITE_BRICK_WALL = registerBlock("malachite_brick_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.MALACHITE));

    public static final Block DRIPSTONE_SLAB = registerBlock("dripstone_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block DRIPSTONE_STAIRS = registerBlock("dripstone_stairs",
            settings -> new StairBlock(Blocks.DRIPSTONE_BLOCK.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block DRIPSTONE_WALL = registerBlock("dripstone_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block POLISHED_DRIPSTONE = registerBlock("polished_dripstone",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block POLISHED_DRIPSTONE_SLAB = registerBlock("polished_dripstone_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block POLISHED_DRIPSTONE_STAIRS = registerBlock("polished_dripstone_stairs",
            settings -> new StairBlock(Blocks.DRIPSTONE_BLOCK.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block POLISHED_DRIPSTONE_WALL = registerBlock("polished_dripstone_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block DRIPSTONE_BRICKS = registerBlock("dripstone_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block DRIPSTONE_BRICK_SLAB = registerBlock("dripstone_brick_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block DRIPSTONE_BRICK_STAIRS = registerBlock("dripstone_brick_stairs",
            settings -> new StairBlock(Blocks.DRIPSTONE_BLOCK.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    public static final Block DRIPSTONE_BRICK_WALL = registerBlock("dripstone_brick_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));

    public static final Block SALT_BLOCK = registerBlock("salt_block",
            Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(1.5F).requiresCorrectToolForDrops().sound(SoundType.CALCITE));
    public static final Block SALT_SLAB = registerBlock("salt_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.SALT_BLOCK));
    public static final Block SALT_STAIRS = registerBlock("salt_stairs",
            settings -> new StairBlock(ModBlocks.SALT_BLOCK.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.SALT_BLOCK));
    public static final Block SALT_WALL = registerBlock("salt_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.SALT_BLOCK));
    public static final Block POLISHED_SALT = registerBlock("polished_salt",
            Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(1.5F).requiresCorrectToolForDrops().sound(SoundType.CALCITE));
    public static final Block POLISHED_SALT_SLAB = registerBlock("polished_salt_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.SALT_BLOCK));
    public static final Block POLISHED_SALT_STAIRS = registerBlock("polished_salt_stairs",
            settings -> new StairBlock(ModBlocks.SALT_BLOCK.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.SALT_BLOCK));
    public static final Block POLISHED_SALT_WALL = registerBlock("polished_salt_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.SALT_BLOCK));
    public static final Block SALT_BRICKS = registerBlock("salt_bricks",
            Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(1.5F).requiresCorrectToolForDrops().sound(SoundType.CALCITE));
    public static final Block SALT_BRICK_SLAB = registerBlock("salt_brick_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.SALT_BRICKS));
    public static final Block SALT_BRICK_STAIRS = registerBlock("salt_brick_stairs",
            settings -> new StairBlock(ModBlocks.SALT_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.SALT_BRICKS));
    public static final Block SALT_BRICK_WALL = registerBlock("salt_brick_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.SALT_BRICKS));

    public static final Block AGED_BRICKS = registerBlock("aged_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).sound(SoundType.NETHER_BRICKS));
    public static final Block AGED_BRICK_SLAB = registerBlock("aged_brick_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.AGED_BRICKS));
    public static final Block AGED_BRICK_STAIRS = registerBlock("aged_brick_stairs",
            settings -> new StairBlock(ModBlocks.AGED_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.AGED_BRICKS));
    public static final Block AGED_BRICK_WALL = registerBlock("aged_brick_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.AGED_BRICKS));

    public static final Block STEEL_BLOCK = registerBlock("steel_block",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
    public static final Block STEEL_SLAB = registerBlock("steel_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
    public static final Block STEEL_STAIRS = registerBlock("steel_stairs",
            settings -> new StairBlock(ModBlocks.STEEL_BLOCK.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.STEEL_BLOCK));
    public static final Block RUSTED_STEEL = registerBlock("rusted_steel",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.TERRACOTTA_RED).strength(4.0F, 5.0F));
    public static final Block RUSTED_STEEL_SLAB = registerBlock("rusted_steel_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.TERRACOTTA_RED).strength(4.0F, 5.0F));
    public static final Block RUSTED_STEEL_STAIRS = registerBlock("rusted_steel_stairs",
            settings -> new StairBlock(ModBlocks.RUSTED_STEEL.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.RUSTED_STEEL));

    public static final Block STEEL_BEAM = registerBlock("steel_beam",
            RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
    public static final Block RUSTED_STEEL_BEAM = registerBlock("rusted_steel_beam",
            RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).mapColor(MapColor.TERRACOTTA_RED).strength(4.0F, 5.0F));
    public static final Block STEEL_GRATE = registerBlock("steel_grate",
            WaterloggedTransparentBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(3.0F, 6.0F).noOcclusion().isSuffocating(Blocks::never).sound(SoundType.COPPER_GRATE));
    public static final Block RUSTED_STEEL_GRATE = registerBlock("rusted_steel_grate",
            WaterloggedTransparentBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.STEEL_GRATE).mapColor(MapColor.TERRACOTTA_RED).strength(2.5F, 5.0F));
    public static final Block STEEL_GRATE_SLAB = registerBlock("steel_grate_slab",
            TransparentSlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.STEEL_GRATE));
    public static final Block RUSTED_STEEL_GRATE_SLAB = registerBlock("rusted_steel_grate_slab",
            TransparentSlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.RUSTED_STEEL_GRATE));
    public static final Block STEEL_GRATE_STAIRS = registerBlock("steel_grate_stairs",
            settings -> new TransparentStairBlock(ModBlocks.STEEL_GRATE.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.STEEL_GRATE));
    public static final Block RUSTED_STEEL_GRATE_STAIRS = registerBlock("rusted_steel_grate_stairs",
            settings -> new TransparentStairBlock(ModBlocks.RUSTED_STEEL_GRATE.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.RUSTED_STEEL_GRATE));

    public static final Block MULCH = registerBlock("mulch",
            Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(0.5F).sound(SoundType.CROP));
    public static final Block BIG_FLOWER_POT = registerBlock("big_flower_pot",
            Block::new, BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_ORANGE).sound(SoundType.DECORATED_POT).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.25F, 4.2F));

    public static final Block WILLOW_LOG = registerBlock("willow_log",
            RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_LOG).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block WILLOW_WOOD = registerBlock("willow_wood",
            RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_WOOD).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block NATURAL_WILLOW_WOOD = registerBlockWithoutItem("natural_willow_wood",
            RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_WOOD).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block STRIPPED_WILLOW_LOG = registerBlock("stripped_willow_log",
            RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_LOG).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block STRIPPED_WILLOW_WOOD = registerBlock("stripped_willow_wood",
            RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_WOOD).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block WILLOW_PLANKS = registerBlock("willow_planks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block WILLOW_SLAB = registerBlock("willow_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.WILLOW_PLANKS));
    public static final Block WILLOW_STAIRS = registerBlock("willow_stairs",
            settings -> new StairBlock(ModBlocks.WILLOW_PLANKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.WILLOW_PLANKS));
    public static final Block WILLOW_BUTTON = registerBlock("willow_button",
            settings -> new ButtonBlock(ModBlocks.WILLOW_BLOCK_SET_TYPE, 30, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_BUTTON));
    public static final Block WILLOW_PRESSURE_PLATE = registerBlock("willow_pressure_plate",
            settings -> new PressurePlateBlock(ModBlocks.WILLOW_BLOCK_SET_TYPE, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PRESSURE_PLATE).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block WILLOW_FENCE = registerBlock("willow_fence",
            FenceBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.WILLOW_PLANKS));
    public static final Block WILLOW_FENCE_GATE = registerBlock("willow_fence_gate",
            settings -> new FenceGateBlock(ModBlocks.WILLOW_WOOD_TYPE, settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.WILLOW_PLANKS));
    public static final Block WILLOW_DOOR = registerBlock("willow_door",
            settings -> new DoorBlock(ModBlocks.WILLOW_BLOCK_SET_TYPE, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_DOOR).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block WILLOW_TRAPDOOR = registerBlock("willow_trapdoor",
            settings -> new TrapDoorBlock(ModBlocks.WILLOW_BLOCK_SET_TYPE, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_TRAPDOOR).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block WILLOW_SHELF = registerBlock("willow_shelf",
            ShelfBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_SHELF).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block WILLOW_SIGN = registerBlockWithoutItem("willow_sign",
            settings -> new StandingSignBlock(ModBlocks.WILLOW_WOOD_TYPE, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_SIGN).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block WILLOW_WALL_SIGN = registerBlockWithoutItem("willow_wall_sign",
            settings -> new WallSignBlock(ModBlocks.WILLOW_WOOD_TYPE, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_WALL_SIGN).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block WILLOW_HANGING_SIGN = registerBlockWithoutItem("willow_hanging_sign",
            settings -> new CeilingHangingSignBlock(ModBlocks.WILLOW_WOOD_TYPE, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_HANGING_SIGN).mapColor(MapColor.COLOR_LIGHT_GRAY));
    public static final Block WILLOW_WALL_HANGING_SIGN = registerBlockWithoutItem("willow_wall_hanging_sign",
            settings -> new WallHangingSignBlock(ModBlocks.WILLOW_WOOD_TYPE, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_WALL_HANGING_SIGN).mapColor(MapColor.COLOR_LIGHT_GRAY));

    public static final Block WILLOW_LEAVES = registerBlock("willow_leaves",
            settings -> new TintedParticleLeavesBlock(0.01f, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_LEAVES));
    public static final Block WILLOW_VINES = registerBlock("willow_vines",
            settings -> new WillowVinesBlock(0.01f, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_LEAVES).noCollision().pushReaction(PushReaction.DESTROY));
    public static final Block WILLOW_SAPLING = registerBlock("willow_sapling",
            settings -> new SaplingBlock(ModTreeGrower.WILLOW, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_SAPLING));
    public static final Block POTTED_WILLOW_SAPLING = registerBlockWithoutItem("potted_willow_sapling",
            settings -> new FlowerPotBlock(ModBlocks.WILLOW_SAPLING, settings), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_ACACIA_SAPLING));

    public static final Block OAK_TABLE = registerBlock("oak_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block BIRCH_TABLE = registerBlock("birch_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BIRCH_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block SPRUCE_TABLE = registerBlock("spruce_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.SPRUCE_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block JUNGLE_TABLE = registerBlock("jungle_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block ACACIA_TABLE = registerBlock("acacia_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block DARK_OAK_TABLE = registerBlock("dark_oak_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DARK_OAK_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block CRIMSON_TABLE = registerBlock("crimson_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block WARPED_TABLE = registerBlock("warped_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WARPED_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block MANGROVE_TABLE = registerBlock("mangrove_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.MANGROVE_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block CHERRY_TABLE = registerBlock("cherry_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CHERRY_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block BAMBOO_TABLE = registerBlock("bamboo_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block PALE_OAK_TABLE = registerBlock("pale_oak_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.PALE_OAK_PLANKS).noOcclusion().isSuffocating(Blocks::never));
    public static final Block WILLOW_TABLE = registerBlock("willow_table",
            TableBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.WILLOW_PLANKS).noOcclusion().isSuffocating(Blocks::never));

    public static final Block CATTAILS = registerBlock("cattails",
            TallWaterFlowerBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ROSE_BUSH));
    public static final Block FROGBIT = registerWaterBlock("frogbit",
            FloatingPlantBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.LILY_PAD).noCollision().noOcclusion());

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }



    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function, BlockBehaviour.Properties properties)
    {
        ResourceKey<Block> blockKey = keyOfBlock(name);
        ResourceKey<Item> itemKey = keyOfItem(name);

        Block block = function.apply(properties.setId(blockKey));
        BlockItem blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());

        Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    private static Block registerWaterBlock(String name, Function<BlockBehaviour.Properties, Block> function, BlockBehaviour.Properties properties)
    {
        ResourceKey<Block> blockKey = keyOfBlock(name);
        ResourceKey<Item> itemKey = keyOfItem(name);

        Block block = function.apply(properties.setId(blockKey));
        BlockItem blockItem = new PlaceOnWaterBlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());

        Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    private static Block registerBlockWithoutItem(String name, Function<BlockBehaviour.Properties, Block> function, BlockBehaviour.Properties properties)
    {
        ResourceKey<Block> blockKey = keyOfBlock(name);
        Block block = function.apply(properties.setId(blockKey));
        return Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
    }

    private static ResourceKey<Block> keyOfBlock(String name) {
        return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, name));
    }

    private static ResourceKey<Item> keyOfItem(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, name));
    }

    public static void registerModBlocks() {
        Horseymod2.LOGGER.info("Registering blocks");

        BlockEntityTypes.SIGN.addValidBlock(WILLOW_SIGN);
        BlockEntityTypes.SIGN.addValidBlock(WILLOW_WALL_SIGN);
        BlockEntityTypes.HANGING_SIGN.addValidBlock(WILLOW_HANGING_SIGN);
        BlockEntityTypes.HANGING_SIGN.addValidBlock(WILLOW_WALL_HANGING_SIGN);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
            output.accept(OAK_TABLE.asItem());
            output.accept(SPRUCE_TABLE.asItem());
            output.accept(BIRCH_TABLE.asItem());
            output.accept(JUNGLE_TABLE.asItem());
            output.accept(ACACIA_TABLE.asItem());
            output.accept(DARK_OAK_TABLE.asItem());
            output.accept(MANGROVE_TABLE.asItem());
            output.accept(CHERRY_TABLE.asItem());
            output.accept(PALE_OAK_TABLE.asItem());
            output.accept(BAMBOO_TABLE.asItem());
            output.accept(CRIMSON_TABLE.asItem());
            output.accept(WARPED_TABLE.asItem());
            output.accept(WILLOW_LOG.asItem());
            output.accept(WILLOW_WOOD.asItem());
            output.accept(STRIPPED_WILLOW_LOG.asItem());
            output.accept(STRIPPED_WILLOW_WOOD.asItem());
            output.accept(WILLOW_PLANKS.asItem());
            output.accept(WILLOW_STAIRS.asItem());
            output.accept(WILLOW_SLAB.asItem());
            output.accept(WILLOW_FENCE.asItem());
            output.accept(WILLOW_FENCE_GATE.asItem());
            output.accept(WILLOW_DOOR.asItem());
            output.accept(WILLOW_TRAPDOOR.asItem());
            output.accept(WILLOW_TABLE.asItem());
            output.accept(WILLOW_BUTTON.asItem());
            output.accept(WILLOW_PRESSURE_PLATE.asItem());
            output.accept(DRIPSTONE_STAIRS.asItem());
            output.accept(DRIPSTONE_SLAB.asItem());
            output.accept(DRIPSTONE_WALL.asItem());
            output.accept(POLISHED_DRIPSTONE.asItem());
            output.accept(POLISHED_DRIPSTONE_STAIRS.asItem());
            output.accept(POLISHED_DRIPSTONE_SLAB.asItem());
            output.accept(POLISHED_DRIPSTONE_WALL.asItem());
            output.accept(DRIPSTONE_BRICKS.asItem());
            output.accept(DRIPSTONE_BRICK_STAIRS.asItem());
            output.accept(DRIPSTONE_BRICK_SLAB.asItem());
            output.accept(DRIPSTONE_BRICK_WALL.asItem());
            output.accept(SALT_BLOCK.asItem());
            output.accept(SALT_STAIRS.asItem());
            output.accept(SALT_SLAB.asItem());
            output.accept(SALT_WALL.asItem());
            output.accept(POLISHED_SALT.asItem());
            output.accept(POLISHED_SALT_STAIRS.asItem());
            output.accept(POLISHED_SALT_SLAB.asItem());
            output.accept(POLISHED_SALT_WALL.asItem());
            output.accept(SALT_BRICKS.asItem());
            output.accept(SALT_BRICK_STAIRS.asItem());
            output.accept(SALT_BRICK_SLAB.asItem());
            output.accept(SALT_BRICK_WALL.asItem());
            output.accept(MALACHITE.asItem());
            output.accept(MALACHITE_STAIRS.asItem());
            output.accept(MALACHITE_SLAB.asItem());
            output.accept(MALACHITE_WALL.asItem());
            output.accept(POLISHED_MALACHITE.asItem());
            output.accept(POLISHED_MALACHITE_STAIRS.asItem());
            output.accept(POLISHED_MALACHITE_SLAB.asItem());
            output.accept(POLISHED_MALACHITE_WALL.asItem());
            output.accept(MALACHITE_BRICKS.asItem());
            output.accept(MALACHITE_BRICK_STAIRS.asItem());
            output.accept(MALACHITE_BRICK_SLAB.asItem());
            output.accept(MALACHITE_BRICK_WALL.asItem());
            output.accept(AGED_BRICKS.asItem());
            output.accept(AGED_BRICK_STAIRS.asItem());
            output.accept(AGED_BRICK_SLAB.asItem());
            output.accept(AGED_BRICK_WALL.asItem());
            output.accept(STEEL_BLOCK.asItem());
            output.accept(STEEL_STAIRS.asItem());
            output.accept(STEEL_SLAB.asItem());
            output.accept(STEEL_BEAM.asItem());
            output.accept(STEEL_GRATE.asItem());
            output.accept(STEEL_GRATE_STAIRS.asItem());
            output.accept(STEEL_GRATE_SLAB.asItem());
            output.accept(RUSTED_STEEL.asItem());
            output.accept(RUSTED_STEEL_STAIRS.asItem());
            output.accept(RUSTED_STEEL_SLAB.asItem());
            output.accept(RUSTED_STEEL_BEAM.asItem());
            output.accept(RUSTED_STEEL_GRATE.asItem());
            output.accept(RUSTED_STEEL_GRATE_STAIRS.asItem());
            output.accept(RUSTED_STEEL_GRATE_SLAB.asItem());
            output.accept(BIG_FLOWER_POT.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(output -> {
            output.accept(MULCH.asItem());
            output.accept(DRIPSTONE_STAIRS.asItem());
            output.accept(DRIPSTONE_SLAB.asItem());
            output.accept(DRIPSTONE_WALL.asItem());
            output.accept(SALT_BLOCK.asItem());
            output.accept(SALT_STAIRS.asItem());
            output.accept(SALT_SLAB.asItem());
            output.accept(SALT_WALL.asItem());
            output.accept(MALACHITE.asItem());
            output.accept(MALACHITE_STAIRS.asItem());
            output.accept(MALACHITE_SLAB.asItem());
            output.accept(MALACHITE_WALL.asItem());
            output.accept(WILLOW_LOG.asItem());
            output.accept(WILLOW_LEAVES.asItem());
            output.accept(WILLOW_VINES.asItem());
            output.accept(WILLOW_SAPLING.asItem());
            output.accept(CATTAILS.asItem());
            output.accept(FROGBIT.asItem());
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
            output.accept(WILLOW_SHELF.asItem());
        });
    }
}

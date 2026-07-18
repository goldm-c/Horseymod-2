package chloe.horseymod.blocks;

import chloe.horseymod.Horseymod2;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;


public class ModBlocks {
    public static final Block AGED_BRICKS = registerBlock("aged_bricks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).sound(SoundType.NETHER_BRICKS));
    public static final Block AGED_BRICK_SLAB = registerBlock("aged_brick_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.AGED_BRICKS));
    public static final Block AGED_BRICK_STAIRS = registerBlock("aged_brick_stairs",
            settings -> new StairBlock(ModBlocks.AGED_BRICKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.AGED_BRICKS));
    public static final Block AGED_BRICK_WALL = registerBlock("aged_brick_wall",
            WallBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.AGED_BRICKS));

    public static final Block WILLOW_LOG = registerBlock("willow_log",
            RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_LOG));
    public static final Block WILLOW_PLANKS = registerBlock("willow_planks",
            Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_PLANKS).mapColor(MapColor.COLOR_LIGHT_GRAY));

    public static final Block WILLOW_SLAB = registerBlock("willow_slab",
            SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ModBlocks.WILLOW_PLANKS));
    public static final Block WILLOW_STAIRS = registerBlock("willow_stairs",
            settings -> new StairBlock(ModBlocks.WILLOW_PLANKS.defaultBlockState(), settings), BlockBehaviour.Properties.ofFullCopy(ModBlocks.WILLOW_PLANKS));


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

    private static ResourceKey<Block> keyOfBlock(String name) {
        return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, name));
    }

    private static ResourceKey<Item> keyOfItem(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, name));
    }

    public static void registerModBlocks() {
        Horseymod2.LOGGER.info("Registering blocks");
    }
}

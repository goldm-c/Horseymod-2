package chloe.horseymod.blocks;

import chloe.horseymod.Horseymod2;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModBlockTags {
    public static final TagKey<Block> STEEL_GRATES = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "steel_grates"));
    public static final TagKey<Block> STEEL_BLOCKS = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "steel_blocks"));
    public static final TagKey<Block> TABLES = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "tables"));
    public static final TagKey<Block> SALT_REPLACEABLE = TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "salt_replaceable"));
}

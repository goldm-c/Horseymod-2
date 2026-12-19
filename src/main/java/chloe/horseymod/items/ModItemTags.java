package chloe.horseymod.items;

import chloe.horseymod.Horseymod2;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModItemTags {
    public static final TagKey<Item> WILLOW_LOGS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "willow_logs"));
    public static final TagKey<Item> STRIPPED_WILLOW_LOGS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "stripped_willow_logs"));
    public static final TagKey<Item> TABLES = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "tables"));
    public static final TagKey<Item> STEEL_BLOCKS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "steel_blocks"));
}

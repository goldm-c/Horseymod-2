package chloe.horseymod.items;

import chloe.horseymod.Horseymod2;
import chloe.horseymod.blocks.ModBlocks;
import chloe.horseymod.entities.ModEntities;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;

import java.util.function.Function;

public class ModItems {
    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }

    public static final Item WILLOW_BOAT = registerItem("willow_boat",
            properties -> new BoatItem(ModEntities.WILLOW_BOAT, properties.stacksTo(1)));
    public static final Item WILLOW_CHEST_BOAT = registerItem("willow_chest_boat",
            properties -> new BoatItem(ModEntities.WILLOW_CHEST_BOAT, properties.stacksTo(1)));
    public static final Item WILLOW_SIGN = registerItem("willow_sign",
            properties -> new SignItem(ModBlocks.WILLOW_SIGN, ModBlocks.WILLOW_WALL_SIGN, properties));
    public static final Item WILLOW_HANGING_SIGN = registerItem("willow_hanging_sign",
            properties -> new HangingSignItem(ModBlocks.WILLOW_HANGING_SIGN, ModBlocks.WILLOW_WALL_HANGING_SIGN, properties));
    public static final Item SALT = registerItem("salt", Item::new);
    public static final Item DUCK_SPAWN_EGG = registerItem("duck_spawn_egg",
            properties -> new SpawnEggItem(properties.spawnEgg(ModEntities.DUCK)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, name)))));
    }

    public static void registerModItems() {
        Horseymod2.LOGGER.info("Registering Mod Items for " + Horseymod2.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
            output.accept(WILLOW_SIGN);
            output.accept(WILLOW_HANGING_SIGN);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.accept(WILLOW_BOAT);
            output.accept(WILLOW_CHEST_BOAT);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(SALT);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(output -> {
            output.accept(DUCK_SPAWN_EGG);
        });

    }
}

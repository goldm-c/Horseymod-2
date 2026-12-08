package chloe.horseymod;

import chloe.horseymod.blocks.ModBlockEntities;
import chloe.horseymod.blocks.ModBlocks;
import chloe.horseymod.entities.ModEntities;
import chloe.horseymod.items.ModItems;
import chloe.horseymod.world.ModWorldGeneration;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.registry.CompostableRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Horseymod2 implements ModInitializer {
	public static final String MOD_ID = "horseymod-2";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		ModBlocks.registerModBlocks();
		ModBlockEntities.initialize();
		ModItems.registerModItems();
		ModEntities.registerModEntities();
		ModWorldGeneration.generateModWorldGen();

		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_LOG, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_WOOD, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_WILLOW_LOG, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_WILLOW_WOOD, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_PLANKS, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_SLAB, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_STAIRS, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_FENCE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_FENCE_GATE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_LEAVES, 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_VINES, 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CATTAILS, 60, 100);

		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.OAK_TABLE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.BIRCH_TABLE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.SPRUCE_TABLE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.JUNGLE_TABLE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ACACIA_TABLE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.DARK_OAK_TABLE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.MANGROVE_TABLE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CHERRY_TABLE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PALE_OAK_TABLE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.BAMBOO_TABLE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WILLOW_TABLE, 5, 20);

		CompostableRegistry.INSTANCE.add(ModBlocks.WILLOW_LEAVES, 0.30f);
		CompostableRegistry.INSTANCE.add(ModBlocks.WILLOW_VINES, 0.30f);
		CompostableRegistry.INSTANCE.add(ModBlocks.FROGBIT, 0.30f);
		CompostableRegistry.INSTANCE.add(ModBlocks.CATTAILS, 0.65f);
		CompostableRegistry.INSTANCE.add(ModBlocks.MULCH, 0.65f);

		StrippableBlockRegistry.register(ModBlocks.WILLOW_LOG, ModBlocks.STRIPPED_WILLOW_LOG);
		StrippableBlockRegistry.register(ModBlocks.WILLOW_WOOD, ModBlocks.STRIPPED_WILLOW_WOOD);
		StrippableBlockRegistry.register(ModBlocks.NATURAL_WILLOW_WOOD, ModBlocks.STRIPPED_WILLOW_WOOD);

		LOGGER.info("Hello Fabric world!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}

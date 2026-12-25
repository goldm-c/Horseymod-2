package chloe.horseymod.client;

import chloe.horseymod.blocks.ModBlocks;
import chloe.horseymod.client.entities.*;
import chloe.horseymod.entities.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.util.ARGB;

import java.util.List;

public class Horseymod2Client implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		BlockColorRegistry.register(List.of((BlockTintSource) state -> ARGB.opaque(0xA0FF60)), ModBlocks.WILLOW_LEAVES);
		BlockColorRegistry.register(List.of((BlockTintSource) state -> ARGB.opaque(0xA0FF60)), ModBlocks.WILLOW_VINES);

		ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.DUCK, AdultDuckModel::createBodyLayer);
		ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.DUCK_BABY, BabyDuckModel::createBodyLayer);
		ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.WILLOW_BOAT, BoatModel::createBoatModel);
		ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.WILLOW_CHEST_BOAT, BoatModel::createChestBoatModel);

		EntityRenderers.register(ModEntities.DUCK, DuckRenderer::new);
		EntityRenderers.register(ModEntities.WILLOW_BOAT, context -> new BoatRenderer(context, ModModelLayerLocations.WILLOW_BOAT));
		EntityRenderers.register(ModEntities.WILLOW_CHEST_BOAT, context -> new BoatRenderer(context, ModModelLayerLocations.WILLOW_CHEST_BOAT));
	}
}
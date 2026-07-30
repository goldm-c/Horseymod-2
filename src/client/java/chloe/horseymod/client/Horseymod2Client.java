package chloe.horseymod.client;

import chloe.horseymod.blocks.ModBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class Horseymod2Client implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		BlockColorRegistry.register(List.of((BlockTintSource) state -> ARGB.opaque(0xA0FF60)), ModBlocks.WILLOW_LEAVES);
		BlockColorRegistry.register(List.of((BlockTintSource) state -> ARGB.opaque(0xA0FF60)), ModBlocks.WILLOW_VINES);
		
	}
}
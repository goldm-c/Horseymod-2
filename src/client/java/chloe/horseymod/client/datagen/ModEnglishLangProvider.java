package chloe.horseymod.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModEnglishLangProvider extends FabricLanguageProvider {
    public ModEnglishLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        // Specifying en_us is optional, as it's the default language code
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider holderLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("block.horseymod-2.malachite", "Malachite");
        translationBuilder.add("block.horseymod-2.malachite_slab", "Malachite Slab");
        translationBuilder.add("block.horseymod-2.malachite_stairs", "Malachite Stairs");
        translationBuilder.add("block.horseymod-2.malachite_wall", "Malachite Wall");
        translationBuilder.add("block.horseymod-2.polished_malachite", "Polished Malachite");
        translationBuilder.add("block.horseymod-2.polished_malachite_slab", "Polished Malachite Slab");
        translationBuilder.add("block.horseymod-2.polished_malachite_stairs", "Polished Malachite Stairs");
        translationBuilder.add("block.horseymod-2.polished_malachite_wall", "Polished Malachite Wall");
        translationBuilder.add("block.horseymod-2.dripstone_slab", "Dripstone Slab");
        translationBuilder.add("block.horseymod-2.dripstone_stairs", "Dripstone Stairs");
        translationBuilder.add("block.horseymod-2.dripstone_wall", "Dripstone Wall");
        translationBuilder.add("block.horseymod-2.polished_dripstone", "Polished Dripstone");
        translationBuilder.add("block.horseymod-2.polished_dripstone_slab", "Polished Dripstone Slab");
        translationBuilder.add("block.horseymod-2.polished_dripstone_stairs", "Polished Dripstone Stairs");
        translationBuilder.add("block.horseymod-2.polished_dripstone_wall", "Polished Dripstone Wall");
        translationBuilder.add("block.horseymod-2.aged_bricks", "Aged Bricks");
        translationBuilder.add("block.horseymod-2.aged_brick_slab", "Aged Brick Slab");
        translationBuilder.add("block.horseymod-2.aged_brick_stairs", "Aged Brick Stairs");
        translationBuilder.add("block.horseymod-2.aged_brick_wall", "Aged Brick Wall");
        translationBuilder.add("block.horseymod-2.steel_block", "Steel Block");
        translationBuilder.add("block.horseymod-2.rusted_steel", "Rusted Steel");
        translationBuilder.add("block.horseymod-2.steel_slab", "Steel Slab");
        translationBuilder.add("block.horseymod-2.rusted_steel_slab", "Rusted Steel Slab");
        translationBuilder.add("block.horseymod-2.steel_beam", "Steel Beam");
        translationBuilder.add("block.horseymod-2.rusted_steel_beam", "Rusted Steel Beam");
        translationBuilder.add("block.horseymod-2.steel_grate", "Steel Grate");
        translationBuilder.add("block.horseymod-2.rusted_steel_grate", "Rusted Steel Grate");
        translationBuilder.add("block.horseymod-2.steel_grate_slab", "Steel Grate Slab");
        translationBuilder.add("block.horseymod-2.rusted_steel_grate_slab", "Rusted Steel Grate Slab");
        translationBuilder.add("block.horseymod-2.steel_grate_stairs", "Steel Grate Stairs");
        translationBuilder.add("block.horseymod-2.rusted_steel_grate_stairs", "Rusted Steel Grate Stairs");
        translationBuilder.add("block.horseymod-2.mulch", "Mulch");
        translationBuilder.add("block.horseymod-2.big_flower_pot", "Big Flower Pot");
        translationBuilder.add("block.horseymod-2.willow_log", "Willow Log");
        translationBuilder.add("block.horseymod-2.willow_wood", "Willow Wood");
        translationBuilder.add("block.horseymod-2.natural_willow_wood", "Willow Log");
        translationBuilder.add("block.horseymod-2.stripped_willow_log", "Stripped Willow Log");
        translationBuilder.add("block.horseymod-2.stripped_willow_wood", "Stripped Willow Wood");
        translationBuilder.add("block.horseymod-2.willow_planks", "Willow Planks");
        translationBuilder.add("block.horseymod-2.willow_slab", "Willow Slab");
        translationBuilder.add("block.horseymod-2.willow_stairs", "Willow Stairs");
        translationBuilder.add("block.horseymod-2.willow_button", "Willow Button");
        translationBuilder.add("block.horseymod-2.willow_pressure_plate", "Willow Pressure Plate");
        translationBuilder.add("block.horseymod-2.willow_fence", "Willow Fence");
        translationBuilder.add("block.horseymod-2.willow_fence_gate", "Willow Fence Gate");
        translationBuilder.add("block.horseymod-2.willow_door", "Willow Door");
        translationBuilder.add("block.horseymod-2.willow_trapdoor", "Willow Trapdoor");
        translationBuilder.add("block.horseymod-2.willow_shelf", "Willow Shelf");
        translationBuilder.add("block.horseymod-2.willow_leaves", "Willow Leaves");
        translationBuilder.add("block.horseymod-2.willow_vines", "Willow Vines");
        translationBuilder.add("block.horseymod-2.willow_sapling", "Willow Sapling");
        translationBuilder.add("block.horseymod-2.cattails", "Cattails");
        translationBuilder.add("block.horseymod-2.frogbit", "Frogbit");
    }
}

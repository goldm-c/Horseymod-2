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
        translationBuilder.add("block.horseymod-2.malachite_bricks", "Malachite Bricks");
        translationBuilder.add("block.horseymod-2.malachite_brick_slab", "Malachite Brick Slab");
        translationBuilder.add("block.horseymod-2.malachite_brick_stairs", "Malachite Brick Stairs");
        translationBuilder.add("block.horseymod-2.malachite_brick_wall", "Malachite Brick Wall");
        translationBuilder.add("block.horseymod-2.dripstone_slab", "Dripstone Slab");
        translationBuilder.add("block.horseymod-2.dripstone_stairs", "Dripstone Stairs");
        translationBuilder.add("block.horseymod-2.dripstone_wall", "Dripstone Wall");
        translationBuilder.add("block.horseymod-2.polished_dripstone", "Polished Dripstone");
        translationBuilder.add("block.horseymod-2.polished_dripstone_slab", "Polished Dripstone Slab");
        translationBuilder.add("block.horseymod-2.polished_dripstone_stairs", "Polished Dripstone Stairs");
        translationBuilder.add("block.horseymod-2.polished_dripstone_wall", "Polished Dripstone Wall");
        translationBuilder.add("block.horseymod-2.dripstone_bricks", "Dripstone Bricks");
        translationBuilder.add("block.horseymod-2.dripstone_brick_slab", "Dripstone Brick Slab");
        translationBuilder.add("block.horseymod-2.dripstone_brick_stairs", "Dripstone Brick Stairs");
        translationBuilder.add("block.horseymod-2.dripstone_brick_wall", "Dripstone Brick Wall");
        translationBuilder.add("block.horseymod-2.salt_block", "Salt Block");
        translationBuilder.add("block.horseymod-2.salt_slab", "Salt Slab");
        translationBuilder.add("block.horseymod-2.salt_stairs", "Salt Stairs");
        translationBuilder.add("block.horseymod-2.salt_wall", "Salt Wall");
        translationBuilder.add("block.horseymod-2.polished_salt", "Polished Salt");
        translationBuilder.add("block.horseymod-2.polished_salt_slab", "Polished Salt Slab");
        translationBuilder.add("block.horseymod-2.polished_salt_stairs", "Polished Salt Stairs");
        translationBuilder.add("block.horseymod-2.polished_salt_wall", "Polished Salt Wall");
        translationBuilder.add("block.horseymod-2.salt_bricks", "Salt Bricks");
        translationBuilder.add("block.horseymod-2.salt_brick_slab", "Salt Brick Slab");
        translationBuilder.add("block.horseymod-2.salt_brick_stairs", "Salt Brick Stairs");
        translationBuilder.add("block.horseymod-2.salt_brick_wall", "Salt Brick Wall");
        translationBuilder.add("block.horseymod-2.aged_bricks", "Aged Bricks");
        translationBuilder.add("block.horseymod-2.aged_brick_slab", "Aged Brick Slab");
        translationBuilder.add("block.horseymod-2.aged_brick_stairs", "Aged Brick Stairs");
        translationBuilder.add("block.horseymod-2.aged_brick_wall", "Aged Brick Wall");
        translationBuilder.add("block.horseymod-2.steel_block", "Steel Block");
        translationBuilder.add("block.horseymod-2.rusted_steel", "Rusted Steel");
        translationBuilder.add("block.horseymod-2.steel_slab", "Steel Slab");
        translationBuilder.add("block.horseymod-2.rusted_steel_slab", "Rusted Steel Slab");
        translationBuilder.add("block.horseymod-2.steel_stairs", "Steel Stairs");
        translationBuilder.add("block.horseymod-2.rusted_steel_stairs", "Rusted Steel Stairs");
        translationBuilder.add("block.horseymod-2.steel_beam", "Steel Beam");
        translationBuilder.add("block.horseymod-2.rusted_steel_beam", "Rusted Steel Beam");
        translationBuilder.add("block.horseymod-2.steel_grate", "Steel Grate");
        translationBuilder.add("block.horseymod-2.rusted_steel_grate", "Rusted Steel Grate");
        translationBuilder.add("block.horseymod-2.steel_grate_slab", "Steel Grate Slab");
        translationBuilder.add("block.horseymod-2.rusted_steel_grate_slab", "Rusted Steel Grate Slab");
        translationBuilder.add("block.horseymod-2.steel_grate_stairs", "Steel Grate Stairs");
        translationBuilder.add("block.horseymod-2.rusted_steel_grate_stairs", "Rusted Steel Grate Stairs");
        translationBuilder.add("block.horseymod-2.mulch", "Mulch");
        translationBuilder.add("block.horseymod-2.oak_table", "Oak Table");
        translationBuilder.add("block.horseymod-2.birch_table", "Birch Table");
        translationBuilder.add("block.horseymod-2.spruce_table", "Spruce Table");
        translationBuilder.add("block.horseymod-2.jungle_table", "Jungle Table");
        translationBuilder.add("block.horseymod-2.acacia_table", "Acacia Table");
        translationBuilder.add("block.horseymod-2.dark_oak_table", "Dark Oak Table");
        translationBuilder.add("block.horseymod-2.crimson_table", "Crimson Table");
        translationBuilder.add("block.horseymod-2.warped_table", "Warped Table");
        translationBuilder.add("block.horseymod-2.mangrove_table", "Mangrove Table");
        translationBuilder.add("block.horseymod-2.cherry_table", "Cherry Table");
        translationBuilder.add("block.horseymod-2.bamboo_table", "Bamboo Table");
        translationBuilder.add("block.horseymod-2.pale_oak_table", "Pale Oak Table");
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
        translationBuilder.add("block.horseymod-2.willow_table", "Willow Table");
        translationBuilder.add("block.horseymod-2.willow_sign", "Willow Sign");
        translationBuilder.add("block.horseymod-2.willow_wall_sign", "Willow Sign");
        translationBuilder.add("item.horseymod-2.willow_sign", "Willow Sign");
        translationBuilder.add("block.horseymod-2.willow_hanging_sign", "Willow Hanging Sign");
        translationBuilder.add("block.horseymod-2.willow_wall_hanging_sign", "Willow Hanging Sign");
        translationBuilder.add("block.horseymod-2.cattails", "Cattails");
        translationBuilder.add("block.horseymod-2.frogbit", "Frogbit");

        translationBuilder.add("item.horseymod-2.willow_hanging_sign", "Willow Hanging Sign");
        translationBuilder.add("item.horseymod-2.willow_boat", "Willow Boat");
        translationBuilder.add("item.horseymod-2.willow_chest_boat", "Willow Chest Boat");
        translationBuilder.add("item.horseymod-2.salt", "Salt");
        translationBuilder.add("item.horseymod-2.duck_spawn_egg", "Duck Spawn Egg");

        translationBuilder.add("entity.horseymod-2.duck", "Duck");
        translationBuilder.add("entity.horseymod-2.willow_boat", "Willow Boat");
        translationBuilder.add("entity.horseymod-2.willow_chest_boat", "Willow Chest Boat");

        translationBuilder.add("sounds.horseymod-2.duck_ambient", "Duck quacks");
        translationBuilder.add("sounds.horseymod-2.duck_hurt", "Duck hurt");
        translationBuilder.add("sounds.horseymod-2.duck_death", "Duck dies");
    }
}

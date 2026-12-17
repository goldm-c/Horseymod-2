package chloe.horseymod.client.datagen;


import chloe.horseymod.blocks.ModBlocks;
import chloe.horseymod.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootSubProvider {

    public ModLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.MALACHITE);
        add(ModBlocks.MALACHITE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.MALACHITE_STAIRS);
        dropSelf(ModBlocks.MALACHITE_WALL);
        dropSelf(ModBlocks.POLISHED_MALACHITE);
        add(ModBlocks.POLISHED_MALACHITE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.POLISHED_MALACHITE_STAIRS);
        dropSelf(ModBlocks.POLISHED_MALACHITE_WALL);
        dropSelf(ModBlocks.MALACHITE_BRICKS);
        add(ModBlocks.MALACHITE_BRICK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.MALACHITE_BRICK_STAIRS);
        dropSelf(ModBlocks.MALACHITE_BRICK_WALL);
        add(ModBlocks.DRIPSTONE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.DRIPSTONE_STAIRS);
        dropSelf(ModBlocks.DRIPSTONE_WALL);
        dropSelf(ModBlocks.POLISHED_DRIPSTONE);
        add(ModBlocks.POLISHED_DRIPSTONE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.POLISHED_DRIPSTONE_STAIRS);
        dropSelf(ModBlocks.POLISHED_DRIPSTONE_WALL);
        dropSelf(ModBlocks.DRIPSTONE_BRICKS);
        add(ModBlocks.DRIPSTONE_BRICK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.DRIPSTONE_BRICK_STAIRS);
        dropSelf(ModBlocks.DRIPSTONE_BRICK_WALL);

        add(ModBlocks.SALT_BLOCK, LootTable.lootTable().withPool
                (applyExplosionCondition(ModItems.SALT, LootPool.lootPool()
                        .setRolls(new UniformGenerator(new ConstantValue(2), new ConstantValue(4)))
                        .add(LootItem.lootTableItem(ModItems.SALT)))));
        //TODO add Silk Touch

        add(ModBlocks.SALT_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.SALT_STAIRS);
        dropSelf(ModBlocks.SALT_WALL);
        dropSelf(ModBlocks.POLISHED_SALT);
        add(ModBlocks.POLISHED_SALT_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.POLISHED_SALT_STAIRS);
        dropSelf(ModBlocks.POLISHED_SALT_WALL);
        dropSelf(ModBlocks.SALT_BRICKS);
        add(ModBlocks.SALT_BRICK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.SALT_BRICK_STAIRS);
        dropSelf(ModBlocks.SALT_BRICK_WALL);
        add(ModBlocks.AGED_BRICK_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.AGED_BRICK_STAIRS);
        dropSelf(ModBlocks.AGED_BRICK_WALL);
        dropSelf(ModBlocks.STEEL_BLOCK);
        dropSelf(ModBlocks.STEEL_STAIRS);
        add(ModBlocks.STEEL_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.STEEL_BEAM);
        dropSelf(ModBlocks.STEEL_GRATE);
        add(ModBlocks.STEEL_GRATE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.STEEL_GRATE_STAIRS);
        dropSelf(ModBlocks.RUSTED_STEEL);
        dropSelf(ModBlocks.RUSTED_STEEL_STAIRS);
        add(ModBlocks.RUSTED_STEEL_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.RUSTED_STEEL_BEAM);
        dropSelf(ModBlocks.RUSTED_STEEL_GRATE);
        add(ModBlocks.RUSTED_STEEL_GRATE_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.RUSTED_STEEL_GRATE_STAIRS);
        dropSelf(ModBlocks.MULCH);
        dropSelf(ModBlocks.WILLOW_LOG);
        dropSelf(ModBlocks.WILLOW_WOOD);
        dropOther(ModBlocks.NATURAL_WILLOW_WOOD, ModBlocks.WILLOW_LOG);
        dropSelf(ModBlocks.STRIPPED_WILLOW_LOG);
        dropSelf(ModBlocks.STRIPPED_WILLOW_WOOD);
        dropSelf(ModBlocks.WILLOW_PLANKS);
        dropSelf(ModBlocks.WILLOW_STAIRS);
        add(ModBlocks.WILLOW_SLAB, this::createSlabItemTable);
        dropSelf(ModBlocks.WILLOW_BUTTON);
        dropSelf(ModBlocks.WILLOW_PRESSURE_PLATE);
        dropSelf(ModBlocks.WILLOW_FENCE);
        dropSelf(ModBlocks.WILLOW_FENCE_GATE);
        dropSelf(ModBlocks.WILLOW_SAPLING);
        createPotFlowerItemTable(ModBlocks.WILLOW_SAPLING);
        createLeavesDrops(ModBlocks.WILLOW_LEAVES, ModBlocks.WILLOW_SAPLING, 0.05f);
        createLeavesDrops(ModBlocks.WILLOW_VINES, ModBlocks.WILLOW_SAPLING, 0.05f);
        createDoorTable(ModBlocks.WILLOW_DOOR);
        dropSelf(ModBlocks.WILLOW_TRAPDOOR);
        createShearsOnlyDrop(ModBlocks.FROGBIT);
        dropSelf(ModBlocks.OAK_TABLE);
        dropSelf(ModBlocks.BIRCH_TABLE);
        dropSelf(ModBlocks.SPRUCE_TABLE);
        dropSelf(ModBlocks.JUNGLE_TABLE);
        dropSelf(ModBlocks.ACACIA_TABLE);
        dropSelf(ModBlocks.DARK_OAK_TABLE);
        dropSelf(ModBlocks.CRIMSON_TABLE);
        dropSelf(ModBlocks.WARPED_TABLE);
        dropSelf(ModBlocks.MANGROVE_TABLE);
        dropSelf(ModBlocks.CHERRY_TABLE);
        dropSelf(ModBlocks.BAMBOO_TABLE);
        dropSelf(ModBlocks.PALE_OAK_TABLE);
        dropSelf(ModBlocks.WILLOW_TABLE);
        dropOther(ModBlocks.WILLOW_SIGN, ModItems.WILLOW_SIGN);
        dropOther(ModBlocks.WILLOW_WALL_SIGN, ModItems.WILLOW_SIGN);
        dropOther(ModBlocks.WILLOW_HANGING_SIGN, ModItems.WILLOW_HANGING_SIGN);
        dropOther(ModBlocks.WILLOW_WALL_HANGING_SIGN, ModItems.WILLOW_HANGING_SIGN);
    }
}

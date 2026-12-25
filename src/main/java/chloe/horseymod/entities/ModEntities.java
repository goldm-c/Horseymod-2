package chloe.horseymod.entities;

import chloe.horseymod.Horseymod2;
import chloe.horseymod.items.ModItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> DUCK_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "duck"));

    public static final ResourceKey<EntityType<?>> WILLOW_BOAT_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "willow_boat"));
    public static final ResourceKey<EntityType<?>> WILLOW_CHEST_BOAT_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "willow_chest_boat"));

    public static final EntityType<DuckEntity> DUCK = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "duck"),
            EntityType.Builder.of(DuckEntity::new, MobCategory.CREATURE).sized(0.5f, 0.4f).build(DUCK_KEY));

    public static final EntityType<Boat> WILLOW_BOAT = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "willow_boat"),
            EntityType.Builder.<Boat>of((entityType, level) -> new Boat(entityType, level, () -> ModItems.WILLOW_BOAT),
                            MobCategory.MISC).sized(1.375f, 0.5625f)
                    .clientTrackingRange(10).build(WILLOW_BOAT_KEY));
    public static final EntityType<ChestBoat> WILLOW_CHEST_BOAT = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "willow_chest_boat"),
            EntityType.Builder.<ChestBoat>of((entityType, level) -> new ChestBoat(entityType, level, () -> ModItems.WILLOW_CHEST_BOAT),
                            MobCategory.MISC).sized(1.375f, 0.5625f)
                    .clientTrackingRange(10).build(WILLOW_CHEST_BOAT_KEY));

    public static void registerModEntities() {
        Horseymod2.LOGGER.info("Registering Mod Entities for " + Horseymod2.MOD_ID);
    }
}

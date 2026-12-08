package chloe.horseymod.world;

import chloe.horseymod.Horseymod2;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.MiscOverworldFeatures;
import net.minecraft.data.worldgen.placement.OrePlacements;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.material.Fluids;

import java.util.List;

import static net.minecraft.data.worldgen.placement.OrePlacements.commonOrePlacement;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> DISK_SALT = registerKey("disk_salt");
    public static final ResourceKey<PlacedFeature> DISK_SALT_DESERT = registerKey("disk_salt_desert");
    public static final ResourceKey<PlacedFeature> ORE_SALT = registerKey("ore_salt");
    public static final ResourceKey<PlacedFeature> ORE_SALT_MOUNTAIN = registerKey("ore_salt_mountain");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        Holder<ConfiguredFeature<?, ?>> diskSalt = configuredFeatures.getOrThrow(ModConfiguredFeatures.DISK_SALT);
        Holder<ConfiguredFeature<?, ?>> oreSalt = configuredFeatures.getOrThrow(ModConfiguredFeatures.ORE_SALT);
        Holder<ConfiguredFeature<?, ?>> oreSaltMountain = configuredFeatures.getOrThrow(ModConfiguredFeatures.ORE_SALT_MOUNTAIN);

        PlacementUtils.register(
                context,
                DISK_SALT,
                diskSalt,
                InSquarePlacement.spread(),
                RarityFilter.onAverageOnceEvery(5),
                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                BlockPredicateFilter.forPredicate(BlockPredicate.matchesFluids(Fluids.WATER)),
                BiomeFilter.biome()
        );

        PlacementUtils.register(
                context,
                DISK_SALT_DESERT,
                diskSalt,
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP_TOP_SOLID,
                BlockPredicateFilter.forPredicate(BlockPredicate.matchesFluids(Fluids.WATER)),
                BiomeFilter.biome()
        );
        PlacementUtils.register(
                context, ORE_SALT, oreSalt, commonOrePlacement(5, HeightRangePlacement.uniform(VerticalAnchor.absolute(30), VerticalAnchor.absolute(100)))
        );
        PlacementUtils.register(
                context, ORE_SALT_MOUNTAIN, oreSaltMountain, commonOrePlacement(7, HeightRangePlacement.uniform(VerticalAnchor.absolute(80), VerticalAnchor.absolute(160)))
        );
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, name));
    }

    public static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers)
    {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}

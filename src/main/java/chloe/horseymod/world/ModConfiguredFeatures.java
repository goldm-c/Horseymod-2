package chloe.horseymod.world;

import chloe.horseymod.Horseymod2;
import chloe.horseymod.blocks.ModBlockTags;
import chloe.horseymod.blocks.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.configurations.DiskConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.CherryTrunkPlacer;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;
import java.util.Optional;

public class ModConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILLOW_TREE = keyOfFeature("willow");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DISK_SALT = keyOfFeature("disk_salt");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_SALT = keyOfFeature("ore_salt");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_SALT_MOUNTAIN = keyOfFeature("ore_salt_mountain");

    private static ResourceKey<ConfiguredFeature<?, ?>> keyOfFeature(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context)
    {
        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        /*
        register(context, WILLOW_TREE, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(ModBlocks.WILLOW_LOG),
                new CherryTrunkPlacer(5, 1, 2, new UniformInt(1, 3), new UniformInt(2, 5), new UniformInt(-4,4), new UniformInt(-4,4)),
                BlockStateProvider.simple(ModBlocks.WILLOW_LEAVES),
                new BlobFoliagePlacer(new ConstantInt(4), new ConstantInt(1), 2),
                Optional.empty(),
                new TwoLayersFeatureSize(1, 0, 2),
                BlockStateProvider.simple(Blocks.DIRT)
        ).build());*/
        register(context, DISK_SALT, Feature.DISK, new DiskConfiguration(BlockStateProvider.simple(ModBlocks.SALT_BLOCK),
                BlockPredicate.matchesTag(ModBlockTags.SALT_REPLACEABLE), new UniformInt(2, 4), 2));
        register(context, ORE_SALT, Feature.ORE, new OreConfiguration(stoneReplaceables, ModBlocks.SALT_BLOCK.defaultBlockState(), 18));
        register(context, ORE_SALT_MOUNTAIN, Feature.ORE, new OreConfiguration(stoneReplaceables, ModBlocks.SALT_BLOCK.defaultBlockState(), 22));
    }
}

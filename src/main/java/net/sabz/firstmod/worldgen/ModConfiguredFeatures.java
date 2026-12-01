package net.sabz.firstmod.worldgen;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GeodeBlockSettings;
import net.minecraft.world.level.levelgen.GeodeCrackSettings;
import net.minecraft.world.level.levelgen.GeodeLayerSettings;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.GeodeConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.sabz.firstmod.FirstMod;
import net.sabz.firstmod.block.ModBlocks;

import java.util.List;

public class ModConfiguredFeatures {

    // MALACHITE
    public static final ResourceKey<ConfiguredFeature<?, ?>> MALACHITE_GEODE_KEY = registerKey("malachite_geode");

    // CITRINE
    public static final ResourceKey<ConfiguredFeature<?, ?>> CITRINE_GEODE_KEY = registerKey("citrine_geode");

    // CELESTITE
    public static final ResourceKey<ConfiguredFeature<?, ?>> CELESTITE_GEODE_KEY = registerKey("celestite_geode");

    // CARNELIAN
    public static final ResourceKey<ConfiguredFeature<?, ?>> CARNELIAN_GEODE_KEY = registerKey("carnelian_geode");

    // RHOCROS
    public static final ResourceKey<ConfiguredFeature<?, ?>> RHOCROS_GEODE_KEY = registerKey("rhocros_geode");

    // RHODONITE
    public static final ResourceKey<ConfiguredFeature<?, ?>> RHODONITE_GEODE_KEY = registerKey("rhodonite_geode");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        //MALACHITE
        registerGeode(context, MALACHITE_GEODE_KEY,
                ModBlocks.MALACHITE_BLOCK, ModBlocks.BUDDING_MALACHITE,
                ModBlocks.SMALL_MALACHITE_BUD, ModBlocks.MEDIUM_MALACHITE_BUD,
                ModBlocks.LARGE_MALACHITE_BUD, ModBlocks.MALACHITE_CLUSTER,
                Blocks.CALCITE, Blocks.SMOOTH_BASALT);

        //CITRINE
        registerGeode(context, CITRINE_GEODE_KEY,
                ModBlocks.CITRINE_BLOCK, ModBlocks.BUDDING_CITRINE,
                ModBlocks.SMALL_CITRINE_BUD, ModBlocks.MEDIUM_CITRINE_BUD,
                ModBlocks.LARGE_CITRINE_BUD, ModBlocks.CITRINE_CLUSTER,
                Blocks.CALCITE, Blocks.SMOOTH_BASALT);

        //CELESTITE
        registerGeode(context, CELESTITE_GEODE_KEY,
                ModBlocks.CELESTITE_BLOCK, ModBlocks.BUDDING_CELESTITE,
                ModBlocks.SMALL_CELESTITE_BUD, ModBlocks.MEDIUM_CELESTITE_BUD,
                ModBlocks.LARGE_CELESTITE_BUD, ModBlocks.CELESTITE_CLUSTER,
                Blocks.CALCITE, Blocks.SMOOTH_BASALT);

        //CARNELIAN
        registerGeode(context, CARNELIAN_GEODE_KEY,
                ModBlocks.CARNELIAN_BLOCK, ModBlocks.BUDDING_CARNELIAN,
                ModBlocks.SMALL_CARNELIAN_BUD, ModBlocks.MEDIUM_CARNELIAN_BUD,
                ModBlocks.LARGE_CARNELIAN_BUD, ModBlocks.CARNELIAN_CLUSTER,
                Blocks.CALCITE, Blocks.SMOOTH_BASALT);

        //RHOCROS
        registerGeode(context, RHOCROS_GEODE_KEY,
                ModBlocks.RHOCROS_BLOCK, ModBlocks.BUDDING_RHOCROS,
                ModBlocks.SMALL_RHOCROS_BUD, ModBlocks.MEDIUM_RHOCROS_BUD,
                ModBlocks.LARGE_RHOCROS_BUD, ModBlocks.RHOCROS_CLUSTER,
                Blocks.CALCITE, Blocks.SMOOTH_BASALT);

        //RHODONITE
        registerGeode(context, RHODONITE_GEODE_KEY,
                ModBlocks.RHODONITE_BLOCK, ModBlocks.BUDDING_RHODONITE,
                ModBlocks.SMALL_RHODONITE_BUD, ModBlocks.MEDIUM_RHODONITE_BUD,
                ModBlocks.LARGE_RHODONITE_BUD, ModBlocks.RHODONITE_CLUSTER,
                Blocks.CALCITE, Blocks.SMOOTH_BASALT);
    }

    private static void registerGeode(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                      ResourceKey<ConfiguredFeature<?, ?>> key,
                                      Block inner, Block budding,
                                      Block small, Block medium, Block large, Block cluster,
                                      Block middle, Block outer) {
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
        register(context, key, Feature.GEODE, new GeodeConfiguration(
                new GeodeBlockSettings(
                        BlockStateProvider.simple(Blocks.AIR),
                        BlockStateProvider.simple(inner),
                        BlockStateProvider.simple(budding),
                        BlockStateProvider.simple(middle),
                        BlockStateProvider.simple(outer),
                        List.of(small.defaultBlockState(), medium.defaultBlockState(),
                                large.defaultBlockState(), cluster.defaultBlockState()),
                        blocks.getOrThrow(BlockTags.FEATURES_CANNOT_REPLACE),
                        blocks.getOrThrow(BlockTags.GEODE_INVALID_BLOCKS)),
                new GeodeLayerSettings(1.7, 2.2, 3.2, 4.2),
                new GeodeCrackSettings(0.95, 2.0, 2),
                0.35, 0.083, true,
                UniformInt.of(4, 6), UniformInt.of(3, 4), UniformInt.of(1, 2),
                -16, 16, 0.05, 1));
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(FirstMod.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                              ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}

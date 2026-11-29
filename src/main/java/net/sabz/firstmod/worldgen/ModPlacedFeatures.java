package net.sabz.firstmod.worldgen;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;
import net.sabz.firstmod.FirstMod;

import java.util.List;

public class ModPlacedFeatures {

    public static final ResourceKey<PlacedFeature> MALACHITE_GEODE_PLACED_KEY = registerKey("malachite_geode_placed");
    public static final ResourceKey<PlacedFeature> CITRINE_GEODE_PLACED_KEY = registerKey("citrine_geode_placed");
    public static final ResourceKey<PlacedFeature> CELESTITE_GEODE_PLACED_KEY = registerKey("celestite_geode_placed");
    public static final ResourceKey<PlacedFeature> CARNELIAN_GEODE_PLACED_KEY = registerKey("carnelian_geode_placed");
    public static final ResourceKey<PlacedFeature> RHOCROS_GEODE_PLACED_KEY = registerKey("rhocros_geode_placed");
    public static final ResourceKey<PlacedFeature> RHODONITE_GEODE_PLACED_KEY = registerKey("rhodonite_geode_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        //note to me - the rarity is like for the concurrent chunks it spawns in
        registerGeode(context, MALACHITE_GEODE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.MALACHITE_GEODE_KEY), 32);

        registerGeode(context, CITRINE_GEODE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.CITRINE_GEODE_KEY), 28);

        registerGeode(context, CELESTITE_GEODE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.CELESTITE_GEODE_KEY), 36);

        registerGeode(context, CARNELIAN_GEODE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.CARNELIAN_GEODE_KEY), 30);

        registerGeode(context, RHOCROS_GEODE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.RHOCROS_GEODE_KEY), 34);

        registerGeode(context, RHODONITE_GEODE_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.RHODONITE_GEODE_KEY), 34);
    }

    private static void registerGeode(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                      Holder<ConfiguredFeature<?, ?>> configuration, int rarity) {
        register(context, key, configuration, List.of(
                RarityFilter.onAverageOnceEvery(rarity),
                InSquarePlacement.spread(),
                HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(6), VerticalAnchor.absolute(30)),
                BiomeFilter.biome()));
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, Identifier.fromNamespaceAndPath(FirstMod.MOD_ID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                 Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}


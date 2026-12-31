package net.sabz.firstmod.worldgen.gen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.sabz.firstmod.worldgen.ModPlacedFeatures;

public class ModWorldGeneration {
    public static void generateModWorldGen() {
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.MANGROVE_SWAMP, Biomes.JUNGLE),
                GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.MALACHITE_GEODE_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.PALE_GARDEN, Biomes.LUKEWARM_OCEAN),
                GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.CITRINE_GEODE_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.SNOWY_PLAINS, Biomes.ICE_SPIKES,Biomes.FROZEN_OCEAN, Biomes.FROZEN_PEAKS, Biomes.DEEP_FROZEN_OCEAN, Biomes.SNOWY_SLOPES, Biomes.ICE_CAVES),
                GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.CELESTITE_GEODE_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.BADLANDS, Biomes.ERODED_BADLANDS, Biomes.WOODED_BADLANDS, Biomes.DAPPLED_FOREST),
                GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.CARNELIAN_GEODE_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.CHERRY_GROVE, Biomes.DEEP_COLD_OCEAN, Biomes.TAIGA, Biomes.WARM_OCEAN),
                GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.RHOCROS_GEODE_PLACED_KEY);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.MUSHROOM_FIELDS, Biomes.WINDSWEPT_GRAVELLY_HILLS, Biomes.DARK_FOREST),
                GenerationStep.Decoration.UNDERGROUND_STRUCTURES, ModPlacedFeatures.RHODONITE_GEODE_PLACED_KEY);
    }
}

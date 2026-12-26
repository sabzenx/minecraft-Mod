package net.sabz.firstmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.sabz.firstmod.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                // MALACHITE
                .add(ModBlocks.MALACHITE_BLOCK)
                .add(ModBlocks.MALACHITE_CLUSTER)
                .add(ModBlocks.BUDDING_MALACHITE)
                .add(ModBlocks.LARGE_MALACHITE_BUD)
                .add(ModBlocks.MEDIUM_MALACHITE_BUD)
                .add(ModBlocks.SMALL_MALACHITE_BUD)

                // CITRINE
                .add(ModBlocks.CITRINE_BLOCK)
                .add(ModBlocks.CITRINE_CLUSTER)
                .add(ModBlocks.BUDDING_CITRINE)
                .add(ModBlocks.LARGE_CITRINE_BUD)
                .add(ModBlocks.MEDIUM_CITRINE_BUD)
                .add(ModBlocks.SMALL_CITRINE_BUD)

                // CELESTITE
                .add(ModBlocks.CELESTITE_BLOCK)
                .add(ModBlocks.BUDDING_CELESTITE)
                .add(ModBlocks.CELESTITE_CLUSTER)
                .add(ModBlocks.LARGE_CELESTITE_BUD)
                .add(ModBlocks.MEDIUM_CELESTITE_BUD)
                .add(ModBlocks.SMALL_CELESTITE_BUD)

                // CARNELIAN
                .add(ModBlocks.CARNELIAN_BLOCK)
                .add(ModBlocks.BUDDING_CARNELIAN)
                .add(ModBlocks.CARNELIAN_CLUSTER)
                .add(ModBlocks.LARGE_CARNELIAN_BUD)
                .add(ModBlocks.MEDIUM_CARNELIAN_BUD)
                .add(ModBlocks.SMALL_CARNELIAN_BUD)

                // RHOCROS
                .add(ModBlocks.RHOCROS_BLOCK)
                .add(ModBlocks.BUDDING_RHOCROS)
                .add(ModBlocks.RHOCROS_CLUSTER)
                .add(ModBlocks.LARGE_RHOCROS_BUD)
                .add(ModBlocks.MEDIUM_RHOCROS_BUD)
                .add(ModBlocks.SMALL_RHOCROS_BUD)

                // RHODONITE
                .add(ModBlocks.RHODONITE_BLOCK)
                .add(ModBlocks.BUDDING_RHODONITE)
                .add(ModBlocks.RHODONITE_CLUSTER)
                .add(ModBlocks.LARGE_RHODONITE_BUD)
                .add(ModBlocks.MEDIUM_RHODONITE_BUD)
                .add(ModBlocks.SMALL_RHODONITE_BUD);
    }
}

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
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                // MALACHITE
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.MALACHITE_CLUSTER))
                .add(ModBlocks.getRK(ModBlocks.BUDDING_MALACHITE))
                .add(ModBlocks.getRK(ModBlocks.LARGE_MALACHITE_BUD))
                .add(ModBlocks.getRK(ModBlocks.MEDIUM_MALACHITE_BUD))
                .add(ModBlocks.getRK(ModBlocks.SMALL_MALACHITE_BUD))

                // CITRINE
                .add(ModBlocks.getRK(ModBlocks.CITRINE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.CITRINE_CLUSTER))
                .add(ModBlocks.getRK(ModBlocks.BUDDING_CITRINE))
                .add(ModBlocks.getRK(ModBlocks.LARGE_CITRINE_BUD))
                .add(ModBlocks.getRK(ModBlocks.MEDIUM_CITRINE_BUD))
                .add(ModBlocks.getRK(ModBlocks.SMALL_CITRINE_BUD))

                // CELESTITE
                .add(ModBlocks.getRK(ModBlocks.CELESTITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.BUDDING_CELESTITE))
                .add(ModBlocks.getRK(ModBlocks.CELESTITE_CLUSTER))
                .add(ModBlocks.getRK(ModBlocks.LARGE_CELESTITE_BUD))
                .add(ModBlocks.getRK(ModBlocks.MEDIUM_CELESTITE_BUD))
                .add(ModBlocks.getRK(ModBlocks.SMALL_CELESTITE_BUD))

                // CARNELIAN
                .add(ModBlocks.getRK(ModBlocks.CARNELIAN_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.BUDDING_CARNELIAN))
                .add(ModBlocks.getRK(ModBlocks.CARNELIAN_CLUSTER))
                .add(ModBlocks.getRK(ModBlocks.LARGE_CARNELIAN_BUD))
                .add(ModBlocks.getRK(ModBlocks.MEDIUM_CARNELIAN_BUD))
                .add(ModBlocks.getRK(ModBlocks.SMALL_CARNELIAN_BUD))

                // RHOCROS
                .add(ModBlocks.getRK(ModBlocks.RHOCROS_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.BUDDING_RHOCROS))
                .add(ModBlocks.getRK(ModBlocks.RHOCROS_CLUSTER))
                .add(ModBlocks.getRK(ModBlocks.LARGE_RHOCROS_BUD))
                .add(ModBlocks.getRK(ModBlocks.MEDIUM_RHOCROS_BUD))
                .add(ModBlocks.getRK(ModBlocks.SMALL_RHOCROS_BUD))

                // RHODONITE
                .add(ModBlocks.getRK(ModBlocks.RHODONITE_BLOCK))
                .add(ModBlocks.getRK(ModBlocks.BUDDING_RHODONITE))
                .add(ModBlocks.getRK(ModBlocks.RHODONITE_CLUSTER))
                .add(ModBlocks.getRK(ModBlocks.LARGE_RHODONITE_BUD))
                .add(ModBlocks.getRK(ModBlocks.MEDIUM_RHODONITE_BUD))
                .add(ModBlocks.getRK(ModBlocks.SMALL_RHODONITE_BUD));
    }
}

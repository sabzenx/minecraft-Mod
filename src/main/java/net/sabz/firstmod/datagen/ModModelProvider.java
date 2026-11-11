package net.sabz.firstmod.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.sabz.firstmod.block.ModBlocks;
import net.sabz.firstmod.item.ModItems;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        // MALACHITE
        blockModelGenerators.createTrivialCube(ModBlocks.MALACHITE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_MALACHITE);
        blockModelGenerators.createAmethystCluster(ModBlocks.MALACHITE_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_MALACHITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_MALACHITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_MALACHITE_BUD);

        // CITRINE
        blockModelGenerators.createTrivialCube(ModBlocks.CITRINE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_CITRINE);
        blockModelGenerators.createAmethystCluster(ModBlocks.CITRINE_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_CITRINE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_CITRINE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_CITRINE_BUD);

        // CELESTITE
        blockModelGenerators.createTrivialCube(ModBlocks.CELESTITE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_CELESTITE);
        blockModelGenerators.createAmethystCluster(ModBlocks.CELESTITE_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_CELESTITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_CELESTITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_CELESTITE_BUD);


        // CARNELIAN
        blockModelGenerators.createTrivialCube(ModBlocks.CARNELIAN_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_CARNELIAN);
        blockModelGenerators.createAmethystCluster(ModBlocks.CARNELIAN_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_CARNELIAN_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_CARNELIAN_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_CARNELIAN_BUD);

        // RHOCROS
        blockModelGenerators.createTrivialCube(ModBlocks.RHOCROS_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_RHOCROS);
        blockModelGenerators.createAmethystCluster(ModBlocks.RHOCROS_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_RHOCROS_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_RHOCROS_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_RHOCROS_BUD);

        // RHODONITE
        blockModelGenerators.createTrivialCube(ModBlocks.RHODONITE_BLOCK);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_RHODONITE);
        blockModelGenerators.createAmethystCluster(ModBlocks.RHODONITE_CLUSTER);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_RHODONITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_RHODONITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_RHODONITE_BUD);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.MALACHITE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CITRINE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CELESTITE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CARNELIAN_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RHOCROS_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RHODONITE_SHARD, ModelTemplates.FLAT_ITEM);

    }
}

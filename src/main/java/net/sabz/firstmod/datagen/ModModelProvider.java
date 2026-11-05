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
        blockModelGenerators.createAmethystCluster(ModBlocks.MALACHITE_CLUSTER);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_MALACHITE);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_MALACHITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_MALACHITE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_MALACHITE_BUD);

        // CITRINE
        blockModelGenerators.createTrivialCube(ModBlocks.CITRINE_BLOCK);
        blockModelGenerators.createAmethystCluster(ModBlocks.CITRINE_CLUSTER);
        blockModelGenerators.createTrivialCube(ModBlocks.BUDDING_CITRINE);
        blockModelGenerators.createAmethystCluster(ModBlocks.LARGE_CITRINE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.MEDIUM_CITRINE_BUD);
        blockModelGenerators.createAmethystCluster(ModBlocks.SMALL_CITRINE_BUD);

        // CELESTITE
        blockModelGenerators.createTrivialCube(ModBlocks.CELESTITE_BLOCK);

        // CARNELIAN
        blockModelGenerators.createTrivialCube(ModBlocks.CARNELIAN_BLOCK);

        // RHOCROS
        blockModelGenerators.createTrivialCube(ModBlocks.RHOCROS_BLOCK);

        // RHODONITE
        blockModelGenerators.createTrivialCube(ModBlocks.RHODONITE_BLOCK);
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

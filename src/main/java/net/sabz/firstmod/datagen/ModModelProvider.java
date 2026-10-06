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
        blockModelGenerators.createTrivialCube(ModBlocks.MALACHITE_BLOCK);
        blockModelGenerators.createAmethystCluster(ModBlocks.MALACHITE_CLUSTER);

        blockModelGenerators.createTrivialCube(ModBlocks.CITRINE_BLOCK);
        blockModelGenerators.createAmethystCluster(ModBlocks.CITRINE_CLUSTER);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.MALACHITE_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CITRINE_SHARD, ModelTemplates.FLAT_ITEM);

    }
}

package net.sabz.firstmod.datagen;


import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.sabz.firstmod.block.ModBlocks;
import net.sabz.firstmod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.CITRINE_BLOCK);
        dropSelf(ModBlocks.MALACHITE_BLOCK);
        dropOther(ModBlocks.MALACHITE_CLUSTER, ModItems.MALACHITE_SHARD);
        dropWhenSilkTouch(ModBlocks.MALACHITE_CLUSTER);
        createOreDrop(ModBlocks.CITRINE_CLUSTER,ModItems.CITRINE_SHARD);
    }
}

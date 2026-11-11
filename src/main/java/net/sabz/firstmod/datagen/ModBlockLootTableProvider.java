package net.sabz.firstmod.datagen;


import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.sabz.firstmod.block.ModBlocks;
import net.sabz.firstmod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }


    @Override
    public void generate() {
        // MALACHITE
        dropSelf(ModBlocks.MALACHITE_BLOCK);
        addCluster(ModBlocks.MALACHITE_CLUSTER, ModItems.MALACHITE_SHARD);
        dropSelf(ModBlocks.BUDDING_MALACHITE);

        // CITRINE
        dropSelf(ModBlocks.CITRINE_BLOCK);
        addCluster(ModBlocks.CITRINE_CLUSTER, ModItems.CITRINE_SHARD);
        dropSelf(ModBlocks.BUDDING_CITRINE);

        // CELESTITE
        dropSelf(ModBlocks.CELESTITE_BLOCK);
        dropSelf(ModBlocks.BUDDING_CELESTITE);
        addCluster(ModBlocks.CELESTITE_CLUSTER, ModItems.CELESTITE_SHARD);

        // CARNELIAN
        dropSelf(ModBlocks.CARNELIAN_BLOCK);
        dropSelf(ModBlocks.BUDDING_CARNELIAN);
        addCluster(ModBlocks.CARNELIAN_CLUSTER, ModItems.CARNELIAN_SHARD);

        // RHOCROS
        dropSelf(ModBlocks.RHOCROS_BLOCK);
        dropSelf(ModBlocks.BUDDING_RHOCROS);
        addCluster(ModBlocks.RHOCROS_CLUSTER, ModItems.RHOCROS_SHARD);

        // RHODONITE
        dropSelf(ModBlocks.RHODONITE_BLOCK);
        dropSelf(ModBlocks.BUDDING_RHODONITE);
        addCluster(ModBlocks.RHODONITE_CLUSTER, ModItems.RHODONITE_SHARD);

    }

    // custom helper meth which drops 2 shards when mined n 4 w pickaxe
    private void addCluster(Block cluster, ItemLike shard) { // ItemLike basically takes both item/block
        HolderLookup.RegistryLookup<Enchantment> enchants =
                this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        HolderLookup.RegistryLookup<Item> items =
                this.registries.lookupOrThrow(Registries.ITEM);

        this.add(cluster, block ->
                createSilkTouchDispatchTable(block,
                        LootItem.lootTableItem(shard).apply(SetItemCountFunction.setCount(ConstantValue.exactly(4.0F))) // UniformGenerator.between(2, 4) for a random range instead.
                                .apply(ApplyBonusCount.addOreBonusCount(enchants.getOrThrow(Enchantments.FORTUNE)))
                                .when(MatchTool.toolMatches(
                                        ItemPredicate.Builder.item().of(items, ItemTags.CLUSTER_MAX_HARVESTABLES)))
                                .otherwise(applyExplosionDecay(block, LootItem.lootTableItem(shard)
                                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(2.0F)))
                                ))
                ));
    }

}

package net.sabz.firstmod.datagen;


import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.advancements.predicates.ItemPredicate;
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
        addGeode(ModBlocks.MALACHITE_BLOCK , ModBlocks.BUDDING_MALACHITE , ModBlocks.MALACHITE_CLUSTER,
                ModItems.MALACHITE_SHARD, ModBlocks.SMALL_MALACHITE_BUD, ModBlocks.MEDIUM_MALACHITE_BUD, ModBlocks.LARGE_MALACHITE_BUD);

        // CITRINE
        addGeode(ModBlocks.CITRINE_BLOCK , ModBlocks.BUDDING_CITRINE , ModBlocks.CITRINE_CLUSTER,
                ModItems.CITRINE_SHARD, ModBlocks.SMALL_CITRINE_BUD, ModBlocks.MEDIUM_CITRINE_BUD, ModBlocks.LARGE_CITRINE_BUD);

        // CELESTITE
        addGeode(ModBlocks.CELESTITE_BLOCK , ModBlocks.BUDDING_CELESTITE , ModBlocks.CELESTITE_CLUSTER,
                ModItems.CELESTITE_SHARD, ModBlocks.SMALL_CELESTITE_BUD, ModBlocks.MEDIUM_CELESTITE_BUD, ModBlocks.LARGE_CELESTITE_BUD);

        // CARNELIAN
        addGeode(ModBlocks.CARNELIAN_BLOCK , ModBlocks.BUDDING_CARNELIAN , ModBlocks.CARNELIAN_CLUSTER,
                ModItems.CARNELIAN_SHARD, ModBlocks.SMALL_CARNELIAN_BUD, ModBlocks.MEDIUM_CARNELIAN_BUD, ModBlocks.LARGE_CARNELIAN_BUD);

        // RHOCROS
        addGeode(ModBlocks.RHOCROS_BLOCK , ModBlocks.BUDDING_RHOCROS , ModBlocks.RHOCROS_CLUSTER,
                ModItems.RHOCROS_SHARD, ModBlocks.SMALL_RHOCROS_BUD, ModBlocks.MEDIUM_RHOCROS_BUD, ModBlocks.LARGE_RHOCROS_BUD);

        // RHODONITE
        addGeode(ModBlocks.RHODONITE_BLOCK , ModBlocks.BUDDING_RHODONITE , ModBlocks.RHODONITE_CLUSTER,
                ModItems.RHODONITE_SHARD, ModBlocks.SMALL_RHODONITE_BUD, ModBlocks.MEDIUM_RHODONITE_BUD, ModBlocks.LARGE_RHODONITE_BUD);

    }

    private void addGeode(Block block, Block budding, Block cluster, ItemLike shard,
                          Block small, Block medium, Block large) {
        dropSelf(block);
        dropSelf(budding);
        addCluster(cluster, shard);
        addBuds(small, medium, large);
    }

    // custom helper meth that makes the buds drop w silk touch
    private void addBuds(Block small, Block medium, Block large) {
        dropWhenSilkTouch(small);
        dropWhenSilkTouch(medium);
        dropWhenSilkTouch(large);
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

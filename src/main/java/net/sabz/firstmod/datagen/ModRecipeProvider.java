package net.sabz.firstmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.sabz.firstmod.block.ModBlocks;
import net.sabz.firstmod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {

                shaped(RecipeCategory.MISC, ModBlocks.MALACHITE_BLOCK)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R',ModItems.MALACHITE_SHARD)
                        .unlockedBy(getHasName(ModItems.MALACHITE_SHARD), has(ModItems.MALACHITE_SHARD))
                        .group("malachite")
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.MALACHITE_SHARD, 4)
                        .requires(ModBlocks.MALACHITE_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.MALACHITE_BLOCK), has(ModBlocks.MALACHITE_BLOCK))
                        .group("malachite")
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.CITRINE_BLOCK)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R',ModItems.CITRINE_SHARD)
                        .unlockedBy(getHasName(ModItems.CITRINE_SHARD), has(ModItems.CITRINE_SHARD))
                        .group("citrine")
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.CITRINE_SHARD, 4)
                        .requires(ModBlocks.CITRINE_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.CITRINE_BLOCK), has(ModBlocks.CITRINE_BLOCK))
                        .group("citrine")
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "Sabz-Ores Recipes";
    }
}

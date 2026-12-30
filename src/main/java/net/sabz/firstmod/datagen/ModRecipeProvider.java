package net.sabz.firstmod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Recipe;
import net.sabz.firstmod.block.ModBlocks;
import net.sabz.firstmod.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipe, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipe, advancements) {
            @Override
            public void buildRecipes() {

                shaped(RecipeCategory.MISC, ModBlocks.MALACHITE_BLOCK)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R',ModItems.MALACHITE_SHARD)
                        .unlockedBy(getHasName(ModItems.MALACHITE_SHARD), has(ModItems.MALACHITE_SHARD))
                        .group("malachite")
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.CITRINE_BLOCK)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R',ModItems.CITRINE_SHARD)
                        .unlockedBy(getHasName(ModItems.CITRINE_SHARD), has(ModItems.CITRINE_SHARD))
                        .group("citrine")
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.CELESTITE_BLOCK)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R',ModItems.CELESTITE_SHARD)
                        .unlockedBy(getHasName(ModItems.CELESTITE_SHARD), has(ModItems.CELESTITE_SHARD))
                        .group("celestite")
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.CARNELIAN_BLOCK)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R',ModItems.CARNELIAN_SHARD)
                        .unlockedBy(getHasName(ModItems.CARNELIAN_SHARD), has(ModItems.CARNELIAN_SHARD))
                        .group("carnelian")
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.RHOCROS_BLOCK)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R',ModItems.RHOCROS_SHARD)
                        .unlockedBy(getHasName(ModItems.RHOCROS_SHARD), has(ModItems.RHOCROS_SHARD))
                        .group("rhocros")
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.RHODONITE_BLOCK)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R',ModItems.RHODONITE_SHARD)
                        .unlockedBy(getHasName(ModItems.RHODONITE_SHARD), has(ModItems.RHODONITE_SHARD))
                        .group("rhodonite")
                        .save(output);

            }
        };
    }

    @Override
    public String getName() {
        return "Sabz-Geode Recipes";
    }
}

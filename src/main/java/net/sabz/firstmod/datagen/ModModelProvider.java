package net.sabz.firstmod.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.sabz.firstmod.block.ModBlocks;
import net.sabz.firstmod.item.ModItems;

import static net.minecraft.client.data.models.BlockModelGenerators.*;

public class ModModelProvider extends FabricModelProvider {

    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        // MALACHITE
        createCube(blockModelGenerators, ModBlocks.MALACHITE_BLOCK,     "block/malachite/malachite_block");
        createCube(blockModelGenerators, ModBlocks.BUDDING_MALACHITE,     "block/malachite/budding_malachite");
        createCluster(blockModelGenerators, ModBlocks.MALACHITE_CLUSTER,      "block/malachite/malachite_cluster", "item/malachite/malachite_cluster");
        createCluster(blockModelGenerators, ModBlocks.LARGE_MALACHITE_BUD,    "block/malachite/large_malachite_bud", "item/malachite/large_malachite_bud");
        createCluster(blockModelGenerators, ModBlocks.MEDIUM_MALACHITE_BUD,   "block/malachite/medium_malachite_bud", "item/malachite/medium_malachite_bud");
        createCluster(blockModelGenerators, ModBlocks.SMALL_MALACHITE_BUD,    "block/malachite/small_malachite_bud", "item/malachite/small_malachite_bud");

        // CITRINE
        createCube(blockModelGenerators, ModBlocks.CITRINE_BLOCK,     "block/citrine/citrine_block");
        createCube(blockModelGenerators, ModBlocks.BUDDING_CITRINE,     "block/citrine/budding_citrine");
        createCluster(blockModelGenerators, ModBlocks.CITRINE_CLUSTER,      "block/citrine/citrine_cluster", "item/citrine/citrine_cluster");
        createCluster(blockModelGenerators, ModBlocks.LARGE_CITRINE_BUD,    "block/citrine/large_citrine_bud", "item/citrine/large_citrine_bud");
        createCluster(blockModelGenerators, ModBlocks.MEDIUM_CITRINE_BUD,   "block/citrine/medium_citrine_bud", "item/citrine/medium_citrine_bud");
        createCluster(blockModelGenerators, ModBlocks.SMALL_CITRINE_BUD,    "block/citrine/small_citrine_bud", "item/citrine/small_citrine_bud");

        // CELESTITE
        createCube(blockModelGenerators, ModBlocks.CELESTITE_BLOCK,     "block/celestite/celestite_block");
        createCube(blockModelGenerators, ModBlocks.BUDDING_CELESTITE,     "block/celestite/budding_celestite");
        createCluster(blockModelGenerators, ModBlocks.CELESTITE_CLUSTER,      "block/celestite/celestite_cluster", "item/celestite/celestite_cluster");
        createCluster(blockModelGenerators, ModBlocks.LARGE_CELESTITE_BUD,    "block/celestite/large_celestite_bud", "item/celestite/large_celestite_bud");
        createCluster(blockModelGenerators, ModBlocks.MEDIUM_CELESTITE_BUD,   "block/celestite/medium_celestite_bud", "item/celestite/medium_celestite_bud");
        createCluster(blockModelGenerators, ModBlocks.SMALL_CELESTITE_BUD,    "block/celestite/small_celestite_bud", "item/celestite/small_celestite_bud");


        // CARNELIAN
        createCube(blockModelGenerators, ModBlocks.CARNELIAN_BLOCK,     "block/carnelian/carnelian_block");
        createCube(blockModelGenerators, ModBlocks.BUDDING_CARNELIAN,     "block/carnelian/budding_carnelian");
        createCluster(blockModelGenerators, ModBlocks.CARNELIAN_CLUSTER,      "block/carnelian/carnelian_cluster", "item/carnelian/carnelian_cluster");
        createCluster(blockModelGenerators, ModBlocks.LARGE_CARNELIAN_BUD,    "block/carnelian/large_carnelian_bud", "item/carnelian/large_carnelian_bud");
        createCluster(blockModelGenerators, ModBlocks.MEDIUM_CARNELIAN_BUD,   "block/carnelian/medium_carnelian_bud", "item/carnelian/medium_carnelian_bud");
        createCluster(blockModelGenerators, ModBlocks.SMALL_CARNELIAN_BUD,    "block/carnelian/small_carnelian_bud", "item/carnelian/small_carnelian_bud");

        // RHOCROS
        createCube(blockModelGenerators, ModBlocks.RHOCROS_BLOCK,     "block/rhocros/rhocros_block");
        createCube(blockModelGenerators, ModBlocks.BUDDING_RHOCROS,     "block/rhocros/budding_rhocros");
        createCluster(blockModelGenerators, ModBlocks.RHOCROS_CLUSTER,      "block/rhocros/rhocros_cluster", "item/rhocros/rhocros_cluster");
        createCluster(blockModelGenerators, ModBlocks.LARGE_RHOCROS_BUD,    "block/rhocros/large_rhocros_bud", "item/rhocros/large_rhocros_bud");
        createCluster(blockModelGenerators, ModBlocks.MEDIUM_RHOCROS_BUD,   "block/rhocros/medium_rhocros_bud", "item/rhocros/medium_rhocros_bud");
        createCluster(blockModelGenerators, ModBlocks.SMALL_RHOCROS_BUD,    "block/rhocros/small_rhocros_bud", "item/rhocros/small_rhocros_bud");

        // RHODONITE
        createCube(blockModelGenerators, ModBlocks.RHODONITE_BLOCK,     "block/rhodonite/rhodonite_block");
        createCube(blockModelGenerators, ModBlocks.BUDDING_RHODONITE,     "block/rhodonite/budding_rhodonite");
        createCluster(blockModelGenerators, ModBlocks.RHODONITE_CLUSTER,      "block/rhodonite/rhodonite_cluster", "item/rhodonite/rhodonite_cluster");
        createCluster(blockModelGenerators, ModBlocks.LARGE_RHODONITE_BUD,    "block/rhodonite/large_rhodonite_bud", "item/rhodonite/large_rhodonite_bud");
        createCluster(blockModelGenerators, ModBlocks.MEDIUM_RHODONITE_BUD,   "block/rhodonite/medium_rhodonite_bud", "item/rhodonite/medium_rhodonite_bud");
        createCluster(blockModelGenerators, ModBlocks.SMALL_RHODONITE_BUD,    "block/rhodonite/small_rhodonite_bud", "item/rhodonite/small_rhodonite_bud");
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

    // Custom helper method to change the texture path for normal and budding blocks
    private void createCube(BlockModelGenerators gen, Block block, String texturePath) {

        Identifier texture = Identifier.fromNamespaceAndPath("first-mod", texturePath);

        TextureMapping mapping = new TextureMapping().put(TextureSlot.ALL, new Material(texture));

        MultiVariant model = BlockModelGenerators.plainVariant(
                ModelTemplates.CUBE_ALL.create(block, mapping, gen.modelOutput)
        );

        gen.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(block, model)
        );
    }

    // Another custom helper method to change the path of where textures are taken from for the cluster and buds
    // it also changes the default path to a custom one so that the textures get registered properly from the correct file
    private void createCluster(BlockModelGenerators gen, Block block, String texturePath, String itemModelPath) {

        Identifier texture = Identifier.fromNamespaceAndPath("first-mod", texturePath);

        TextureMapping mapping = new TextureMapping().put(TextureSlot.CROSS, new Material(texture));
        MultiVariant model = BlockModelGenerators.plainVariant(
                ModelTemplates.CROSS.create(block, mapping, gen.modelOutput));
        gen.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(block, model)
                        .with(ROTATIONS_COLUMN_WITH_FACING));

        gen.registerSimpleItemModel(block, Identifier.fromNamespaceAndPath("first-mod", itemModelPath));
    }

    private static final PropertyDispatch<VariantMutator> ROTATIONS_COLUMN_WITH_FACING = PropertyDispatch.modify(BlockStateProperties.FACING)
            .select(Direction.DOWN, X_ROT_180)
            .select(Direction.UP, NOP)
            .select(Direction.NORTH, X_ROT_90)
            .select(Direction.SOUTH, X_ROT_90.then(Y_ROT_180))
            .select(Direction.WEST, X_ROT_90.then(Y_ROT_270))
            .select(Direction.EAST, X_ROT_90.then(Y_ROT_90));
}

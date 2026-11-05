package net.sabz.firstmod.block;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.sabz.firstmod.FirstMod;

import java.util.function.Function;

public class ModBlocks {

    // MALACHITE
    public static final Block MALACHITE_BLOCK = registerBlock("malachite_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).mapColor(DyeColor.GREEN)));

    public static final Block MALACHITE_CLUSTER = registerBlock("malachite_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(SoundType.AMETHYST_CLUSTER)
                    .mapColor(MapColor.COLOR_GREEN)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
                    .pushReaction(PushReaction.DESTROY)));

        // THE BUDS

    public static final Block LARGE_MALACHITE_BUD = registerBlock("large_malachite_bud",
            properties -> new AmethystClusterBlock(5.0F, 10.0F, properties
                    .sound(SoundType.LARGE_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 4)
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block MEDIUM_MALACHITE_BUD = registerBlock("medium_malachite_bud",
            properties -> new AmethystClusterBlock(4.0F, 10.0F, properties
                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 2)
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block SMALL_MALACHITE_BUD = registerBlock("small_malachite_bud",
            properties -> new AmethystClusterBlock(3.0F, 8.0F, properties
                    .sound(SoundType.SMALL_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 1)
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block BUDDING_MALACHITE = registerBlock("budding_malachite",
            properties -> new BuddingGeodeBlock(properties
                    .mapColor(MapColor.COLOR_GREEN)
                    .randomTicks()
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY),
                    SMALL_MALACHITE_BUD,
                    MEDIUM_MALACHITE_BUD,
                    LARGE_MALACHITE_BUD,
                    MALACHITE_CLUSTER));

    // CITRINE

    public static final Block CITRINE_BLOCK = registerBlock("citrine_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).mapColor(DyeColor.YELLOW)));

    public static final Block CITRINE_CLUSTER = registerBlock("citrine_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(SoundType.AMETHYST_CLUSTER)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
                    .pushReaction(PushReaction.DESTROY)));

    // THE BUDS

    public static final Block LARGE_CITRINE_BUD = registerBlock("large_citrine_bud",
            properties -> new AmethystClusterBlock(5.0F, 10.0F, properties
                    .sound(SoundType.LARGE_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 4)
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block MEDIUM_CITRINE_BUD = registerBlock("medium_citrine_bud",
            properties -> new AmethystClusterBlock(4.0F, 10.0F, properties
                    .sound(SoundType.MEDIUM_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 2)
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block SMALL_CITRINE_BUD = registerBlock("small_citrine_bud",
            properties -> new AmethystClusterBlock(3.0F, 8.0F, properties
                    .sound(SoundType.SMALL_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 1)
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block BUDDING_CITRINE = registerBlock("budding_citrine",
            properties -> new BuddingGeodeBlock(properties
                    .mapColor(MapColor.COLOR_YELLOW)
                    .randomTicks()
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY),
                    SMALL_CITRINE_BUD,
                    MEDIUM_CITRINE_BUD,
                    LARGE_CITRINE_BUD,
                    CITRINE_CLUSTER));

    // CELESTITE
    public static  final Block CELESTITE_BLOCK = registerBlock("celestite_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).mapColor(DyeColor.LIGHT_BLUE)));

    // CARNELIAN
    public static  final Block CARNELIAN_BLOCK = registerBlock("carnelian_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).mapColor(DyeColor.ORANGE)));

    // RHOCROS
    public static  final Block RHOCROS_BLOCK = registerBlock("rhocros_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).mapColor(DyeColor.PINK)));

    // RHODONITE
    public static  final Block RHODONITE_BLOCK = registerBlock("rhodonite_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).mapColor(DyeColor.RED)));

    private  static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply((BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(FirstMod.MOD_ID, name)))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(FirstMod.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block){
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(FirstMod.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FirstMod.MOD_ID, name)))));
    }


    public static void registeringModBlocks() {
        FirstMod.LOGGER.info("Registering Mod Blocks for " + FirstMod.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(output -> {
            // MALACHITE
            output.accept(MALACHITE_BLOCK);
            output.accept(MALACHITE_CLUSTER);
            output.accept(LARGE_MALACHITE_BUD);
            output.accept(MEDIUM_MALACHITE_BUD);
            output.accept(SMALL_MALACHITE_BUD);
            output.accept(BUDDING_MALACHITE);

            // CITRINE
            output.accept(CITRINE_BLOCK);
            output.accept(CITRINE_CLUSTER);
            output.accept(LARGE_CITRINE_BUD);
            output.accept(MEDIUM_CITRINE_BUD);
            output.accept(SMALL_CITRINE_BUD);
            output.accept(BUDDING_CITRINE);

            // CELESTITE
            output.accept(CELESTITE_BLOCK);

            // CARNELIAN
            output.accept(CARNELIAN_BLOCK);

            // RHOCROS
            output.accept(RHOCROS_BLOCK);

            // RHODONITE
            output.accept(RHODONITE_BLOCK);
        });
    }
}

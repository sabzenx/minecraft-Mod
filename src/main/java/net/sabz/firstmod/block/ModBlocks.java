package net.sabz.firstmod.block;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.sabz.firstmod.FirstMod;

import java.util.function.Function;

public class ModBlocks {

    // MALACHITE
    public static final Block MALACHITE_BLOCK = registerBlock("malachite_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK).mapColor(MapColor.COLOR_GREEN)));

    public static final Block MALACHITE_CLUSTER = registerBlock("malachite_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(BlockSoundSets.AMETHYST_CLUSTER)
                    .mapColor(MapColor.COLOR_GREEN)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
                    .pushReaction(PushReaction.POPPED)));

        // THE BUDS

    public static final Block LARGE_MALACHITE_BUD = registerBlock("large_malachite_bud",
            properties -> new AmethystClusterBlock(5.0F, 10.0F, properties
                    .sound(BlockSoundSets.LARGE_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 4)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block MEDIUM_MALACHITE_BUD = registerBlock("medium_malachite_bud",
            properties -> new AmethystClusterBlock(4.0F, 10.0F, properties
                    .sound(BlockSoundSets.MEDIUM_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 2)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block SMALL_MALACHITE_BUD = registerBlock("small_malachite_bud",
            properties -> new AmethystClusterBlock(3.0F, 8.0F, properties
                    .sound(BlockSoundSets.SMALL_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_GREEN)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 1)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block BUDDING_MALACHITE = registerBlock("budding_malachite",
            properties -> new BuddingGeodeBlock(properties
                    .mapColor(MapColor.COLOR_GREEN)
                    .randomTicks()
                    .strength(1.5F)
                    .sound(BlockSoundSets.AMETHYST_BLOCK)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.POPPED),
                    SMALL_MALACHITE_BUD,
                    MEDIUM_MALACHITE_BUD,
                    LARGE_MALACHITE_BUD,
                    MALACHITE_CLUSTER));

    // CITRINE

    public static final Block CITRINE_BLOCK = registerBlock("citrine_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK).mapColor(MapColor.COLOR_YELLOW)));

    public static final Block CITRINE_CLUSTER = registerBlock("citrine_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(BlockSoundSets.AMETHYST_CLUSTER)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
                    .pushReaction(PushReaction.POPPED)));

    // THE BUDS

    public static final Block LARGE_CITRINE_BUD = registerBlock("large_citrine_bud",
            properties -> new AmethystClusterBlock(5.0F, 10.0F, properties
                    .sound(BlockSoundSets.LARGE_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 4)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block MEDIUM_CITRINE_BUD = registerBlock("medium_citrine_bud",
            properties -> new AmethystClusterBlock(4.0F, 10.0F, properties
                    .sound(BlockSoundSets.MEDIUM_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 2)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block SMALL_CITRINE_BUD = registerBlock("small_citrine_bud",
            properties -> new AmethystClusterBlock(3.0F, 8.0F, properties
                    .sound(BlockSoundSets.SMALL_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 1)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block BUDDING_CITRINE = registerBlock("budding_citrine",
            properties -> new BuddingGeodeBlock(properties
                    .mapColor(MapColor.COLOR_YELLOW)
                    .randomTicks()
                    .strength(1.5F)
                    .sound(BlockSoundSets.AMETHYST_BLOCK)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.POPPED),
                    SMALL_CITRINE_BUD,
                    MEDIUM_CITRINE_BUD,
                    LARGE_CITRINE_BUD,
                    CITRINE_CLUSTER));

    // CELESTITE
    public static  final Block CELESTITE_BLOCK = registerBlock("celestite_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK).mapColor(MapColor.COLOR_LIGHT_BLUE)));

    public static final Block CELESTITE_CLUSTER = registerBlock("celestite_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(BlockSoundSets.AMETHYST_CLUSTER)
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
                    .pushReaction(PushReaction.POPPED)));

    // THE BUDS 

    public static final Block LARGE_CELESTITE_BUD = registerBlock("large_celestite_bud",
            properties -> new AmethystClusterBlock(5.0F, 10.0F, properties
                    .sound(BlockSoundSets.LARGE_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 4)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block MEDIUM_CELESTITE_BUD = registerBlock("medium_celestite_bud",
            properties -> new AmethystClusterBlock(4.0F, 10.0F, properties
                    .sound(BlockSoundSets.MEDIUM_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 2)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block SMALL_CELESTITE_BUD = registerBlock("small_celestite_bud",
            properties -> new AmethystClusterBlock(3.0F, 8.0F, properties
                    .sound(BlockSoundSets.SMALL_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 1)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block BUDDING_CELESTITE = registerBlock("budding_celestite",
            properties -> new BuddingGeodeBlock(properties
                    .mapColor(MapColor.COLOR_LIGHT_BLUE)
                    .randomTicks()
                    .strength(1.5F)
                    .sound(BlockSoundSets.AMETHYST_BLOCK)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.POPPED),
                    SMALL_CELESTITE_BUD,
                    MEDIUM_CELESTITE_BUD,
                    LARGE_CELESTITE_BUD,
                    CELESTITE_CLUSTER));

    // CARNELIAN
    public static  final Block CARNELIAN_BLOCK = registerBlock("carnelian_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK).mapColor(MapColor.COLOR_ORANGE)));

    public static final Block CARNELIAN_CLUSTER = registerBlock("carnelian_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(BlockSoundSets.AMETHYST_CLUSTER)
                    .mapColor(MapColor.COLOR_ORANGE)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
                    .pushReaction(PushReaction.POPPED)));

    // THE BUDS

    public static final Block LARGE_CARNELIAN_BUD = registerBlock("large_carnelian_bud",
            properties -> new AmethystClusterBlock(5.0F, 10.0F, properties
                    .sound(BlockSoundSets.LARGE_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 4)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block MEDIUM_CARNELIAN_BUD = registerBlock("medium_carnelian_bud",
            properties -> new AmethystClusterBlock(4.0F, 10.0F, properties
                    .sound(BlockSoundSets.MEDIUM_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 2)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block SMALL_CARNELIAN_BUD = registerBlock("small_carnelian_bud",
            properties -> new AmethystClusterBlock(3.0F, 8.0F, properties
                    .sound(BlockSoundSets.SMALL_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 1)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block BUDDING_CARNELIAN = registerBlock("budding_carnelian",
            properties -> new BuddingGeodeBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .randomTicks()
                    .strength(1.5F)
                    .sound(BlockSoundSets.AMETHYST_BLOCK)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.POPPED),
                    SMALL_CARNELIAN_BUD,
                    MEDIUM_CARNELIAN_BUD,
                    LARGE_CARNELIAN_BUD,
                    CARNELIAN_CLUSTER));

    // RHOCROS
    public static  final Block RHOCROS_BLOCK = registerBlock("rhocros_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK).mapColor(MapColor.COLOR_PINK)));

    public static final Block RHOCROS_CLUSTER = registerBlock("rhocros_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(BlockSoundSets.AMETHYST_CLUSTER)
                    .mapColor(MapColor.COLOR_PINK)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
                    .pushReaction(PushReaction.POPPED)));

    // THE BUDS

    public static final Block LARGE_RHOCROS_BUD = registerBlock("large_rhocros_bud",
            properties -> new AmethystClusterBlock(5.0F, 10.0F, properties
                    .sound(BlockSoundSets.LARGE_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_PINK)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 4)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block MEDIUM_RHOCROS_BUD = registerBlock("medium_rhocros_bud",
            properties -> new AmethystClusterBlock(4.0F, 10.0F, properties
                    .sound(BlockSoundSets.MEDIUM_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_PINK)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 2)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block SMALL_RHOCROS_BUD = registerBlock("small_rhocros_bud",
            properties -> new AmethystClusterBlock(3.0F, 8.0F, properties
                    .sound(BlockSoundSets.SMALL_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_PINK)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 1)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block BUDDING_RHOCROS = registerBlock("budding_rhocros",
            properties -> new BuddingGeodeBlock(properties
                    .mapColor(MapColor.COLOR_PINK)
                    .randomTicks()
                    .strength(1.5F)
                    .sound(BlockSoundSets.AMETHYST_BLOCK)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.POPPED),
                    SMALL_RHOCROS_BUD,
                    MEDIUM_RHOCROS_BUD,
                    LARGE_RHOCROS_BUD,
                    RHOCROS_CLUSTER));

    // RHODONITE
    public static  final Block RHODONITE_BLOCK = registerBlock("rhodonite_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(BlockSoundSets.AMETHYST_BLOCK).mapColor(MapColor.COLOR_RED)));

    public static final Block RHODONITE_CLUSTER = registerBlock("rhodonite_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(BlockSoundSets.AMETHYST_CLUSTER)
                    .mapColor(MapColor.COLOR_RED)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
                    .pushReaction(PushReaction.POPPED)));

    // THE BUDS

    public static final Block LARGE_RHODONITE_BUD = registerBlock("large_rhodonite_bud",
            properties -> new AmethystClusterBlock(5.0F, 10.0F, properties
                    .sound(BlockSoundSets.LARGE_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_RED)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 4)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block MEDIUM_RHODONITE_BUD = registerBlock("medium_rhodonite_bud",
            properties -> new AmethystClusterBlock(4.0F, 10.0F, properties
                    .sound(BlockSoundSets.MEDIUM_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_RED)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 2)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block SMALL_RHODONITE_BUD = registerBlock("small_rhodonite_bud",
            properties -> new AmethystClusterBlock(3.0F, 8.0F, properties
                    .sound(BlockSoundSets.SMALL_AMETHYST_BUD)
                    .mapColor(MapColor.COLOR_RED)
                    .strength(1.5F)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 1)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block BUDDING_RHODONITE = registerBlock("budding_rhodonite",
            properties -> new BuddingGeodeBlock(properties
                    .mapColor(MapColor.COLOR_RED)
                    .randomTicks()
                    .strength(1.5F)
                    .sound(BlockSoundSets.AMETHYST_BLOCK)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.POPPED),
                    SMALL_RHODONITE_BUD,
                    MEDIUM_RHODONITE_BUD,
                    LARGE_RHODONITE_BUD,
                    RHODONITE_CLUSTER));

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

    public static ResourceKey<Block> getRK(Block block){
        return BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow();
    }


    public static void registeringModBlocks() {
        FirstMod.LOGGER.info("Registering Mod Blocks for " + FirstMod.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(output -> {
            // MALACHITE
            output.accept(MALACHITE_BLOCK);
            output.accept(BUDDING_MALACHITE);
            output.accept(SMALL_MALACHITE_BUD);
            output.accept(MEDIUM_MALACHITE_BUD);
            output.accept(LARGE_MALACHITE_BUD);
            output.accept(MALACHITE_CLUSTER);

            // CITRINE
            output.accept(CITRINE_BLOCK);
            output.accept(BUDDING_CITRINE);
            output.accept(SMALL_CITRINE_BUD);
            output.accept(MEDIUM_CITRINE_BUD);
            output.accept(LARGE_CITRINE_BUD);
            output.accept(CITRINE_CLUSTER);

            // CELESTITE
            output.accept(CELESTITE_BLOCK);
            output.accept(BUDDING_CELESTITE);
            output.accept(SMALL_CELESTITE_BUD);
            output.accept(MEDIUM_CELESTITE_BUD);
            output.accept(LARGE_CELESTITE_BUD);
            output.accept(CELESTITE_CLUSTER);

            // CARNELIAN
            output.accept(CARNELIAN_BLOCK);
            output.accept(BUDDING_CARNELIAN);
            output.accept(SMALL_CARNELIAN_BUD);
            output.accept(MEDIUM_CARNELIAN_BUD);
            output.accept(LARGE_CARNELIAN_BUD);
            output.accept(CARNELIAN_CLUSTER);

            // RHOCROS
            output.accept(RHOCROS_BLOCK);
            output.accept(BUDDING_RHOCROS);
            output.accept(SMALL_RHOCROS_BUD);
            output.accept(MEDIUM_RHOCROS_BUD);
            output.accept(LARGE_RHOCROS_BUD);
            output.accept(RHOCROS_CLUSTER);

            // RHODONITE
            output.accept(RHODONITE_BLOCK);
            output.accept(BUDDING_RHODONITE);
            output.accept(SMALL_RHODONITE_BUD);
            output.accept(MEDIUM_RHODONITE_BUD);
            output.accept(LARGE_RHODONITE_BUD);
            output.accept(RHODONITE_CLUSTER);
        });
    }
}

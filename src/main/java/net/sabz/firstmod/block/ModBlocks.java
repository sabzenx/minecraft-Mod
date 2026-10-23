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
import net.minecraft.world.level.block.BuddingAmethystBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.sabz.firstmod.FirstMod;

import java.util.function.Function;

public class ModBlocks {

    // MALACHITE
    public static final Block MALACHITE_BLOCK = registerBlock("malachite_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).mapColor(DyeColor.ORANGE)));

    public static final Block MALACHITE_CLUSTER = registerBlock("malachite_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(SoundType.AMETHYST_CLUSTER)
                    .mapColor(DyeColor.ORANGE)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block BUDDING_MALACHITE = registerBlock(
            "budding_malachite", properties -> new BuddingAmethystBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .randomTicks() //why does this meth not take nay parameters?? y does it work its in the buddin amethyst block
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block LARGE_MALACHITE_BUD = registerBlock("large_malachite_bud",
            properties -> new AmethystClusterBlock(5.0F, 10.0F, properties
                    .ofLegacyCopy(MALACHITE_CLUSTER) // Check whts wrong here and check y in the actual files is the amethyst large n medium buds r interchanged.
                    .sound(SoundType.LARGE_AMETHYST_BUD) // check whts statex cuz i forgot
                    .lightLevel(statex -> 4)));

    // CITRINE

    public static final Block CITRINE_BLOCK = registerBlock("citrine_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).mapColor(DyeColor.YELLOW)));

    public static final Block CITRINE_CLUSTER = registerBlock("citrine_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(SoundType.AMETHYST_CLUSTER)
                    .mapColor(DyeColor.YELLOW)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block BUDDING_CITRINE = registerBlock(
            "budding_citrine", properties -> new BuddingAmethystBlock(properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .randomTicks()
                    .strength(1.5F)
                    .sound(SoundType.AMETHYST)
                    .requiresCorrectToolForDrops()
                    .pushReaction(PushReaction.DESTROY)));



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
            output.accept(MALACHITE_BLOCK);
            output.accept(CITRINE_BLOCK);
            output.accept(MALACHITE_CLUSTER);
            output.accept(CITRINE_CLUSTER);
        });
    }
}

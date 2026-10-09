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
import net.minecraft.world.level.material.PushReaction;
import net.sabz.firstmod.FirstMod;

import java.util.function.Function;

public class ModBlocks {

    public static final Block MALACHITE_BLOCK = registerBlock("malachite_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).mapColor(DyeColor.ORANGE)));

    public static final Block CITRINE_BLOCK = registerBlock("citrine_block",
            properties -> new Block(properties.strength(1.5f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST).mapColor(DyeColor.YELLOW)));

    public static final Block MALACHITE_CLUSTER = registerBlock("malachite_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(SoundType.AMETHYST_CLUSTER)
                    .mapColor(DyeColor.ORANGE)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
                    .pushReaction(PushReaction.DESTROY)));

    public static final Block CITRINE_CLUSTER = registerBlock("citrine_cluster",
            properties -> new AmethystClusterBlock(7.0f , 10.0f, properties
                    .strength(1.5f)
                    .sound(SoundType.AMETHYST_CLUSTER)
                    .mapColor(DyeColor.YELLOW)
                    .forceSolidOn()
                    .noOcclusion()
                    .lightLevel(_ -> 5)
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

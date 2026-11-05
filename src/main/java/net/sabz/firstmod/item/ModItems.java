package net.sabz.firstmod.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.sabz.firstmod.FirstMod;

import java.util.function.Function;

public class ModItems {
    public static final Item MALACHITE_SHARD = registerItem("malachite_shard", Item::new);
    public static final Item CITRINE_SHARD = registerItem("citrine_shard", Item::new);
    public static final Item CELESTITE_SHARD = registerItem("celestite_shard", Item::new);
    public static final Item CARNELIAN_SHARD = registerItem("carnelian_shard", Item::new);
    public static final Item RHOCROS_SHARD = registerItem("rhocros_shard", Item::new);
    public static final Item RHODONITE_SHARD = registerItem("rhodonite_shard", Item::new);

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(FirstMod.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FirstMod.MOD_ID, name)))));
    }

    public static void registeringModItems() {
        FirstMod.LOGGER.info("Registering Mod Items for" + FirstMod.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(output -> {
            output.accept(MALACHITE_SHARD);
            output.accept(CITRINE_SHARD);
            output.accept(CELESTITE_SHARD);
            output.accept(CARNELIAN_SHARD);
            output.accept(RHOCROS_SHARD);
            output.accept(RHODONITE_SHARD);
        });
    }
}

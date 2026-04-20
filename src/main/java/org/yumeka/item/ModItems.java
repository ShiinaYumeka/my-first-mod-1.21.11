package org.yumeka.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import org.yumeka.MyFirstMod;

import java.util.function.Function;

public class ModItems {


    public static final Item ICE_BLUE = registerItems("ice_blue");
    public static final Item RAW_ICE_BLUE = registerItems("raw_ice_blue");

    private static Item registerItems(String name, Function<Item.Settings, Item> factory, Item.Settings settings) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MyFirstMod.MOD_ID, name));
        Item item = (Item)factory.apply(settings.registryKey(key));
        if (item instanceof BlockItem blockItem) {
            blockItem.appendBlocks(Item.BLOCK_ITEMS, item);
        }

        return Registry.register(Registries.ITEM, key, item);
    }

    private static Item registerItems(String name, Function<Item.Settings, Item> factory) {
        return registerItems(name, factory, new Item.Settings());
    }

    private static Item registerItems(String name) {
        return registerItems(name, Item::new, new Item.Settings());
    }


    private static void addItemToGroup(FabricItemGroupEntries fabricItemGroupEntries) {
        fabricItemGroupEntries.add(ICE_BLUE);
    }

    public static void init(){
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::addItemToGroup);
        MyFirstMod.LOGGER.info("Registering Items For " +  MyFirstMod.MOD_ID);
    }
}

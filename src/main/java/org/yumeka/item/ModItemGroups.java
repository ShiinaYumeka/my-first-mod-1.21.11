package org.yumeka.item;

import net.minecraft.block.Blocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.yumeka.MyFirstMod;

public class ModItemGroups {

//    public static final RegistryKey<ItemGroup> MY_MOD_GROUP = register("my_mod_group");
//
//    private static RegistryKey<ItemGroup> register(String id) {
//        return RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of(MyFirstMod.MOD_ID, id));
//    }

    public static final ItemGroup MY_MOD_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(MyFirstMod.MOD_ID, "my_mod_group"),
            ItemGroup.create(null, -1)
                    .displayName(Text.translatable("itemGroup.my_mod_group"))
                    .icon(() -> new ItemStack(ModItems.ICE_BLUE))
                    .entries((displayContext, entries) -> {
                        entries.add(new ItemStack(ModItems.ICE_BLUE));
                    }).build()
    );

    public static void init() {
        MyFirstMod.LOGGER.info("Registering Item Groups of" + MyFirstMod.MOD_ID);
    }

}

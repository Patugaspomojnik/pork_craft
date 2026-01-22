package net.coban.pork_craft_mod.item;

import net.coban.pork_craft_mod.pork_craft_mod;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class mod_items {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, pork_craft_mod.MODID);

    public static final RegistryObject<Item> ITEM = ITEMS.register("shaurma",
            ()-> new Item(new Item.Properties()));

    //уроды dd

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}

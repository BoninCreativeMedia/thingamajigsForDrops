package net.rk.thingamajigs.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.Thingamajigs;

public class TItem {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Thingamajigs.MODID);

    public static ResourceKey<Item> makeItemResourceKey(String registryName){
        return ResourceKey.create(Registries.ITEM,Thingamajigs.id(registryName));
    }
}

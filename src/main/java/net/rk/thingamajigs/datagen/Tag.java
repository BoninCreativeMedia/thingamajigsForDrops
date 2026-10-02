package net.rk.thingamajigs.datagen;

import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class Tag{
    public static final TagKey<Block> CHAIRS = thingamajigsBlockTag("chairs");
    public static final TagKey<Block> TABLES = thingamajigsBlockTag("tables");

    private static TagKey<Block> thingamajigsBlockTag(String name){
        return BlockTags.create(Identifier.fromNamespaceAndPath("thingamajigs", name));
    }

    private static TagKey<Item> thingamajigsItemTag(String name){
        return ItemTags.create(Identifier.fromNamespaceAndPath("thingamajigs", name));
    }
}

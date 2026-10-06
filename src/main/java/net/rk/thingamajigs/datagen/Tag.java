package net.rk.thingamajigs.datagen;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class Tag{
    public class Block {
        public static final TagKey<net.minecraft.world.level.block.Block> CHAIRS = thingamajigsBlockTag("chairs");
        public static final TagKey<net.minecraft.world.level.block.Block> TABLES = thingamajigsBlockTag("tables");
    }
    public class Item {
        public static final TagKey<net.minecraft.world.item.Item> RESIN_INGREDIENTS = thingamajigsItemTag("resin_ingredients");
        public static final TagKey<net.minecraft.world.item.Item> RUBBER_LOGS = thingamajigsItemTag("rubber_logs");
        public static final TagKey<net.minecraft.world.item.Item> STRIPPED_RUBBER_LOGS = thingamajigsItemTag("stripped_rubber_logs");
    }
    public class Biome {
        public static final TagKey<net.minecraft.world.level.biome.Biome> SUPPORTS_RUBBER_TREE_PLACEMENT = thingamajigsBiomeTag("supports_rubber_tree_placement");
    }

    // thingamajigs-specific
    private static TagKey<net.minecraft.world.level.block.Block> thingamajigsBlockTag(String name){
        return BlockTags.create(Identifier.fromNamespaceAndPath("thingamajigs", name));
    }

    private static TagKey<net.minecraft.world.item.Item> thingamajigsItemTag(String name){
        return ItemTags.create(Identifier.fromNamespaceAndPath("thingamajigs", name));
    }

    private static TagKey<net.minecraft.world.level.biome.Biome> thingamajigsBiomeTag(String name){
        return TagKey.create(Registries.BIOME,Identifier.fromNamespaceAndPath("thingamajigs",name));
    }

    // common
    private static TagKey<net.minecraft.world.level.block.Block> commonBlockTag(String name){
        return BlockTags.create(Identifier.fromNamespaceAndPath("c", name));
    }
    private static TagKey<net.minecraft.world.item.Item> commonItemTag(String name){
        return ItemTags.create(Identifier.fromNamespaceAndPath("c", name));
    }
    private static TagKey<net.minecraft.world.level.biome.Biome> commonBiomeTag(String name){
        return TagKey.create(Registries.BIOME,Identifier.fromNamespaceAndPath("c",name));
    }
}

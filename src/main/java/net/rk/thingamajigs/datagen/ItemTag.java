package net.rk.thingamajigs.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.TBlocks;
import net.rk.thingamajigs.item.TItems;

import java.util.concurrent.CompletableFuture;

public class ItemTag extends ItemTagsProvider {
    public ItemTag(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Thingamajigs.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(Tag.Item.RESIN_INGREDIENTS)
                .add(TItems.TREE_RESIN.getKey())
                .add(BlockItemIds.RESIN_CLUMP.item())
        ;
        tag(Tag.Item.RUBBER_LOGS)
                .add(TBlocks.RUBBER_LOG.asItem().builtInRegistryHolder().getKey())
                .add(TBlocks.RUBBER_WOOD.asItem().builtInRegistryHolder().getKey())
        ;
        tag(Tag.Item.STRIPPED_RUBBER_LOGS)
                .add(TBlocks.STRIPPED_RUBBER_LOG.asItem().builtInRegistryHolder().getKey())
                .add(TBlocks.STRIPPED_RUBBER_WOOD.asItem().builtInRegistryHolder().getKey())
        ;
        tag(ItemTags.PLANKS)
                .add(TBlocks.RUBBER_PLANKS.asItem().builtInRegistryHolder().getKey())
        ;
        tag(ItemTags.LOGS_THAT_BURN)
                .addTags(Tag.Item.RUBBER_LOGS,Tag.Item.STRIPPED_RUBBER_LOGS)
        ;
        tag(Tags.Items.STRIPPED_LOGS)
                .addTag(Tag.Item.STRIPPED_RUBBER_LOGS)
        ;
        tag(ItemTags.BOATS)
                .add(TItems.RUBBER_BOAT.getKey())
                .add(TItems.RUBBER_CHEST_BOAT.getKey())
        ;
        tag(ItemTags.SIGNS)
                .add(TItems.RUBBER_SIGN.getKey())
        ;
        tag(ItemTags.HANGING_SIGNS)
                .add(TItems.RUBBER_HANGING_SIGN.getKey())
        ;
    }

    @Override
    public String getName() {
        return "Thingamajigs Item Tags";
    }
}

package net.rk.thingamajigs.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.TBlocks;

import java.util.concurrent.CompletableFuture;

public class BlockTag extends BlockTagsProvider {
    public BlockTag(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Thingamajigs.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(TBlocks.NOT_QUITE.getKey())

                .add(TBlocks.STONE_CHAIR.getKey())
                .add(TBlocks.GOLD_CHAIR.getKey())
                .add(TBlocks.QUARTZ_CHAIR.getKey())
                .add(TBlocks.NETHER_BRICK_CHAIR.getKey())
                .add(TBlocks.PRISMARINE_CHAIR.getKey())
                .add(TBlocks.PURPUR_CHAIR.getKey())
                .add(TBlocks.SCULK_CHAIR.getKey())
                .add(TBlocks.DIAMOND_CHAIR.getKey())
                .add(TBlocks.IRON_CHAIR.getKey())
        ;
        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(TBlocks.POOP_CHAIR.getKey())
        ;
    }
}

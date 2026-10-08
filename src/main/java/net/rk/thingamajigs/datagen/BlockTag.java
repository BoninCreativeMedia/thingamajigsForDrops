package net.rk.thingamajigs.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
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
        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(TBlocks.DIAMOND_CHAIR.getKey())
                // glow blocks
                .add(TBlocks.WHITE_GLOW_BLOCK.getKey())
                .add(TBlocks.LIGHT_GRAY_GLOW_BLOCK.getKey())
                .add(TBlocks.GRAY_GLOW_BLOCK.getKey())
                .add(TBlocks.BLACK_GLOW_BLOCK.getKey())
                .add(TBlocks.BROWN_GLOW_BLOCK.getKey())
                .add(TBlocks.RED_GLOW_BLOCK.getKey())
                .add(TBlocks.ORANGE_GLOW_BLOCK.getKey())
                .add(TBlocks.YELLOW_GLOW_BLOCK.getKey())
                .add(TBlocks.LIME_GLOW_BLOCK.getKey())
                .add(TBlocks.GREEN_GLOW_BLOCK.getKey())
                .add(TBlocks.CYAN_GLOW_BLOCK.getKey())
                .add(TBlocks.LIGHT_BLUE_GLOW_BLOCK.getKey())
                .add(TBlocks.BLUE_GLOW_BLOCK.getKey())
                .add(TBlocks.PURPLE_GLOW_BLOCK.getKey())
                .add(TBlocks.MAGENTA_GLOW_BLOCK.getKey())
                .add(TBlocks.PINK_GLOW_BLOCK.getKey())
                //
        ;
        tag(BlockTags.DAMPENS_VIBRATIONS)
                .add(TBlocks.MYSTERIOUS_WOOL.getKey())
                .add(TBlocks.OLD_TEAL_WOOL.getKey())
        ;
        tag(BlockTags.OCCLUDES_VIBRATION_SIGNALS)
                .add(TBlocks.MYSTERIOUS_WOOL.getKey())
                .add(TBlocks.OLD_TEAL_WOOL.getKey())
        ;
        tag(BlockTags.SWORD_EFFICIENT)
                .add(TBlocks.MYSTERIOUS_WOOL.getKey())
                .add(TBlocks.OLD_TEAL_WOOL.getKey())
        ;
        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(TBlocks.HOLIDAY_WREATH.getKey())
                .add(TBlocks.FALL_WREATH.getKey())
                .add(TBlocks.RUBBER_SAPLING.getKey())
                .add(TBlocks.RUBBER_LEAVES.getKey())
        ;
        tag(BlockTags.PREVENTS_NEARBY_LEAF_DECAY)
                .add(TBlocks.RUBBER_LOG.getKey())
                .add(TBlocks.RUBBER_WOOD.getKey())
                .add(TBlocks.STRIPPED_RUBBER_LOG.getKey())
                .add(TBlocks.STRIPPED_RUBBER_WOOD.getKey())
        ;
        tag(BlockTags.PLANKS)
                .add(TBlocks.RUBBER_PLANKS.getKey())
        ;
        tag(BlockTags.LOGS)
                .add(TBlocks.RUBBER_LOG.getKey())
                .add(TBlocks.STRIPPED_RUBBER_LOG.getKey())
                .add(TBlocks.RUBBER_WOOD.getKey())
                .add(TBlocks.STRIPPED_RUBBER_WOOD.getKey())
        ;
        tag(BlockTags.OVERWORLD_NATURAL_LOGS)
                .add(TBlocks.RUBBER_LOG.getKey())
        ;
        tag(Tags.Blocks.NATURAL_WOODS)
                .add(TBlocks.RUBBER_WOOD.getKey())
        ;
        tag(BlockTags.LEAVES)
                .add(TBlocks.RUBBER_LEAVES.getKey())
        ;
        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(TBlocks.GOLD_CHAIR.getKey())
                .add(TBlocks.QUARTZ_CHAIR.getKey())
                .add(TBlocks.IRON_CHAIR.getKey())
        ;
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(TBlocks.NOT_QUITE.getKey())
                .add(TBlocks.CUSTOMIZABLE_COPYING_DECO.getKey())
                // glow blocks
                .add(TBlocks.WHITE_GLOW_BLOCK.getKey())
                .add(TBlocks.LIGHT_GRAY_GLOW_BLOCK.getKey())
                .add(TBlocks.GRAY_GLOW_BLOCK.getKey())
                .add(TBlocks.BLACK_GLOW_BLOCK.getKey())
                .add(TBlocks.BROWN_GLOW_BLOCK.getKey())
                .add(TBlocks.RED_GLOW_BLOCK.getKey())
                .add(TBlocks.ORANGE_GLOW_BLOCK.getKey())
                .add(TBlocks.YELLOW_GLOW_BLOCK.getKey())
                .add(TBlocks.LIME_GLOW_BLOCK.getKey())
                .add(TBlocks.GREEN_GLOW_BLOCK.getKey())
                .add(TBlocks.CYAN_GLOW_BLOCK.getKey())
                .add(TBlocks.LIGHT_BLUE_GLOW_BLOCK.getKey())
                .add(TBlocks.BLUE_GLOW_BLOCK.getKey())
                .add(TBlocks.PURPLE_GLOW_BLOCK.getKey())
                .add(TBlocks.MAGENTA_GLOW_BLOCK.getKey())
                .add(TBlocks.PINK_GLOW_BLOCK.getKey())
                // tables
                .add(TBlocks.STONE_TABLE.getKey())
                // chairs
                .add(TBlocks.STONE_CHAIR.getKey())
                .add(TBlocks.GOLD_CHAIR.getKey())
                .add(TBlocks.QUARTZ_CHAIR.getKey())
                .add(TBlocks.NETHER_BRICK_CHAIR.getKey())
                .add(TBlocks.PRISMARINE_CHAIR.getKey())
                .add(TBlocks.PURPUR_CHAIR.getKey())
                .add(TBlocks.SCULK_CHAIR.getKey())
                .add(TBlocks.DIAMOND_CHAIR.getKey())
                .add(TBlocks.IRON_CHAIR.getKey())
                // decos
                .add(TBlocks.CEILING_FAN.getKey())
                .add(TBlocks.OLD_LEGENDARY_COMPUTER.getKey())
        ;
        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(TBlocks.POOP_CHAIR.getKey())
        ;
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(TBlocks.RUBBER_BUTTON.getKey())
                .add(TBlocks.RUBBER_TRAPDOOR.getKey())
                .add(TBlocks.RUBBER_SHELF.getKey())
                .add(TBlocks.RUBBER_DOOR.getKey())
                .add(TBlocks.RUBBER_PRESSURE_PLATE.getKey())
                .add(TBlocks.RUBBER_SIGN.getKey())
                .add(TBlocks.RUBBER_WALL_SIGN.getKey())
                .add(TBlocks.RUBBER_HANGING_SIGN.getKey())
                .add(TBlocks.RUBBER_WALL_HANGING_SIGN.getKey())
                .add(TBlocks.RUBBER_FENCE.getKey())
                .add(TBlocks.RUBBER_FENCE_GATE.getKey())
                .add(TBlocks.RUBBER_STAIRS.getKey())
                .add(TBlocks.RUBBER_SLAB.getKey())
                .add(TBlocks.RUBBER_LOG.getKey())
                .add(TBlocks.RUBBER_WOOD.getKey())
                .add(TBlocks.STRIPPED_RUBBER_LOG.getKey())
                .add(TBlocks.STRIPPED_RUBBER_WOOD.getKey())
        ;
        tag(BlockTags.FEATURES_CANNOT_REPLACE)
                .add(TBlocks.NOT_QUITE.getKey())
                .add(TBlocks.CUSTOMIZABLE_COPYING_DECO.getKey())
                .add(TBlocks.TUBE_MAN_DECO.getKey())
                .add(TBlocks.CEILING_FAN.getKey())
        ;
        tag(BlockTags.FENCE_GATES)
                .add(TBlocks.RUBBER_FENCE_GATE.getKey())
        ;
        tag(BlockTags.WOODEN_FENCES)
                .add(TBlocks.RUBBER_FENCE.getKey())
        ;
        tag(BlockTags.STANDING_SIGNS)
                .add(TBlocks.RUBBER_SIGN.getKey())
        ;
        tag(BlockTags.WALL_SIGNS)
                .add(TBlocks.RUBBER_WALL_SIGN.getKey())
        ;
        tag(BlockTags.CEILING_HANGING_SIGNS)
                .add(TBlocks.RUBBER_HANGING_SIGN.getKey())
        ;
        tag(BlockTags.WALL_HANGING_SIGNS)
                .add(TBlocks.RUBBER_WALL_HANGING_SIGN.getKey())
        ;
        tag(BlockTags.BEDS)
                .add(TBlocks.HOSPITAL_BED.getKey())
                .add(TBlocks.ELECTRIC_HOSPITAL_BED.getKey())
        ;
        tag(BlockTags.WOODEN_SHELVES)
                .add(TBlocks.RUBBER_SHELF.getKey())
        ;
        tag(Tag.Block.CHAIRS)
                .add(TBlocks.STONE_CHAIR.getKey())
                .add(TBlocks.GOLD_CHAIR.getKey())
                .add(TBlocks.QUARTZ_CHAIR.getKey())
                .add(TBlocks.NETHER_BRICK_CHAIR.getKey())
                .add(TBlocks.PRISMARINE_CHAIR.getKey())
                .add(TBlocks.PURPUR_CHAIR.getKey())
                .add(TBlocks.SCULK_CHAIR.getKey())
                .add(TBlocks.POOP_CHAIR.getKey())
                .add(TBlocks.DIAMOND_CHAIR.getKey())
                .add(TBlocks.IRON_CHAIR.getKey())
        ;
        tag(Tag.Block.TABLES)
                .add(TBlocks.STONE_TABLE.getKey())
        ;
    }

    @Override
    public String getName() {
        return "Thingamajigs Block Tags";
    }
}

package net.rk.thingamajigs.datagen;

import net.minecraft.data.BlockFamily;
import net.rk.thingamajigs.block.TBlocks;

public class TBlockFamilies {
    public static final BlockFamily RUBBER_BLOCK_FAMILY =
            new BlockFamily.Builder(TBlocks.RUBBER_PLANKS.get())
                    .sign(TBlocks.RUBBER_SIGN.get(),TBlocks.RUBBER_WALL_SIGN.get())
                    .hangingSign(TBlocks.RUBBER_HANGING_SIGN.get(),TBlocks.RUBBER_WALL_HANGING_SIGN.get())
                    .button(TBlocks.RUBBER_BUTTON.get())
                    .door(TBlocks.RUBBER_DOOR.get())
                    .pressurePlate(TBlocks.RUBBER_PRESSURE_PLATE.get())
                    .fence(TBlocks.RUBBER_FENCE.get())
                    .fenceGate(TBlocks.RUBBER_FENCE_GATE.get())
                    .log(TBlocks.RUBBER_LOG.get())
                    .strippedLog(TBlocks.STRIPPED_RUBBER_LOG.get())
                    .slab(TBlocks.RUBBER_SLAB.get())
                    .stairs(TBlocks.RUBBER_STAIRS.get())
                    .trapdoor(TBlocks.RUBBER_TRAPDOOR.get())
                    .recipeGroupPrefix("wooden")
                    .recipeUnlockedBy("has_planks")
                    .getFamily();
}

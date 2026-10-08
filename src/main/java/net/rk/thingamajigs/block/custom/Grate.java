package net.rk.thingamajigs.block.custom;

import net.minecraft.world.level.block.WaterloggedTransparentBlock;

public class Grate extends WaterloggedTransparentBlock {
    public Grate(Properties properties) {
        super(properties.strength(1f,5f));
    }
}

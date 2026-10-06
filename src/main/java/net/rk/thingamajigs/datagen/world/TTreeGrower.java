package net.rk.thingamajigs.datagen.world;

import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class TTreeGrower {
    public static final TreeGrower RUBBER =
            new TreeGrower("rubber",
                    Optional.empty(),
                    Optional.of(TConfiguredFeature.RUBBER_KEY),
                    Optional.empty());
}

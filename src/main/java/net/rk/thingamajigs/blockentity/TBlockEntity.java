package net.rk.thingamajigs.blockentity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.TBlocks;

import java.util.Set;
import java.util.function.Supplier;

public class TBlockEntity {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Thingamajigs.MODID);

    public static final Supplier<BlockEntityType<CustomizableCopyingDecoBE>> CUSTOMIZABLE_COPYING_DECO_BE =
            BLOCK_ENTITIES.register("customizable_copying_deco_be", () -> new BlockEntityType<>(
                    CustomizableCopyingDecoBE::new, Set.of(TBlocks.CUSTOMIZABLE_COPYING_DECO.get()), false));

    public static final Supplier<BlockEntityType<CeilingFanBE>> CEILING_FAN_BE =
            BLOCK_ENTITIES.register("ceiling_fan_be", () -> new BlockEntityType<>(
                    CeilingFanBE::new, Set.of(TBlocks.CEILING_FAN.get()), false));

    public static final Supplier<BlockEntityType<TubeManDecoBE>> TUBE_MAN_DECO_BE =
            BLOCK_ENTITIES.register("tube_man_deco_be", () -> new BlockEntityType<>(
                    TubeManDecoBE::new, Set.of(TBlocks.TUBE_MAN_DECO.get()), false));

    public static final Supplier<BlockEntityType<LaserLightBE>> LASER_LIGHT_BE =
            BLOCK_ENTITIES.register("laser_light_be", () -> new BlockEntityType<>(
                    LaserLightBE::new, Set.of(TBlocks.LASER_LIGHT.get()), false));
}

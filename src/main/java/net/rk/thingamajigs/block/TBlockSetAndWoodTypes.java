package net.rk.thingamajigs.block;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class TBlockSetAndWoodTypes {
    public static final BlockSetType RUBBER = new BlockSetType(
            "rubber",
            true,true,true,
            BlockSetType.PressurePlateSensitivity.EVERYTHING,
            SoundType.BAMBOO_WOOD,
            SoundEvents.BAMBOO_WOOD_DOOR_CLOSE,SoundEvents.BAMBOO_WOOD_DOOR_OPEN,
            SoundEvents.BAMBOO_WOOD_TRAPDOOR_CLOSE, SoundEvents.BAMBOO_WOOD_TRAPDOOR_OPEN,
            SoundEvents.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF,SoundEvents.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.BAMBOO_WOOD_BUTTON_CLICK_OFF,SoundEvents.BAMBOO_WOOD_BUTTON_CLICK_ON
    );

    public static final WoodType RUBBER_WOOD = new WoodType(RUBBER.name(),RUBBER,
            SoundType.BAMBOO_WOOD,SoundType.BAMBOO_WOOD_HANGING_SIGN,
            SoundEvents.BAMBOO_WOOD_FENCE_GATE_CLOSE,SoundEvents.BAMBOO_WOOD_FENCE_GATE_OPEN);
}

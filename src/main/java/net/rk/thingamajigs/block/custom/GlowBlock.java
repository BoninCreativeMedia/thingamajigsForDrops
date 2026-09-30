package net.rk.thingamajigs.block.custom;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class GlowBlock extends Block {
    public GlowBlock(Properties properties) {
        super(properties
                .emissiveRendering(state -> true)
                .instrument(NoteBlockInstrument.BIT)
                .sound(SoundType.IRON));
    }
}

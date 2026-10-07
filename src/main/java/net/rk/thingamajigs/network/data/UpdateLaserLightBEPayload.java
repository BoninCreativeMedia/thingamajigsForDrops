package net.rk.thingamajigs.network.data;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.rk.thingamajigs.Thingamajigs;

import static net.minecraft.network.codec.StreamCodec.composite;

public record UpdateLaserLightBEPayload(BlockPos blockPos,
                                        float hOsc, float hOscM,
                                        float vOsc, float vOscM,
                                        float movementInterval, float scale,
                                        int customColor, int height,
                                        boolean translucent) implements CustomPacketPayload {
    public static final Type<UpdateLaserLightBEPayload> TYPE = new Type<>(
            Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"laser_light_be_update"));

    // order is key!
    public static final StreamCodec<FriendlyByteBuf, UpdateLaserLightBEPayload> STREAM_CODEC = composite(
            BlockPos.STREAM_CODEC,UpdateLaserLightBEPayload::blockPos,
            ByteBufCodecs.FLOAT,UpdateLaserLightBEPayload::hOsc,
            ByteBufCodecs.FLOAT,UpdateLaserLightBEPayload::hOscM,
            ByteBufCodecs.FLOAT,UpdateLaserLightBEPayload::vOsc,
            ByteBufCodecs.FLOAT,UpdateLaserLightBEPayload::vOscM,
            ByteBufCodecs.FLOAT,UpdateLaserLightBEPayload::movementInterval,
            ByteBufCodecs.FLOAT,UpdateLaserLightBEPayload::scale,
            ByteBufCodecs.INT,UpdateLaserLightBEPayload::customColor,
            ByteBufCodecs.INT,UpdateLaserLightBEPayload::height,
            ByteBufCodecs.BOOL,UpdateLaserLightBEPayload::translucent,
            UpdateLaserLightBEPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

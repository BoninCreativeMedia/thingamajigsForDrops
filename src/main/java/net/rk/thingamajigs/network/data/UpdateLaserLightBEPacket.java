package net.rk.thingamajigs.network.data;

import net.minecraft.core.SectionPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.rk.thingamajigs.blockentity.LaserLightBE;

public class UpdateLaserLightBEPacket {
    public static final UpdateLaserLightBEPacket INSTANCE = new UpdateLaserLightBEPacket();

    public static UpdateLaserLightBEPacket get(){return INSTANCE;}

    public void handle(final UpdateLaserLightBEPayload payload, final IPayloadContext context){
        Player player = context.player();
        Level level = player.level();
        if(level != null){
            if(!level.hasChunk(SectionPos.blockToSectionCoord(payload.blockPos().getX()),
                    SectionPos.blockToSectionCoord(payload.blockPos().getZ()))){
                return;
            }
            else{
                if(level.getBlockEntity(payload.blockPos()) instanceof LaserLightBE laserLight){
                    laserLight.horizontalOscillation = payload.hOsc();
                    laserLight.horizontalOscillationMultiplier = payload.hOscM();
                    laserLight.verticalOscillation = payload.vOsc();
                    laserLight.verticalOscillationMultiplier = payload.vOscM();
                    laserLight.height = payload.height();
                    laserLight.scale = payload.scale();
                    laserLight.movementUpdateInterval = payload.movementInterval();
                    laserLight.translucent = payload.translucent();
                    laserLight.customColor = payload.customColor();
                    laserLight.updateBlock();
                }
            }
        }
    }
}

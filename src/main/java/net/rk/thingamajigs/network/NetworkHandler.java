package net.rk.thingamajigs.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.network.data.UpdateLaserLightBEPacket;
import net.rk.thingamajigs.network.data.UpdateLaserLightBEPayload;

public class NetworkHandler {
    public static void register(final RegisterPayloadHandlersEvent event){
        final PayloadRegistrar payloadRegistrar = event.registrar(Thingamajigs.MODID);
        payloadRegistrar.playToServer(UpdateLaserLightBEPayload.TYPE,UpdateLaserLightBEPayload.STREAM_CODEC, UpdateLaserLightBEPacket.get()::handle);
    }
}

package net.rk.thingamajigs.model;

import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.standalone.SimpleUnbakedStandaloneModel;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;
import net.rk.thingamajigs.Thingamajigs;

@EventBusSubscriber(modid = Thingamajigs.MODID, value = Dist.CLIENT)
public class AdditionalModels {
    public static final StandaloneModelKey<BlockStateModelPart> CEILING_FAN_BASE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "ceiling_fan_base"
    );

    @SubscribeEvent
    public static void registerAdditional(ModelEvent.RegisterStandalone event){
        event.register(CEILING_FAN_BASE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/ceiling_fan_base")
        ));
    }
}

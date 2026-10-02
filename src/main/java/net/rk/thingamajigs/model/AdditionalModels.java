package net.rk.thingamajigs.model;

import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.resources.model.ModelDebugName;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.ColorCollection;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.standalone.SimpleUnbakedStandaloneModel;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;
import net.rk.thingamajigs.Thingamajigs;

import java.util.LinkedHashMap;
import java.util.Map;

@EventBusSubscriber(modid = Thingamajigs.MODID, value = Dist.CLIENT)
public class AdditionalModels {
    // ceiling fan pieces
    public static final StandaloneModelKey<BlockStateModelPart> CEILING_FAN_BASE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "ceiling_fan_base"
    );
    public static final StandaloneModelKey<BlockStateModelPart> CEILING_FAN_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "ceiling_fan_blade"
    );
    public static final StandaloneModelKey<BlockStateModelPart> CEILING_FAN_CONNECTOR = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "ceiling_fan_connector"
    );
    public static final StandaloneModelKey<BlockStateModelPart> CEILING_FAN = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "ceiling_fan"
    );
    // car wash components
    public static final StandaloneModelKey<BlockStateModelPart> MITTER_CURTAIN_BASE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "mitter_curtain_base"
    );
    public static final StandaloneModelKey<BlockStateModelPart> MITTER_CURTAIN = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "mitter_curtain"
    );
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_BRUSH_BASE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_brush_base"
    );
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_SHORT_BRUSH_BASE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_short_brush_base"
    );
    // blue brush (generic name)
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_BRUSH_LONG_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_brush_long_blade"
    );
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_BRUSH_MEDIUM_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_brush_medium_blade"
    );
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_BRUSH_SHORT_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_brush_short_blade"
    );
    // mixed brush
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_MIXED_BRUSH_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_mixed_brush_blade"
    );
    // red brush
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_RED_BRUSH_LONG_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_red_brush_long_blade"
    );
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_RED_BRUSH_MEDIUM_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_red_brush_medium_blade"
    );
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_RED_BRUSH_SHORT_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_red_brush_short_blade"
    );
    // yellow brush
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_YELLOW_BRUSH_LONG_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_yellow_brush_long_blade"
    );
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_YELLOW_BRUSH_MEDIUM_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_yellow_brush_medium_blade"
    );
    public static final StandaloneModelKey<BlockStateModelPart> SPINNING_YELLOW_BRUSH_SHORT_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "spinning_yellow_brush_short_blade"
    );
    // tire scrubber
    public static final StandaloneModelKey<BlockStateModelPart> TIRE_SCRUBBER_BASE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "tire_scrubber_base"
    );
    public static final StandaloneModelKey<BlockStateModelPart> TIRE_SCRUBBER_BLADE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "tire_scrubber_blade"
    );
    // tube man components
    public static final StandaloneModelKey<BlockStateModelPart> TUBE_MAN_BASE = new StandaloneModelKey<>(
            () -> Thingamajigs.MODID + ":" + "tube_man_base"
    );


    @SubscribeEvent
    public static void registerAdditional(ModelEvent.RegisterStandalone event){
        // tube man parts
        for(DyeColor color : DyeColor.values()){
            event.register(new StandaloneModelKey<>(() -> Thingamajigs.MODID + ":" + color.getName().toLowerCase() + "_tube_man_body_section"),
                    SimpleUnbakedStandaloneModel.simpleModelWrapper(
                            Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/" + color.getName().toLowerCase() + "_tube_man_body_section")
                    ));
            event.register(new StandaloneModelKey<>(() -> Thingamajigs.MODID + ":" + color.getName().toLowerCase() + "_tube_man_base_compressed"),
                    SimpleUnbakedStandaloneModel.simpleModelWrapper(
                            Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/" + color.getName().toLowerCase() + "_tube_man_base_compressed")
                    ));
            event.register(new StandaloneModelKey<>(() -> Thingamajigs.MODID + ":" + color.getName().toLowerCase() + "_tube_man_deco"),
                    SimpleUnbakedStandaloneModel.simpleModelWrapper(
                            Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/" + color.getName().toLowerCase() + "_tube_man_deco")
                    ));
            event.register(new StandaloneModelKey<>(() -> Thingamajigs.MODID + ":" + color.getName().toLowerCase() + "_tube_man_head_section"),
                    SimpleUnbakedStandaloneModel.simpleModelWrapper(
                            Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/" + color.getName().toLowerCase() + "_tube_man_head_section")
                    ));
        }
        event.register(TUBE_MAN_BASE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/tube_man_base")
        ));
        // tire scrubber parts
        event.register(TIRE_SCRUBBER_BASE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tire_scrubber_base")
        ));
        event.register(TIRE_SCRUBBER_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tire_scrubber_blade")
        ));
        // other car wash parts
        event.register(SPINNING_SHORT_BRUSH_BASE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_short_brush_base")
        ));
        // red brush
        event.register(SPINNING_RED_BRUSH_LONG_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_red_brush_long_blade")
        ));
        event.register(SPINNING_RED_BRUSH_MEDIUM_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_red_brush_medium_blade")
        ));
        event.register(SPINNING_RED_BRUSH_SHORT_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_red_brush_short_blade")
        ));
        // yellow brush
        event.register(SPINNING_YELLOW_BRUSH_LONG_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_yellow_brush_long_blade")
        ));
        event.register(SPINNING_YELLOW_BRUSH_MEDIUM_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_yellow_brush_medium_blade")
        ));
        event.register(SPINNING_YELLOW_BRUSH_SHORT_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_yellow_brush_short_blade")
        ));
        // ceiling fan parts
        event.register(CEILING_FAN_BASE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/ceiling_fan_base")
        ));
        event.register(CEILING_FAN,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/ceiling_fan")
        ));
        event.register(CEILING_FAN_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/ceiling_fan_blade")
        ));
        event.register(CEILING_FAN_CONNECTOR,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/ceiling_fan_connector")
        ));
        // car wash components
        event.register(MITTER_CURTAIN_BASE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/mitter_curtain_base")
        ));
        event.register(MITTER_CURTAIN,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/mitter_curtain")
        ));
        event.register(SPINNING_BRUSH_BASE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_brush_base")
        ));
        event.register(SPINNING_BRUSH_LONG_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_brush_long_blade")
        ));
        event.register(SPINNING_BRUSH_MEDIUM_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_brush_medium_blade")
        ));
        event.register(SPINNING_BRUSH_SHORT_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_brush_short_blade")
        ));
        event.register(SPINNING_MIXED_BRUSH_BLADE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/spinning_mixed_brush_blade")
        ));
    }
}

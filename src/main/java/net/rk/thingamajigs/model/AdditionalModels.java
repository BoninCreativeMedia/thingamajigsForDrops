package net.rk.thingamajigs.model;

import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.standalone.SimpleUnbakedStandaloneModel;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;
import net.rk.thingamajigs.Thingamajigs;

@EventBusSubscriber(modid = Thingamajigs.MODID, value = Dist.CLIENT)
public class AdditionalModels {
    public static final String STANDALONE_LOCATION = "thingamajigs:standalone/";
    public static final String TUBE_MAN_BASE_LOCATION = "thingamajigs:standalone/tube_man_components/";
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

    public static final StandaloneModelKey<BlockStateModelPart> BLACK_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "black_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> BLACK_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "black_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> BLACK_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "black_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> GRAY_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "gray_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> GRAY_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "gray_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> GRAY_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "gray_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> LIGHT_GRAY_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "light_gray_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> LIGHT_GRAY_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "light_gray_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> LIGHT_GRAY_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "light_gray_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> WHITE_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "white_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> WHITE_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "white_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> WHITE_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "white_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> BROWN_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "brown_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> BROWN_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "brown_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> BROWN_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "brown_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> RED_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "red_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> RED_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "red_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> RED_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "red_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> ORANGE_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "orange_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> ORANGE_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "orange_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> ORANGE_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "orange_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> YELLOW_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "yellow_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> YELLOW_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "yellow_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> YELLOW_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "yellow_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> LIME_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "lime_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> LIME_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "lime_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> LIME_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "lime_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> GREEN_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "green_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> GREEN_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "green_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> GREEN_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "green_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> CYAN_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "cyan_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> CYAN_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "cyan_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> CYAN_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "cyan_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> LIGHT_BLUE_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "light_blue_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> LIGHT_BLUE_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "light_blue_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> LIGHT_BLUE_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "light_blue_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> BLUE_TUBE_MAN_DECO = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + DyeColor.BLUE.getName().toLowerCase() + "_tube_man_deco");
    public static final StandaloneModelKey<BlockStateModelPart> BLUE_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + DyeColor.BLUE.getName().toLowerCase() + "_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> BLUE_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + DyeColor.BLUE.getName().toLowerCase() + "_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> BLUE_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + DyeColor.BLUE.getName().toLowerCase() + "_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> PURPLE_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "purple_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> PURPLE_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "purple_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> PURPLE_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "purple_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> MAGENTA_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "magenta_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> MAGENTA_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "magenta_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> MAGENTA_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "magenta_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> PINK_TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "pink_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> PINK_TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "pink_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> PINK_TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "pink_tube_man_head_section");

    public static final StandaloneModelKey<BlockStateModelPart> LASER_LIGHT_BEAM_PIECE = new StandaloneModelKey<>(
            () -> STANDALONE_LOCATION + "laser_light_beam_piece");

    /* templates for making the three required dyed tube man model keys
    public static final StandaloneModelKey<BlockStateModelPart> _TUBE_MAN_COMPRESSED = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "_tube_man_base_compressed");
    public static final StandaloneModelKey<BlockStateModelPart> _TUBE_MAN_BODY = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "_tube_man_body_section");
    public static final StandaloneModelKey<BlockStateModelPart> _TUBE_MAN_HEAD = new StandaloneModelKey<>(
            () -> TUBE_MAN_BASE_LOCATION + "_tube_man_head_section");
     */

    @SubscribeEvent
    public static void registerAdditional(ModelEvent.RegisterStandalone event){
        // miscellaneous models
        event.register(LASER_LIGHT_BEAM_PIECE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/laser_light_beam_piece")
        ));
        // tube man parts
        event.register(TUBE_MAN_BASE,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/tube_man_base")
        ));
        // black
        event.register(BLACK_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/black_tube_man_base_compressed")
        ));
        event.register(BLACK_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/black_tube_man_body_section")
        ));
        event.register(BLACK_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/black_tube_man_head_section")
        ));
        // gray
        event.register(GRAY_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/gray_tube_man_base_compressed")
        ));
        event.register(GRAY_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/gray_tube_man_body_section")
        ));
        event.register(GRAY_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/gray_tube_man_head_section")
        ));
        // light gray
        event.register(LIGHT_GRAY_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/light_gray_tube_man_base_compressed")
        ));
        event.register(LIGHT_GRAY_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/light_gray_tube_man_body_section")
        ));
        event.register(LIGHT_GRAY_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/light_gray_tube_man_head_section")
        ));
        // white
        event.register(WHITE_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/white_tube_man_base_compressed")
        ));
        event.register(WHITE_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/white_tube_man_body_section")
        ));
        event.register(WHITE_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/white_tube_man_head_section")
        ));
        // brown
        event.register(BROWN_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/brown_tube_man_base_compressed")
        ));
        event.register(BROWN_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/brown_tube_man_body_section")
        ));
        event.register(BROWN_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/brown_tube_man_head_section")
        ));
        // red
        event.register(RED_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/red_tube_man_base_compressed")
        ));
        event.register(RED_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/red_tube_man_body_section")
        ));
        event.register(RED_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/red_tube_man_head_section")
        ));
        // orange
        event.register(ORANGE_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/orange_tube_man_base_compressed")
        ));
        event.register(ORANGE_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/orange_tube_man_body_section")
        ));
        event.register(ORANGE_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/orange_tube_man_head_section")
        ));
        // yellow
        event.register(YELLOW_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/yellow_tube_man_base_compressed")
        ));
        event.register(YELLOW_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/yellow_tube_man_body_section")
        ));
        event.register(YELLOW_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/yellow_tube_man_head_section")
        ));
        // lime
        event.register(LIME_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/lime_tube_man_base_compressed")
        ));
        event.register(LIME_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/lime_tube_man_body_section")
        ));
        event.register(LIME_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/lime_tube_man_head_section")
        ));
        // green
        event.register(GREEN_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/green_tube_man_base_compressed")
        ));
        event.register(GREEN_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/green_tube_man_body_section")
        ));
        event.register(GREEN_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/green_tube_man_head_section")
        ));
        // cyan
        event.register(CYAN_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/cyan_tube_man_base_compressed")
        ));
        event.register(CYAN_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/cyan_tube_man_body_section")
        ));
        event.register(CYAN_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/cyan_tube_man_head_section")
        ));
        // light blue
        event.register(LIGHT_BLUE_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/light_blue_tube_man_base_compressed")
        ));
        event.register(LIGHT_BLUE_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/light_blue_tube_man_body_section")
        ));
        event.register(LIGHT_BLUE_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/light_blue_tube_man_head_section")
        ));
        // blue
        event.register(BLUE_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/blue_tube_man_base_compressed")
        ));
        event.register(BLUE_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/blue_tube_man_body_section")
        ));
        event.register(BLUE_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/blue_tube_man_head_section")
        ));
        // purple
        event.register(PURPLE_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/purple_tube_man_base_compressed")
        ));
        event.register(PURPLE_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/purple_tube_man_body_section")
        ));
        event.register(PURPLE_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/purple_tube_man_head_section")
        ));
        // magenta
        event.register(MAGENTA_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/magenta_tube_man_base_compressed")
        ));
        event.register(MAGENTA_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/magenta_tube_man_body_section")
        ));
        event.register(MAGENTA_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/magenta_tube_man_head_section")
        ));
        // pink
        event.register(PINK_TUBE_MAN_COMPRESSED,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/pink_tube_man_base_compressed")
        ));
        event.register(PINK_TUBE_MAN_BODY,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/pink_tube_man_body_section")
        ));
        event.register(PINK_TUBE_MAN_HEAD,SimpleUnbakedStandaloneModel.simpleModelWrapper(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/pink_tube_man_head_section")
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

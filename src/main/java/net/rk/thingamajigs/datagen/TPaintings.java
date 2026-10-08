package net.rk.thingamajigs.datagen;

import net.minecraft.ChatFormatting;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.decoration.painting.PaintingVariant;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.Utility;

import java.util.Optional;

public class TPaintings {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.PAINTING_VARIANT, TPaintings::bootstrap);

    public static final ResourceKey<PaintingVariant> ANOLE = Thingamajigs.rKeyPaintingVariant("anole");
    public static final ResourceKey<PaintingVariant> BLUE_PEOPLE = Thingamajigs.rKeyPaintingVariant("blue_people");
    public static final ResourceKey<PaintingVariant> BRICK_FIGURE = Thingamajigs.rKeyPaintingVariant("brick_figure");
    public static final ResourceKey<PaintingVariant> COLORS = Thingamajigs.rKeyPaintingVariant("colors");
    public static final ResourceKey<PaintingVariant> CROSSING = Thingamajigs.rKeyPaintingVariant("crossing");
    public static final ResourceKey<PaintingVariant> FARM = Thingamajigs.rKeyPaintingVariant("farm");
    public static final ResourceKey<PaintingVariant> FINALE_WORLD = Thingamajigs.rKeyPaintingVariant("finale_world");
    public static final ResourceKey<PaintingVariant> FIRE_PILE = Thingamajigs.rKeyPaintingVariant("fire_pile");
    public static final ResourceKey<PaintingVariant> FLAME_BOMBER = Thingamajigs.rKeyPaintingVariant("flame_bomber");
    public static final ResourceKey<PaintingVariant> HISTORY_CENTER = Thingamajigs.rKeyPaintingVariant("history_center");
    public static final ResourceKey<PaintingVariant> ICY_PHYSICS = Thingamajigs.rKeyPaintingVariant("icy_physics");
    public static final ResourceKey<PaintingVariant> ISLAND = Thingamajigs.rKeyPaintingVariant("island");
    public static final ResourceKey<PaintingVariant> LEGACY = Thingamajigs.rKeyPaintingVariant("legacy");
    public static final ResourceKey<PaintingVariant> LILIES = Thingamajigs.rKeyPaintingVariant("lilies");
    public static final ResourceKey<PaintingVariant> LOVELY = Thingamajigs.rKeyPaintingVariant("lovely");
    public static final ResourceKey<PaintingVariant> MANSION = Thingamajigs.rKeyPaintingVariant("mansion");
    public static final ResourceKey<PaintingVariant> MYSTERIOUS = Thingamajigs.rKeyPaintingVariant("mysterious");
    public static final ResourceKey<PaintingVariant> OPPOSE = Thingamajigs.rKeyPaintingVariant("oppose");
    public static final ResourceKey<PaintingVariant> PORTABLE_LIGHT_SWITCH = Thingamajigs.rKeyPaintingVariant("portable_light_switch");
    public static final ResourceKey<PaintingVariant> RAILROAD_CABINET = Thingamajigs.rKeyPaintingVariant("railroad_cabinet");
    public static final ResourceKey<PaintingVariant> SEASONINGS_GREETINGS = Thingamajigs.rKeyPaintingVariant("seasonings_greetings");
    public static final ResourceKey<PaintingVariant> SIGN_FIELD = Thingamajigs.rKeyPaintingVariant("sign_field");
    public static final ResourceKey<PaintingVariant> SPEEDY_CAT = Thingamajigs.rKeyPaintingVariant("speedy_cat");
    public static final ResourceKey<PaintingVariant> TEST_CARD_PARODY = Thingamajigs.rKeyPaintingVariant("test_card_parody");
    public static final ResourceKey<PaintingVariant> THE_CHARS = Thingamajigs.rKeyPaintingVariant("the_chars");
    public static final ResourceKey<PaintingVariant> THE_PLAYERS = Thingamajigs.rKeyPaintingVariant("the_players");
    public static final ResourceKey<PaintingVariant> TURTLE = Thingamajigs.rKeyPaintingVariant("turtle");
    public static final ResourceKey<PaintingVariant> VULTURE = Thingamajigs.rKeyPaintingVariant("vulture");


    public static void bootstrap(BootstrapContext<PaintingVariant> context){

        register(context,FARM,16,16, Utility.getCMBAuthorColor());
        register(context,FIRE_PILE,16,16, Utility.getCMBAuthorColor());
        register(context,LILIES,16,16, Utility.getCMBAuthorColor());
        register(context,PORTABLE_LIGHT_SWITCH,16,16, Utility.getCMBAuthorColor());
        register(context,RAILROAD_CABINET,16,16, Utility.getCMBAuthorColor());
        register(context,ANOLE,64,64, Utility.getCMBAuthorColor());
        register(context,TURTLE,64,64, Utility.getCMBAuthorColor());
        register(context,TEST_CARD_PARODY,32,32, Utility.getCMBAuthorColor());
        register(context,LEGACY,32,32, Utility.getCMBAuthorColor());
        register(context,COLORS,16,32, Utility.getCMBAuthorColor());
        register(context,MYSTERIOUS,64,48, Utility.getCMBAuthorColor());
        register(context,FLAME_BOMBER,32,32, Utility.getCMBAuthorColor());
        register(context,HISTORY_CENTER,64,64, Utility.getCMBAuthorColor());
        register(context,THE_PLAYERS,64,32, Utility.getBMAuthorColor());
        register(context,BRICK_FIGURE,64,64, Utility.getBMAuthorColor());
        register(context,FINALE_WORLD,64,48, Utility.getCMBAuthorColor());
        register(context,SIGN_FIELD,64,64, Utility.getCMBAuthorColor());
        register(context,ISLAND,64,64, Utility.getCMBAuthorColor());
        register(context,BLUE_PEOPLE,64,32, Utility.getCMBAuthorColor());
        register(context,SEASONINGS_GREETINGS,64,64, Utility.getCMBAuthorColor());
        register(context,OPPOSE,64,64, Utility.getCMBAuthorColor());
        register(context,ICY_PHYSICS,32,16, Utility.getCMBAuthorColor());
        register(context,SPEEDY_CAT,64,32, Utility.getCMBAuthorColor());
        register(context,VULTURE,32,16, Utility.getBMAuthorColor());
        register(context,THE_CHARS,32,16, Utility.getCMBAuthorColor());
        register(context,CROSSING,16,32, Utility.getCMBAuthorColor());
        register(context,LOVELY,32,16, Utility.getCMBAuthorColor());
        register(context,MANSION,80,64, Utility.getCMBAuthorColor());
    }

    public static void register(BootstrapContext<PaintingVariant> context, ResourceKey<PaintingVariant> id, int width, int height, int authorColor) {
        context.register(
                id,
                new PaintingVariant(
                        width / 16,
                        height / 16,
                        id.identifier(),
                        Optional.of(Component.translatable(id.identifier()
                                .toLanguageKey("painting", "title"))
                                .withStyle(ChatFormatting.YELLOW)),
                        Optional.of(Component.translatable(id.identifier()
                        .toLanguageKey("painting", "author"))
                        .withColor(authorColor))
                )
        );
    }

    public static void registerVanillaLike(BootstrapContext<PaintingVariant> context, ResourceKey<PaintingVariant> id, int width, int height) {
        context.register(
                id,
                new PaintingVariant(
                        width / 16,
                        height / 16,
                        id.identifier(),
                        Optional.of(Component.translatable(id.identifier()
                                        .toLanguageKey("painting", "title"))
                                .withStyle(ChatFormatting.YELLOW)),
                        Optional.of(Component.translatable(id.identifier()
                                        .toLanguageKey("painting", "author"))
                                .withStyle(ChatFormatting.GRAY))
                )
        );
    }
}

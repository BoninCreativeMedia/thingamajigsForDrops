package net.rk.thingamajigs.general;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.Thingamajigs;

import java.util.function.Supplier;

public class TSoundEvent {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, Thingamajigs.MODID);

    public static final Supplier<SoundEvent> STATIC = SOUND_EVENTS.register("static",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "static")));
    public static final Supplier<SoundEvent> HORN = SOUND_EVENTS.register("horn",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "horn")));
    public static final Supplier<SoundEvent> CODE = SOUND_EVENTS.register("code",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "code")));
    public static final Supplier<SoundEvent> BEEP = SOUND_EVENTS.register("beep",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "beep")));

    public static final Supplier<SoundEvent> ELECTRONIC = SOUND_EVENTS.register("electronic",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "electronic")));
    public static final Supplier<SoundEvent> METALLIC = SOUND_EVENTS.register("metallic",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "metallic")));
    public static final Supplier<SoundEvent> OLD = SOUND_EVENTS.register("old",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "old")));
    public static final Supplier<SoundEvent> PLUCK = SOUND_EVENTS.register("pluck",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "pluck")));

    public static final Supplier<SoundEvent> POOP = SOUND_EVENTS.register("poop",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "poop")));
    public static final Supplier<SoundEvent> AIR = SOUND_EVENTS.register("air",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "air")));
    public static final Supplier<SoundEvent> WATER_NOISE = SOUND_EVENTS.register("water_noise",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "water_noise")));

    public static final Supplier<SoundEvent> POOP_BREAK = SOUND_EVENTS.register("poop_break",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "poop_break")));
    public static final Supplier<SoundEvent> POOP_HIT = SOUND_EVENTS.register("poop_hit",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "poop_hit")));
    public static final Supplier<SoundEvent> POOP_STEP = SOUND_EVENTS.register("poop_step",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "poop_step")));

    public static final Supplier<SoundEvent> MOBILE_BEEP = SOUND_EVENTS.register("mobile_beep",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_beep")));

    public static final Supplier<SoundEvent> MOBILE_ZERO = SOUND_EVENTS.register("mobile_zero",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_zero")));

    public static final Supplier<SoundEvent> MOBILE_ONE = SOUND_EVENTS.register("mobile_one",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_one")));
    public static final Supplier<SoundEvent> MOBILE_TWO = SOUND_EVENTS.register("mobile_two",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_two")));
    public static final Supplier<SoundEvent> MOBILE_THREE = SOUND_EVENTS.register("mobile_three",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_three")));
    public static final Supplier<SoundEvent> MOBILE_FOUR = SOUND_EVENTS.register("mobile_four",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_four")));
    public static final Supplier<SoundEvent> MOBILE_FIVE = SOUND_EVENTS.register("mobile_five",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_five")));
    public static final Supplier<SoundEvent> MOBILE_SIX = SOUND_EVENTS.register("mobile_six",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_six")));
    public static final Supplier<SoundEvent> MOBILE_SEVEN = SOUND_EVENTS.register("mobile_seven",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_seven")));
    public static final Supplier<SoundEvent> MOBILE_EIGHT = SOUND_EVENTS.register("mobile_eight",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_eight")));
    public static final Supplier<SoundEvent> MOBILE_NINE = SOUND_EVENTS.register("mobile_nine",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_nine")));
    public static final Supplier<SoundEvent> MOBILE_POUND = SOUND_EVENTS.register("mobile_pound",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_pound")));
    public static final Supplier<SoundEvent> MOBILE_STAR = SOUND_EVENTS.register("mobile_star",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "mobile_star")));

    public static final Supplier<SoundEvent> POP = SOUND_EVENTS.register("pop",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "pop")));
    public static final Supplier<SoundEvent> YODELER = SOUND_EVENTS.register("yodeler",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "yodeler")));

    public static final Supplier<SoundEvent> LARGE_POOP = SOUND_EVENTS.register("large_poop",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "large_poop")));

    public static final Supplier<SoundEvent> ERROR = SOUND_EVENTS.register("error",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "error")));

    public static final Supplier<SoundEvent> SQUEAK = SOUND_EVENTS.register("squeak",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "squeak")));

    public static final Supplier<SoundEvent> PLASTIC_SHUFFLING = SOUND_EVENTS.register("plastic_shuffling",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "plastic_shuffling")));


    // phone calls
    public static final Supplier<SoundEvent> PHONE_BIRDS_PERHAPS = SOUND_EVENTS.register("birds_perhaps",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"birds_perhaps")));
    public static final Supplier<SoundEvent> PHONE_NO_SERVICE = SOUND_EVENTS.register("no_service",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"no_service")));
    public static final Supplier<SoundEvent> PHONE_NOT_A_NUMBER = SOUND_EVENTS.register("not_a_number",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"not_a_number")));
    public static final Supplier<SoundEvent> PHONE_SONG_MAYBE = SOUND_EVENTS.register("song_maybe",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"song_maybe")));



    // instruments for blocks
    public static final Supplier<SoundEvent> KICK_DRUM = SOUND_EVENTS.register("kick",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"kick")));
    public static final Supplier<SoundEvent> SNARE_DRUM = SOUND_EVENTS.register("snare",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"snare")));
    public static final Supplier<SoundEvent> TOM_DRUM = SOUND_EVENTS.register("tom",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"tom")));
    public static final Supplier<SoundEvent> FLOOR_TOM_DRUM = SOUND_EVENTS.register("floor_tom",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"floor_tom")));
    public static final Supplier<SoundEvent> HIHAT = SOUND_EVENTS.register("hihat",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"hihat")));
    public static final Supplier<SoundEvent> CRASH_CYMBAL = SOUND_EVENTS.register("crash",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"crash")));
    public static final Supplier<SoundEvent> CONGA = SOUND_EVENTS.register("conga",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"conga")));
    public static final Supplier<SoundEvent> BONGO = SOUND_EVENTS.register("bongo",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"bongo")));

    // instrument hit noises
    public static final Supplier<SoundEvent> METALLIC_HIT = SOUND_EVENTS.register("metallic_hit",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"metallic_hit")));
    public static final Supplier<SoundEvent> NATURAL_HIT = SOUND_EVENTS.register("natural_hit",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"natural_hit")));
    public static final Supplier<SoundEvent> PAPER_HIT = SOUND_EVENTS.register("paper_hit",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"paper_hit")));
    public static final Supplier<SoundEvent> RATTLE_HIT = SOUND_EVENTS.register("rattle_hit",
            () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"rattle_hit")));
}

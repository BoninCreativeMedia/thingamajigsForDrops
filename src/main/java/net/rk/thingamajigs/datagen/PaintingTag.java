package net.rk.thingamajigs.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.PaintingVariantTags;
import net.minecraft.world.entity.decoration.painting.PaintingVariant;
import net.rk.thingamajigs.Thingamajigs;

import java.util.concurrent.CompletableFuture;

public class PaintingTag extends TagsProvider<PaintingVariant> {
    public PaintingTag(PackOutput output,CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, Registries.PAINTING_VARIANT, lookupProvider, Thingamajigs.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(PaintingVariantTags.PLACEABLE)
                .add(TPaintings.ANOLE)
                .add(TPaintings.BLUE_PEOPLE)
                .add(TPaintings.BRICK_FIGURE)
                .add(TPaintings.COLORS)
                .add(TPaintings.CROSSING)
                .add(TPaintings.FARM)
                .add(TPaintings.FINALE_WORLD)
                .add(TPaintings.FIRE_PILE)
                .add(TPaintings.FLAME_BOMBER)
                .add(TPaintings.HISTORY_CENTER)
                .add(TPaintings.ICY_PHYSICS)
                .add(TPaintings.ISLAND)
                .add(TPaintings.LEGACY)
                .add(TPaintings.LILIES)
                .add(TPaintings.LOVELY)
                .add(TPaintings.MANSION)
                .add(TPaintings.MYSTERIOUS)
                .add(TPaintings.OPPOSE)
                .add(TPaintings.PORTABLE_LIGHT_SWITCH)
                .add(TPaintings.RAILROAD_CABINET)
                .add(TPaintings.SEASONINGS_GREETINGS)
                .add(TPaintings.SIGN_FIELD)
                .add(TPaintings.SPEEDY_CAT)
                .add(TPaintings.TEST_CARD_PARODY)
                .add(TPaintings.THE_CHARS)
                .add(TPaintings.THE_PLAYERS)
                .add(TPaintings.TURTLE)
                .add(TPaintings.VULTURE)
                .replace(false)
        ;
    }
}

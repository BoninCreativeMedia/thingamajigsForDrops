package net.rk.thingamajigs.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.neoforged.neoforge.common.Tags;
import net.rk.thingamajigs.Thingamajigs;

import java.util.concurrent.CompletableFuture;

public class BiomeTag extends BiomeTagsProvider {
    public BiomeTag(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Thingamajigs.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(Tag.Biome.SUPPORTS_RUBBER_TREE_PLACEMENT)
                .addTag(Tags.Biomes.IS_JUNGLE)
        ;
    }

    @Override
    public String getName() {
        return "Thingamajigs Biome Tags";
    }
}

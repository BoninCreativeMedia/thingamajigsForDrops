package net.rk.thingamajigs.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import net.neoforged.neoforge.registries.datamaps.builtin.Strippable;
import net.rk.thingamajigs.block.TBlocks;

import java.util.concurrent.CompletableFuture;

public class TDataMaps extends DataMapProvider {
    public TDataMaps(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        final var strippableBlocks = builder(NeoForgeDataMaps.STRIPPABLES);
        final var oxidizableBlocks = builder(NeoForgeDataMaps.OXIDIZABLES);
        final var waxableBlocks = builder(NeoForgeDataMaps.WAXABLES);

        strippableBlocks.add(TBlocks.RUBBER_LOG.getKey(),new Strippable(TBlocks.STRIPPED_RUBBER_LOG.get()),false);
        strippableBlocks.add(TBlocks.RUBBER_WOOD.getKey(),new Strippable(TBlocks.STRIPPED_RUBBER_WOOD.get()),false);
    }

    @Override
    public String getName() {
        return "Thingamajigs DataMap Provider";
    }
}

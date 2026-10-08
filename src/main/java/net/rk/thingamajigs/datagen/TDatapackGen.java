package net.rk.thingamajigs.datagen;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.datagen.world.TBiomeModifier;
import net.rk.thingamajigs.datagen.world.TConfiguredFeature;
import net.rk.thingamajigs.datagen.world.TPlacedFeature;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class TDatapackGen extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, TConfiguredFeature::bootstrap)
            .add(Registries.PLACED_FEATURE, TPlacedFeature::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, TBiomeModifier::bootstrap)
            .add(Registries.PAINTING_VARIANT, TPaintings::bootstrap);

    public TDatapackGen(PackOutput output, CompletableFuture<RegistrySetBuilder.PatchedRegistries> registries) {
        super(output, registries, Set.of(Thingamajigs.MODID));
    }
}

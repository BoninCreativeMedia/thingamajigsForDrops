package net.rk.thingamajigs.datagen.world;

import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.datagen.Tag;

public class TBiomeModifier {
    public static final ResourceKey<BiomeModifier> ADD_RUBBER_TREE = registerKey("add_rubber_tree");
    public static final ResourceKey<BiomeModifier> ADD_FALLEN_RUBBER_TREE = registerKey("add_fallen_rubber_tree");
    /*public static final ResourceKey<BiomeModifier> ADD_WISPY_WEEDS_RIVER = registerKey("add_wispy_weeds_river");
    public static final ResourceKey<BiomeModifier> ADD_BULBLETS_JUNGLE = registerKey("add_bulblets_jungle");*/

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

        context.register(ADD_RUBBER_TREE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(Tag.Biome.SUPPORTS_RUBBER_TREE_PLACEMENT),
                HolderSet.direct(placedFeatures.getOrThrow(TPlacedFeature.RUBBER_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION));

        context.register(ADD_FALLEN_RUBBER_TREE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(Tag.Biome.SUPPORTS_RUBBER_TREE_PLACEMENT),
                HolderSet.direct(placedFeatures.getOrThrow(TPlacedFeature.FALLEN_RUBBER_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION));

        /*context.register(ADD_WISPY_WEEDS_RIVER, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(Tag.RIVER_PLANTS_SUPPORTED),
                HolderSet.direct(placedFeatures.getOrThrow(TPlacedFeature.WISPY_WEEDS_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION
        ));

        context.register(ADD_BULBLETS_JUNGLE, new BiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(Tag.CAN_SPAWN_JUNGLE_PLANTS),
                HolderSet.direct(placedFeatures.getOrThrow(TPlacedFeature.BULBLET_PATCH_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION
        ));*/
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, Identifier.fromNamespaceAndPath(Thingamajigs.MODID,name));
    }
}

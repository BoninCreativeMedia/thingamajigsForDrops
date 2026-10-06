package net.rk.thingamajigs.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.rk.thingamajigs.Thingamajigs;

public class TRegistries {
    public static final ResourceKey<Registry<LaserLightPatternDefinition>> LASER_LIGHT_PATTERN_KEY = key("laser_light_pattern");

    private static <T> ResourceKey<Registry<T>> key(String name) {
        return ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath(Thingamajigs.MODID, name));
    }
}

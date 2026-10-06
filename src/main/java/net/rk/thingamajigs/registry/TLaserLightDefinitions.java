package net.rk.thingamajigs.registry;

import com.mojang.logging.LogUtils;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.rk.thingamajigs.Thingamajigs;

public class TLaserLightDefinitions {
    public static final ResourceKey<LaserLightPatternDefinition> DEFAULT = ResourceKey.create(TRegistries.LASER_LIGHT_PATTERN_KEY,
            Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"default"));

    public static void bootstrap(BootstrapContext<LaserLightPatternDefinition> context){
        LogUtils.getLogger().debug("Thingamajigs is registering Laser Light Pattern Definitions...");
        context.register(DEFAULT,new LaserLightPatternDefinition(
                Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"default_pattern"),
                "laser_light_pattern_definition.thingamajigs.default",
                "normal-normal-flashing-fading-flashing-normal",
                "16717848-16768024-1638224-1596159-8722687-16717973",
                "10,51,73,26,19,17")
        );
    }
}

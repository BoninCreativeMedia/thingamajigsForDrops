package net.rk.thingamajigs.container;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.Thingamajigs;

import java.util.function.Supplier;

public class TMenu {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(BuiltInRegistries.MENU,
            Thingamajigs.MODID);

    public static final Supplier<MenuType<LaserLightMenu>> LASER_LIGHT_MENU = MENU_TYPES.register("laser_light_menu",
            () -> IMenuTypeExtension.create(LaserLightMenu::new));
}

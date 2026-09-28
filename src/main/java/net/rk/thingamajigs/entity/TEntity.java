package net.rk.thingamajigs.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.Thingamajigs;

import java.util.function.Supplier;

public class TEntity {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.createEntities(Thingamajigs.MODID);

    public static final DeferredHolder<EntityType<?>,EntityType<Chair>> CHAIR = register("chair",
            () -> EntityType.Builder.<Chair>of(Chair::new,MobCategory.MISC)
                    .sized(0.00001F, 0.00001F)
                    .setUpdateInterval(20)
                    .clientTrackingRange(16)
                    .fireImmune());

    public static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String name, Supplier<EntityType.Builder<T>> builder) {
        return ENTITY_TYPES.register(name, () -> builder.get().build(Thingamajigs.rKeyEntityType(name)));
    }
}

package net.rk.thingamajigs.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.item.TItems;

import java.util.function.Supplier;

public class TEntity {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.createEntities(Thingamajigs.MODID);

    public static final DeferredHolder<EntityType<?>,EntityType<Chair>> CHAIR = register("chair",
            () -> EntityType.Builder.<Chair>of(Chair::new,MobCategory.MISC)
                    .sized(0.00001F, 0.00001F)
                    .setUpdateInterval(20)
                    .clientTrackingRange(16)
                    .fireImmune());

    public static final DeferredHolder<EntityType<?>,EntityType<Boat>> RUBBER_BOAT = register("rubber_boat",
            () -> EntityType.Builder.<Boat>of(customBoatFactory(() -> TItems.RUBBER_BOAT.asItem()),MobCategory.MISC)
                    .noLootTable()
                    .sized(1.375f, 0.5625f)
                    .eyeHeight(0.5625f)
                    .clientTrackingRange(10));

    public static final DeferredHolder<EntityType<?>,EntityType<ChestBoat>> RUBBER_CHEST_BOAT = register("rubber_chest_boat",
            () -> EntityType.Builder.<ChestBoat>of(customChestBoatFactory(() -> TItems.RUBBER_CHEST_BOAT.asItem()),MobCategory.MISC)
                    .noLootTable()
                    .sized(1.375f, 0.5625f)
                    .eyeHeight(0.5625f)
                    .clientTrackingRange(10));

    public static EntityType.EntityFactory<Boat> customBoatFactory(Supplier<Item> droppedBoatItem) {
        return (entityType, level) -> new Boat(entityType, level, droppedBoatItem);
    }
    public static EntityType.EntityFactory<ChestBoat> customChestBoatFactory(Supplier<Item> droppedChestBoatItem) {
        return (entityType, level) -> new ChestBoat(entityType, level, droppedChestBoatItem);
    }

    public static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String name, Supplier<EntityType.Builder<T>> builder) {
        return ENTITY_TYPES.register(name, () -> builder.get().build(Thingamajigs.rKeyEntityType(name)));
    }
}

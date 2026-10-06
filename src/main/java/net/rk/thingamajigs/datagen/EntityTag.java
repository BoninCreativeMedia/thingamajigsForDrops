package net.rk.thingamajigs.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.entity.TEntity;

import java.util.concurrent.CompletableFuture;

public class EntityTag extends TagsProvider<EntityType<?>> {
    public EntityTag(PackOutput output,CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, BuiltInRegistries.ENTITY_TYPE.key(), lookupProvider, Thingamajigs.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(EntityTypeTags.BOAT)
                .add(TEntity.RUBBER_BOAT.getKey())
                .add(TEntity.RUBBER_CHEST_BOAT.getKey())
        ;
    }

    @Override
    public String getName() {
        return "Thingamajigs Entity Tags";
    }
}

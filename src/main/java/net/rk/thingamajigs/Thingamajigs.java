package net.rk.thingamajigs;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.rk.thingamajigs.block.TBlock;
import net.rk.thingamajigs.datagen.BlockTag;
import net.rk.thingamajigs.datagen.Language;
import net.rk.thingamajigs.datagen.Loot;
import net.rk.thingamajigs.datagen.Models;
import net.rk.thingamajigs.entity.TEntity;
import net.rk.thingamajigs.item.TItem;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

import java.util.List;
import java.util.Set;

@EventBusSubscriber(modid = Thingamajigs.MODID)
@Mod(Thingamajigs.MODID)
public class Thingamajigs {
    public static final String MODID = "thingamajigs";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static ResourceKey<Item> rKeyItem(String name){
        return ResourceKey.create(Registries.ITEM, id(name));
    }
    public static ResourceKey<EntityType<?>> rKeyEntityType(String name){
        return ResourceKey.create(Registries.ENTITY_TYPE, id(name));
    }
    public static Identifier id(String idName){
        return Identifier.fromNamespaceAndPath(MODID,idName);
    }

    public Thingamajigs(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.debug("Thingamajigs test mode");

        TEntity.ENTITY_TYPES.register(modEventBus);
        TBlock.BLOCKS.register(modEventBus);
        TItem.ITEMS.register(modEventBus);
    }

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event){
        event.createProvider(Models::new);
        event.createProvider(Language::new);
        event.createProvider(((output, lookupProvider) -> new LootTableProvider(
                output, Set.of(), List.of(
                        new LootTableProvider.SubProviderEntry(Loot::new, LootContextParamSets.BLOCK)),
                lookupProvider
        )));
        event.createProvider(BlockTag::new);
    }
}

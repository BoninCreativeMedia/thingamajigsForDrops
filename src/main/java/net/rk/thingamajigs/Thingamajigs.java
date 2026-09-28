package net.rk.thingamajigs;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.rk.thingamajigs.block.TBlock;
import net.rk.thingamajigs.datagen.*;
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
    public static final boolean releaseMode = false;

    public enum Category implements StringRepresentable {
        APPLIANCE("appliance",Utility.hexToInt("0xFDBE00")),
        ARCADE("arcade",Utility.hexToInt("0x3358C4")),
        BASE("base",8421504),// <- color is gray in integer form, but could be hex 5849A4 for blueish purple
        CAR_WASH("car_wash",Utility.hexToInt("0x3C74CA")),
        COMPUTER("computer",Utility.hexToInt("0x32D18A")),
        FACTORY("factory",Utility.hexToInt("0x767361")),
        FURNITURE("furniture",Utility.hexToInt("0x5555BE")),
        GAME_CONSOLE("game_console",Utility.hexToInt("0x2F4961")),
        HEALTH("health",Utility.hexToInt("0xF6431F")),
        HOLIDAY("holiday",Utility.hexToInt("0x148949")),
        HOME("home",Utility.hexToInt("0x59A5B7")),
        INFRASTRUCTURE("infrastructure",Utility.hexToInt("0x5D5D5D")),
        MINI("mini",Utility.hexToInt("0x7F92AC")),
        MISCELLANEOUS("miscellaneous",Utility.hexToInt("0x2D2E2F")),
        MUSIC("music",Utility.hexToInt("0x914EB7")),
        PHONE("phone",Utility.hexToInt("0x9A3671")),
        SAFETY("safety",Utility.hexToInt("0xBB6BB0")),
        SCIENCE("science",Utility.hexToInt("0xC484FF")),
        SPORTS("sports",Utility.hexToInt("0x5F7139")),
        TECHNOLOGY("technology",Utility.hexToInt("0x4F8445")),
        TOY("toy",Utility.hexToInt("0xB4A424"));
        private final String name;
        private final int color;
        Category(String categoryName,int textColor){
            this.name = categoryName;
            this.color = textColor;
        }
        @Override
        public String getSerializedName() {
            return this.name;
        }
        public int getColor(){
            return color;
        }
    }

    public static ResourceKey<Block> rKeyBlock(String name){
        return ResourceKey.create(Registries.BLOCK, id(name));
    }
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
        if(!releaseMode){
            event.createProvider(Models::new);
            event.createProvider(Language::new);
            event.createProvider(((output, lookupProvider) -> new LootTableProvider(
                    output, Set.of(), List.of(
                    new LootTableProvider.SubProviderEntry(Loot::new, LootContextParamSets.BLOCK)),
                    lookupProvider
            )));
            event.createProvider(BlockTag::new);
            event.createProvider(Recipe.RecipeRunner::new);
        }
    }
}

package net.rk.thingamajigs;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.painting.PaintingVariant;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.block.TBlocks;
import net.rk.thingamajigs.blockentity.TBlockEntity;
import net.rk.thingamajigs.container.TMenu;
import net.rk.thingamajigs.datagen.*;
import net.rk.thingamajigs.datagen.TDatapackGen;
import net.rk.thingamajigs.entity.TEntity;
import net.rk.thingamajigs.general.TSoundEvent;
import net.rk.thingamajigs.item.TItems;
import net.rk.thingamajigs.network.NetworkHandler;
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

    public enum Category implements StringRepresentable {
        APPLIANCE("appliance",Utility.hexToInt("0xFDBE00")),
        ARCADE("arcade",Utility.hexToInt("0x3358C4")),
        BASE("base",Utility.hexToInt("0x5849A4")),// could be 816EFF // <- color is gray in integer form, but could be hex 5849A4 for blueish purple
        CAR_WASH("car_wash",Utility.hexToInt("0x3C74CA")),
        COMPUTER("computer",Utility.hexToInt("0x32D18A")),
        FACTORY("factory",Utility.hexToInt("0xF3E7A1")),
        FURNITURE("furniture",Utility.hexToInt("0x5555BE")),
        GAME_CONSOLE("game_console",Utility.hexToInt("0x4988C3")),
        HEALTH("health",Utility.hexToInt("0xF6431F")),
        HOLIDAY("holiday",Utility.hexToInt("0x148949")),
        HOME("home",Utility.hexToInt("0x59A5B7")),
        INFRASTRUCTURE("infrastructure",Utility.hexToInt("0xAC9090")),
        MINI("mini",Utility.hexToInt("0x8CB3E9")),
        MISCELLANEOUS("miscellaneous",Utility.hexToInt("0x727BDD")),
        MUSIC("music",Utility.hexToInt("0x914EB7")),
        PHONE("phone",Utility.hexToInt("0xD7489D")),
        SAFETY("safety",Utility.hexToInt("0xBB6BB0")),
        SCIENCE("science",Utility.hexToInt("0xC484FF")),
        SPORTS("sports",Utility.hexToInt("0x97B559")),
        TECHNOLOGY("technology",Utility.hexToInt("0x75C566")),
        TOY("toy",Utility.hexToInt("0xE2CE2B"));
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
    public static ResourceKey<EntityType<?>> rKeyEntityType(String name){return ResourceKey.create(Registries.ENTITY_TYPE, id(name));}

    /**
     * Create a ResourceKey for a PaintingVariant for use in Thingamajigs and return it
     * @param name The name of the painting variant (which should match the texture name)
     * @return The created ResourceKey
     */
    public static ResourceKey<PaintingVariant> rKeyPaintingVariant(String name){return ResourceKey.create(Registries.PAINTING_VARIANT,id(name));}
    public static Identifier id(String idName){
        return Identifier.fromNamespaceAndPath(MODID,idName);
    }

    private static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE,Thingamajigs.MODID);

    public static final DeferredHolder<DataComponentType<?>,DataComponentType<Integer>> MONEY = DATA_COMPONENTS.register("money",
            () -> DataComponentType.<Integer>builder()
                    .persistent(ExtraCodecs.intRange(0,Integer.MAX_VALUE))
                    .networkSynchronized(ByteBufCodecs.VAR_INT).build());

    public static final DeferredHolder<DataComponentType<?>,DataComponentType<Integer>> MODE = DATA_COMPONENTS.register("mode",
            () -> DataComponentType.<Integer>builder()
                    .persistent(ExtraCodecs.intRange(0,8))
                    .networkSynchronized(ByteBufCodecs.VAR_INT).build());

    public static final DeferredHolder<DataComponentType<?>,DataComponentType<Integer>> RENDER_MODE = DATA_COMPONENTS.register("render_mode",
            () -> DataComponentType.<Integer>builder()
                    .persistent(ExtraCodecs.intRange(0,3))
                    .networkSynchronized(ByteBufCodecs.VAR_INT).build());

    public static final DeferredHolder<DataComponentType<?>,DataComponentType<Boolean>> RESET_PARAMETERS_ON_USE = DATA_COMPONENTS.register("reset_parameters_on_use",
            () -> DataComponentType.<Boolean>builder()
                    .persistent(Codec.BOOL)
                    .networkSynchronized(ByteBufCodecs.BOOL).build());

    public Thingamajigs(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(NetworkHandler::register);
        DATA_COMPONENTS.register(modEventBus);
        TSoundEvent.SOUND_EVENTS.register(modEventBus);
        TBlockEntity.BLOCK_ENTITIES.register(modEventBus);
        TEntity.ENTITY_TYPES.register(modEventBus);
        TMenu.MENU_TYPES.register(modEventBus);
        TBlocks.BLOCKS.register(modEventBus);
        // old versions need to be able to update without changing much in worlds
        TItems.ITEMS.addAlias(Identifier.parse("thingamajigs:christmas_component"),
                Identifier.parse("thingamajigs:holiday_component"));
        TBlocks.BLOCKS.addAlias(Identifier.parse("thingamajigs:christmas_wreath"),
                Identifier.parse("thingamajigs:holiday_wreath"));
        TItems.ITEMS.addAlias(Identifier.parse("thingamajigs:christmas_wreath"),
                Identifier.parse("thingamajigs:holiday_wreath"));
        TBlocks.BLOCKS.addAlias(Identifier.parse("thingamajigs:minigolf_grass_block"),
                Identifier.parse("thingamajigs:minigolf_grass"));
        TItems.ITEMS.register(modEventBus);
    }

    @SubscribeEvent
    public static void registerAdditionalBlocksForBlockEntities(BlockEntityTypeAddBlocksEvent event){
        event.modify(BlockEntityTypes.SIGN,TBlocks.RUBBER_SIGN.get(),TBlocks.RUBBER_WALL_SIGN.get());
        event.modify(BlockEntityTypes.HANGING_SIGN,TBlocks.RUBBER_HANGING_SIGN.get(),TBlocks.RUBBER_WALL_HANGING_SIGN.get());
        event.modify(BlockEntityTypes.SHELF,TBlocks.RUBBER_SHELF.get());
    }

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event){
        if(!FMLEnvironment.isProduction()){
            event.createProvider(TSound::new);
            event.createProvider(TDataMaps::new);
            event.createProvider(Models::new);
            event.createProvider(Language::new);
            event.createProvider(((output, lookupProvider) -> new LootTableProvider(
                    output, Set.of(), List.of(
                    new LootTableProvider.SubProviderEntry(Loot::new, LootContextParamSets.BLOCK)),
                    lookupProvider
            )));
            event.createProvider(BlockTag::new);
            event.createProvider(ItemTag::new);
            event.createProvider(EntityTag::new);
            event.createProvider(BiomeTag::new);
            event.createProvider(Recipe.RecipeRunner::new);
            event.createDatapackRegistryObjects(TDatapackGen.BUILDER,Set.of(Thingamajigs.MODID));
            event.createProvider(PaintingTag::new);
        }
    }
}

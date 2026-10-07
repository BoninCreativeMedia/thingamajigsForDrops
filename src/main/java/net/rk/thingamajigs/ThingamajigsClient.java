package net.rk.thingamajigs;

import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterPictureInPictureRenderersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.block.TBlocks;
import net.rk.thingamajigs.blockentity.TBlockEntity;
import net.rk.thingamajigs.container.TMenu;
import net.rk.thingamajigs.container.screen.LaserLightScreen;
import net.rk.thingamajigs.container.special.LaserLightPictureInPictureState;
import net.rk.thingamajigs.entity.TEntity;
import net.rk.thingamajigs.item.TItems;
import net.rk.thingamajigs.render.*;

import java.util.List;

@Mod(value = Thingamajigs.MODID, dist = Dist.CLIENT)
public class ThingamajigsClient {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB,Thingamajigs.MODID);

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> thingamajigsMainTab = CREATIVE_TABS.register("thingamajigs_creative_mode_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> TItems.THINGAMAJIG.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.thingamajigs.decorations"))
                    .displayItems(TItems.ITEMS.getEntries())
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS.registry())
                    .build());

    public static final ModelLayerLocation RUBBER_BOAT = new ModelLayerLocation(Identifier.parse("thingamajigs:boat/rubber"),"main");
    public static final ModelLayerLocation RUBBER_CHEST_BOAT = new ModelLayerLocation(Identifier.parse("thingamajigs:chest_boat/rubber"),"main");


    public ThingamajigsClient(IEventBus modEventBus, ModContainer modContainer){
        CREATIVE_TABS.register(modEventBus);
        modEventBus.addListener(ThingamajigsClient::buildCreativeTabContents);
        modEventBus.addListener(ThingamajigsClient::registerModelLayers);
        modEventBus.addListener(ThingamajigsClient::registerRenderers);
        modEventBus.addListener(ThingamajigsClient::registerColors);
        modEventBus.addListener(ThingamajigsClient::registerScreens);
        modEventBus.addListener(ThingamajigsClient::registerPiPs);
    }

    public static void registerScreens(RegisterMenuScreensEvent event){
        event.register(TMenu.LASER_LIGHT_MENU.get(),LaserLightScreen::new);
    }

    public static void registerPiPs(RegisterPictureInPictureRenderersEvent event){

    }

    public static void registerModelLayers(EntityRenderersEvent.RegisterLayerDefinitions registerLayerDefinitions){
        registerLayerDefinitions.registerLayerDefinition(RUBBER_BOAT,() -> BoatModel.createBoatModel());
        registerLayerDefinitions.registerLayerDefinition(RUBBER_CHEST_BOAT,() -> BoatModel.createChestBoatModel());
    }

    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers registerRenderers){
        registerRenderers.registerEntityRenderer(TEntity.CHAIR.get(), ChairRenderer::new);
        registerRenderers.registerBlockEntityRenderer(TBlockEntity.CUSTOMIZABLE_COPYING_DECO_BE.get(), CustomizableCopyingDecoBERenderer::new);
        registerRenderers.registerBlockEntityRenderer(TBlockEntity.CEILING_FAN_BE.get(), CeilingFanBeRenderer::new);
        registerRenderers.registerBlockEntityRenderer(TBlockEntity.TUBE_MAN_DECO_BE.get(), TubeManDecoBERenderer::new);
        registerRenderers.registerEntityRenderer(TEntity.RUBBER_BOAT.get(),(ctx) -> new BoatRenderer(ctx,RUBBER_BOAT));
        registerRenderers.registerEntityRenderer(TEntity.RUBBER_CHEST_BOAT.get(),(ctx) -> new BoatRenderer(ctx,RUBBER_CHEST_BOAT));
        registerRenderers.registerBlockEntityRenderer(TBlockEntity.LASER_LIGHT_BE.get(), LaserLightBERenderer::new);
    }

    public static void registerColors(RegisterColorHandlersEvent.BlockTintSources blockTintSources){
        //BlockTintSources.constant(-9321636, -14647248) lily pad color
        blockTintSources.register(List.of(BlockTintSources.foliage()), TBlocks.RUBBER_LEAVES.get());
    }

    public static void buildCreativeTabContents(BuildCreativeModeTabContentsEvent event){
        if(event.getTab().equals(thingamajigsMainTab)){

        }
        if(event.getTab().equals(CreativeModeTabs.OP_BLOCKS.registryKey())){

        }
    }
}

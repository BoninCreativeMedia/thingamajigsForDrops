package net.rk.thingamajigs;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.blockentity.TBlockEntity;
import net.rk.thingamajigs.entity.TEntity;
import net.rk.thingamajigs.item.TItems;
import net.rk.thingamajigs.render.CeilingFanBeRenderer;
import net.rk.thingamajigs.render.ChairRenderer;
import net.rk.thingamajigs.render.CustomizableCopyingDecoBERenderer;
import net.rk.thingamajigs.render.TubeManDecoBERenderer;

@Mod(value = Thingamajigs.MODID, dist = Dist.CLIENT)
public class ThingamajigsClient {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB,Thingamajigs.MODID);

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> thingamajigsMainTab = CREATIVE_TABS.register("thingamajigs_creative_mode_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> TItems.THINGAMAJIG.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.thingamajigs.decorations"))
                    .displayItems(TItems.ITEMS.getEntries())
                    .build());

    public ThingamajigsClient(IEventBus modEventBus, ModContainer modContainer){
        CREATIVE_TABS.register(modEventBus);
        modEventBus.addListener(ThingamajigsClient::buildCreativeTabContents);
        modEventBus.addListener(ThingamajigsClient::registerModelLayers);
        modEventBus.addListener(ThingamajigsClient::registerRenderers);
    }

    public static void registerModelLayers(EntityRenderersEvent.RegisterLayerDefinitions registerLayerDefinitions){

    }

    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers registerRenderers){
        registerRenderers.registerEntityRenderer(TEntity.CHAIR.get(), ChairRenderer::new);
        registerRenderers.registerBlockEntityRenderer(TBlockEntity.CUSTOMIZABLE_COPYING_DECO_BE.get(), CustomizableCopyingDecoBERenderer::new);
        registerRenderers.registerBlockEntityRenderer(TBlockEntity.CEILING_FAN_BE.get(), CeilingFanBeRenderer::new);
        registerRenderers.registerBlockEntityRenderer(TBlockEntity.TUBE_MAN_DECO_BE.get(), TubeManDecoBERenderer::new);
        registerRenderers.registerEntityRenderer(TEntity.RUBBER_BOAT.get(),(ctx) -> new BoatRenderer(ctx,new ModelLayerLocation(Identifier.parse(""),"main")));
        registerRenderers.registerEntityRenderer(TEntity.RUBBER_CHEST_BOAT.get(),(ctx) -> new BoatRenderer(ctx,new ModelLayerLocation(Identifier.parse(""),"main")));
    }

    public static void buildCreativeTabContents(BuildCreativeModeTabContentsEvent event){
        if(event.getTab().equals(thingamajigsMainTab)){

        }
        if(event.getTab().equals(CreativeModeTabs.OP_BLOCKS.registryKey())){

        }
    }
}

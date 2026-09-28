package net.rk.thingamajigs;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.entity.TEntity;
import net.rk.thingamajigs.item.TItem;
import net.rk.thingamajigs.render.ChairRenderer;

@Mod(value = Thingamajigs.MODID, dist = Dist.CLIENT)
public class ThingamajigsClient {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB,Thingamajigs.MODID);

    public static final DeferredHolder<CreativeModeTab,CreativeModeTab> thingamajigsMainTab = CREATIVE_TABS.register("thingamajigs_creative_mode_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> TItem.THINGAMAJIG.get().getDefaultInstance())
                    .title(Component.translatable("itemGroup.thingamajigs.decorations"))
                    .displayItems(TItem.ITEMS.getEntries())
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
    }

    public static void buildCreativeTabContents(BuildCreativeModeTabContentsEvent event){
        if(event.getTab().equals(thingamajigsMainTab)){

        }
    }
}

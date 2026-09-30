package net.rk.thingamajigs.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.Utility;

public class TItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Thingamajigs.MODID);

    public static final DeferredItem<Item> THINGAMAJIG = ITEMS.registerItem("thingamajig",(properties -> new Item(
            new Item.Properties()
                    .component(DataComponents.TOOLTIP_STYLE,Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"thingamajigs_special"))
                    .setId(Thingamajigs.rKeyItem("thingamajig"))
    ){
        @Override
        public Component getName(ItemStack itemStack) {
            if(itemStack.has(DataComponents.CUSTOM_NAME)){
                return itemStack.getComponents().getOrDefault(DataComponents.CUSTOM_NAME, CommonComponents.EMPTY);
            }
            return Component.translatable("item.thingamajigs.thingamajig")
                    .withColor(Utility.hexToInt("0x7044F6"));
        }
    }));

    public static final DeferredItem<Item> THINGAMAJIG_GLOB = ITEMS.registerItem("thingamajig_glob",(properties -> new Item(
            new Item.Properties().setId(Thingamajigs.rKeyItem("thingamajig_glob")))));

    public static final DeferredItem<Item> BASE_COMPONENT = ITEMS.registerItem("base_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("base_component")),Thingamajigs.Category.BASE
    )));
    public static final DeferredItem<Item> INFRASTRUCTURE_COMPONENT = ITEMS.registerItem("infrastructure_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("infrastructure_component")),Thingamajigs.Category.INFRASTRUCTURE
    )));
    public static final DeferredItem<Item> FACTORY_COMPONENT = ITEMS.registerItem("factory_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("factory_component")),Thingamajigs.Category.FACTORY
    )));
    public static final DeferredItem<Item> TECHNOLOGY_COMPONENT = ITEMS.registerItem("technology_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("technology_component")),Thingamajigs.Category.TECHNOLOGY
    )));
    public static final DeferredItem<Item> SPORTS_COMPONENT = ITEMS.registerItem("sports_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("sports_component")),Thingamajigs.Category.SPORTS
    )));
    public static final DeferredItem<Item> FURNITURE_COMPONENT = ITEMS.registerItem("furniture_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("furniture_component")),Thingamajigs.Category.FURNITURE
    )));
    public static final DeferredItem<Item> MISC_COMPONENT = ITEMS.registerItem("misc_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("misc_component")),Thingamajigs.Category.MISCELLANEOUS
    )));
    public static final DeferredItem<Item> MINI_COMPONENT = ITEMS.registerItem("mini_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("mini_component")),Thingamajigs.Category.MINI
    )));
    public static final DeferredItem<Item> CAR_WASH_COMPONENT = ITEMS.registerItem("car_wash_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("car_wash_component")),Thingamajigs.Category.CAR_WASH
    )));
    public static final DeferredItem<Item> COMPUTER_COMPONENT = ITEMS.registerItem("computer_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("computer_component")),Thingamajigs.Category.COMPUTER
    )));
    public static final DeferredItem<Item> GAME_CONSOLE_COMPONENT = ITEMS.registerItem("game_console_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("game_console_component")),Thingamajigs.Category.GAME_CONSOLE
    )));
    public static final DeferredItem<Item> HOLIDAY_COMPONENT = ITEMS.registerItem("holiday_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("holiday_component")),Thingamajigs.Category.HOLIDAY
    )));
    public static final DeferredItem<Item> SAFETY_COMPONENT = ITEMS.registerItem("safety_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("safety_component")),Thingamajigs.Category.SAFETY
    )));
    public static final DeferredItem<Item> ARCADE_COMPONENT = ITEMS.registerItem("arcade_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("arcade_component")),Thingamajigs.Category.ARCADE
    )));
    public static final DeferredItem<Item> HOME_COMPONENT = ITEMS.registerItem("home_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("home_component")),Thingamajigs.Category.HOME
    )));
    public static final DeferredItem<Item> APPLIANCE_COMPONENT = ITEMS.registerItem("appliance_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("appliance_component")),Thingamajigs.Category.APPLIANCE
    )));
    public static final DeferredItem<Item> PHONE_COMPONENT = ITEMS.registerItem("phone_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("phone_component")),Thingamajigs.Category.PHONE
    )));
    public static final DeferredItem<Item> SCIENCE_COMPONENT = ITEMS.registerItem("science_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("science_component")),Thingamajigs.Category.SCIENCE
    )));
    public static final DeferredItem<Item> HEALTH_COMPONENT = ITEMS.registerItem("health_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("health_component")),Thingamajigs.Category.HEALTH
    )));
    public static final DeferredItem<Item> TOY_COMPONENT = ITEMS.registerItem("toy_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("toy_component")),Thingamajigs.Category.TOY
    )));
    public static final DeferredItem<Item> MUSIC_COMPONENT = ITEMS.registerItem("music_component",(properties -> new DecorationComponent(
            new Item.Properties().setId(Thingamajigs.rKeyItem("music_component")),Thingamajigs.Category.MUSIC
    )));

    public static final DeferredItem<Item> TREE_RESIN = ITEMS.registerItem("tree_resin",(properties -> new Item(
            new Item.Properties().setId(Thingamajigs.rKeyItem("tree_resin"))
    )));

    // customization tools
    public static final DeferredItem<Item> CUSTOMIZATION_TOOL = ITEMS.register("customization_tool",
            () -> new CustomizationTool(new Item.Properties()
                    .setId(Thingamajigs.rKeyItem("customization_tool"))));
    public static final DeferredItem<Item> RENDERING_TOOL = ITEMS.register("rendering_tool",
            () -> new CustomizationTool(new Item.Properties().setId(Thingamajigs.rKeyItem("rendering_tool"))){
                @Override
                public void onCraftedPostProcess(ItemStack stack, Level level) {
                    onCraftedPostProcessRenderingTool(stack,level);
                }

                @Override
                public ItemStack getDefaultInstance() {
                    return getDefaultInstanceRenderingTool();
                }

                @Override
                public InteractionResult useOn(UseOnContext context) {
                    return useOnRenderMode(context);
                }

                @Override
                public boolean overrideOtherStackedOnMe(ItemStack stack, ItemStack other, Slot slot, ClickAction action, Player player, SlotAccess access) {
                    return overrideOtherStackedOnMeRenderMode(stack,other,slot,action,player,access);
                }
            });
    public static final DeferredItem<Item> RANDOMIZE_AND_RESET_TOOL = ITEMS.register("randomize_and_reset_tool",
            () -> new RandomizeAndResetTool(new Item.Properties().setId(Thingamajigs.rKeyItem("randomize_and_reset_tool"))));
}

package net.rk.thingamajigs.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.rk.thingamajigs.Thingamajigs;

import java.util.function.Consumer;

public class DecorationComponent extends Item {
    public final Thingamajigs.Category category;
    public DecorationComponent(Properties properties) {
        super(properties);
        this.category = Thingamajigs.Category.BASE;
    }

    public DecorationComponent(Properties properties, Thingamajigs.Category categoryType) {
        super(properties);
        this.category = categoryType;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        String categoryTypeName = "category.thingamajigs." + category.getSerializedName();
        builder.accept(Component.translatable(categoryTypeName + ".desc").withColor(category.getColor()));
    }
}

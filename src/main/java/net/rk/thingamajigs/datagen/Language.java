package net.rk.thingamajigs.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.TBlock;

public class Language extends LanguageProvider {
    public Language(PackOutput output) {
        super(output, Thingamajigs.MODID, "en_US");
    }

    public void addCategory(Thingamajigs.Category category, String nameValue, String descValue) {
        add(Component.literal("category.thingamajigs." + category.getSerializedName()).toString(), Component.literal(nameValue));
        add(Component.literal("category.thingamajigs." + category.getSerializedName() + ".desc").toString(), Component.literal(descValue));
    }

    @Override
    protected void addTranslations() {
        add(TBlock.NOT_QUITE.get(),"The Not Quite Block");
        add(TBlock.STONE_CHAIR.get(),"Stone Chair");
        add("desc.block.thingamajigs.not_quite","It wanted to be self similar, but is not");

        addCategory(Thingamajigs.Category.APPLIANCE,"Appliance","Can craft electronic appliances used in many places");
        addCategory(Thingamajigs.Category.ARCADE,"Arcade","Can craft games and other machines usually seen in arcades");
        addCategory(Thingamajigs.Category.BASE,"Base","Can craft other components");
        addCategory(Thingamajigs.Category.CAR_WASH,"Car Wash","Can craft equipment usually found in car cleaning systems");
        addCategory(Thingamajigs.Category.COMPUTER,"Computer","Can craft electronic devices among other things");
        addCategory(Thingamajigs.Category.FACTORY,"Factory","Can craft things found in factories");
        addCategory(Thingamajigs.Category.FURNITURE,"Furniture","Can craft various types of furnishings");
        addCategory(Thingamajigs.Category.GAME_CONSOLE,"Game Console","Can craft various gaming consoles from many eras");
        addCategory(Thingamajigs.Category.HEALTH,"Health","Can craft hospital tools and other health equipment");
        addCategory(Thingamajigs.Category.HOLIDAY,"Holiday","Can craft certain time-of-year themed elements");
        addCategory(Thingamajigs.Category.HOME,"Home","Can craft things found in the household");
        addCategory(Thingamajigs.Category.INFRASTRUCTURE,"Infrastructure","Can craft structure pieces and other supporting objects");
        addCategory(Thingamajigs.Category.MINI,"Mini","Can craft tiny versions of bigger things");
        addCategory(Thingamajigs.Category.MISCELLANEOUS,"Miscellaneous","Can craft things that don't fit into other categories");
        addCategory(Thingamajigs.Category.MUSIC,"Music","Can craft musical instruments and electronic equipment");
        addCategory(Thingamajigs.Category.PHONE,"Phone","Can craft equipment old and new used in the phone network");
        addCategory(Thingamajigs.Category.SAFETY,"Safety","Can craft warning equipment and other objects");
        addCategory(Thingamajigs.Category.SCIENCE,"Science","Can craft scientific lab and other equipment");
        addCategory(Thingamajigs.Category.SPORTS,"Sports","Can craft fun and competitive sporting equipment");
        addCategory(Thingamajigs.Category.TECHNOLOGY,"Technology","Can craft electronic components and equipment");
        addCategory(Thingamajigs.Category.TOY,"Toy","Can craft plushy, plastic, wooden and other kinds of toys");
    }
}

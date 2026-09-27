package net.rk.thingamajigs.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.TBlock;

public class Language extends LanguageProvider {
    public Language(PackOutput output) {
        super(output, Thingamajigs.MODID, "en_US");
    }

    @Override
    protected void addTranslations() {
        add(TBlock.NOT_QUITE.get(),"The Not Quite Block");
        add("desc.block.thingamajigs.not_quite","It wanted to be self similar, but is not");
    }
}

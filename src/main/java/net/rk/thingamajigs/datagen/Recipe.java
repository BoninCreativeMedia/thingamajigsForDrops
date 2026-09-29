package net.rk.thingamajigs.datagen;

import com.mojang.logging.LogUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.rk.thingamajigs.Utility;
import net.rk.thingamajigs.block.TBlocks;
import net.rk.thingamajigs.item.TItems;

import java.util.concurrent.CompletableFuture;

public class Recipe extends RecipeProvider {
    public Recipe(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    public void buildRecipes() {
        LogUtils.getLogger().debug("Thingamajigs is running as fast as it can to make recipes!");

        shapeless(RecipeCategory.MISC, TItems.THINGAMAJIG.asItem(),4)
                .requires(Items.LAPIS_LAZULI)
                .requires(Items.CLAY)
                .requires(ItemTags.DIRT)
                .unlockedBy(Utility.HAS_ITEM,has(ItemTags.DIRT))
                .save(output);
        toBlockFromNineItems(TItems.THINGAMAJIG.asItem(),TBlocks.NOT_QUITE.asItem());
        fromBlockToNItems(TBlocks.NOT_QUITE.asItem(),TItems.THINGAMAJIG.asItem(),9,"thingamajig_stack_from_not_quite");
    }

    public void toBlockFromFourItems(Item input, Item blockOutput){
        shapeless(RecipeCategory.BUILDING_BLOCKS,blockOutput)
                .requires(input)
                .requires(input)
                .requires(input)
                .requires(input)
                .unlockedBy(Utility.HAS_ITEM,has(input))
                .save(output);
    }

    public void toBlockFromNineItems(Item input, Item blockOutput){
        shapeless(RecipeCategory.BUILDING_BLOCKS,blockOutput)
                .requires(input)
                .requires(input)
                .requires(input)
                .requires(input)
                .requires(input)
                .requires(input)
                .requires(input)
                .requires(input)
                .requires(input)
                .unlockedBy(Utility.HAS_ITEM,has(input))
                .save(output);
    }
    public void fromBlockToNItems(Item blockInput, Item itemOutput, int itemOutputCount, String id){
        shapeless(RecipeCategory.MISC,itemOutput,itemOutputCount)
                .requires(blockInput)
                .unlockedBy(Utility.HAS_ITEM,has(blockInput))
                .save(output,id);
    }

    public static class RecipeRunner extends RecipeProvider.Runner {
        // Get the parameters from the `GatherDataEvent`s.
        public RecipeRunner(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider);
        }

        @Override
        public RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
            return new Recipe(provider, output);
        }

        @Override
        public String getName() {
            return "Thingamajigs Recipe Runner";
        }
    }
}

package net.rk.thingamajigs.datagen;

import com.mojang.logging.LogUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;

import java.util.concurrent.CompletableFuture;

public class Recipe extends RecipeProvider {
    public Recipe(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    public void buildRecipes() {
        LogUtils.getLogger().debug("Thingamajigs is running on the road to make recipes!");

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

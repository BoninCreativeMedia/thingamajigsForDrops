package net.rk.thingamajigs.datagen;

import com.mojang.logging.LogUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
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
                .requires(Items.CLAY_BALL)
                .requires(ItemTags.DIRT)
                .requires(ItemTags.STONE_CRAFTING_MATERIALS)
                .unlockedBy(Utility.HAS_ITEM,has(ItemTags.DIRT))
                .save(output);
        toBlockFromNineItems(TItems.THINGAMAJIG.asItem(),TBlocks.NOT_QUITE.asItem());
        fromBlockToNItems(TBlocks.NOT_QUITE.asItem(),TItems.THINGAMAJIG.asItem(),9,"thingamajig_stack_from_not_quite");
        // wool
        shapeless(RecipeCategory.MISC,TBlocks.MYSTERIOUS_WOOL.asItem(),1)
                .requires(ItemTags.WOOL)
                .requires(TItems.THINGAMAJIG_GLOB)
                .requires(Items.DYE.magenta())
                .requires(Items.DYE.pink())
                .unlockedBy(Utility.HAS_ITEM,has(TItems.THINGAMAJIG_GLOB))
                .group("wool")
                .save(output);
        shapeless(RecipeCategory.MISC,TBlocks.OLD_TEAL_WOOL.asItem(),1)
                .requires(ItemTags.WOOL)
                .requires(TItems.THINGAMAJIG_GLOB)
                .requires(Items.DYE.cyan())
                .requires(Items.DYE.lightBlue())
                .unlockedBy(Utility.HAS_ITEM,has(TItems.THINGAMAJIG_GLOB))
                .group("wool")
                .save(output);
        // components
        this.generateComponents();
        // features
        chair(Items.STICK,Items.STONE,TBlocks.STONE_CHAIR.asItem());
        chair(Items.STICK,Items.GOLD_INGOT,TBlocks.GOLD_CHAIR.asItem());
        chair(Items.QUARTZ,Items.QUARTZ_PILLAR,TBlocks.QUARTZ_CHAIR.asItem());
        chair(Items.NETHER_BRICK_FENCE,Items.NETHER_BRICKS,TBlocks.NETHER_BRICK_CHAIR.asItem());
        chair(Items.PRISMARINE_BRICK_SLAB,Items.PRISMARINE,TBlocks.PRISMARINE_CHAIR.asItem());
        chair(Items.PURPUR_SLAB,Items.PURPUR_PILLAR,TBlocks.PURPUR_CHAIR.asItem());
        chair(Items.ECHO_SHARD,Items.SCULK_CATALYST,TBlocks.SCULK_CHAIR.asItem());
        chair(Items.DYE.brown(),Items.DYED_TERRACOTTA.brown(),TBlocks.POOP_CHAIR.asItem());
        chair(Items.STICK,Items.DIAMOND,TBlocks.DIAMOND_CHAIR.asItem());
        chair(Items.STICK,Items.IRON_INGOT,TBlocks.IRON_CHAIR.asItem());
        table(Items.STONE_SLAB,Items.STONE,TBlocks.STONE_TABLE.asItem());
    }

    public void table(Item slabTableTopMaterial, Item allAndLegMaterial, Item itemOutput){
        shaped(RecipeCategory.MISC,itemOutput,2)
                .define('s',slabTableTopMaterial)
                .define('l',allAndLegMaterial)
                .define('t',TItems.THINGAMAJIG)
                .pattern("sts")
                .pattern("l l")
                .pattern("l l")
                .unlockedBy(Utility.HAS_ITEM,has(allAndLegMaterial))
                .save(output);
    }

    public void chair(Item legs, Item material, Item itemOutput){
        shaped(RecipeCategory.MISC,itemOutput,2)
                .define('l',legs)
                .define('m',material)
                .define('t',TItems.THINGAMAJIG)
                .pattern("m  ")
                .pattern("mtm")
                .pattern("l l")
                .unlockedBy(Utility.HAS_ITEM,has(material))
                .save(output,itemOutput.getDescriptionId().toLowerCase().replaceAll("block.thingamajigs.","") + "_left");
        shaped(RecipeCategory.MISC,itemOutput,2)
                .define('l',legs)
                .define('m',material)
                .define('t',TItems.THINGAMAJIG)
                .pattern("  m")
                .pattern("mtm")
                .pattern("l l")
                .unlockedBy(Utility.HAS_ITEM,has(material))
                .save(output,itemOutput.getDescriptionId().toLowerCase().replaceAll("block.thingamajigs.","") + "_right");
    }

    public void generateComponents(){
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(TItems.THINGAMAJIG),
                RecipeCategory.MISC, CookingBookCategory.BLOCKS,
                TItems.THINGAMAJIG_GLOB,0.1F,200)
                .unlockedBy(getHasName(TItems.THINGAMAJIG),this.has(TItems.THINGAMAJIG))
                .save(this.output,"thingamajig_glob_from_smelting");

        SimpleCookingRecipeBuilder.blasting(Ingredient.of(TItems.THINGAMAJIG),
                        RecipeCategory.MISC, CookingBookCategory.BLOCKS,
                        TItems.THINGAMAJIG_GLOB,0.1F,170)
                .unlockedBy(getHasName(TItems.THINGAMAJIG),this.has(TItems.THINGAMAJIG))
                .save(this.output,"thingamajig_glob_from_blasting");

        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(TItems.THINGAMAJIG),
                        RecipeCategory.MISC,
                        TItems.THINGAMAJIG_GLOB,0.1f,320)
                .unlockedBy(getHasName(TItems.THINGAMAJIG),this.has(TItems.THINGAMAJIG))
                .save(this.output,"thingamajig_glob_from_campfire_cooking");

        this.shapeless(RecipeCategory.MISC, TItems.BASE_COMPONENT, 3)
                .requires(TItems.THINGAMAJIG)
                .requires(Items.PAPER)
                .requires(Items.DYE.red())
                .requires(Items.DYE.yellow())
                .requires(Items.DYE.blue())
                .unlockedBy("has_thingy", this.has(TItems.THINGAMAJIG))
                .group("components")
                .save(this.output);

        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(TItems.SPORTS_COMPONENT),
                Ingredient.of(TItems.TECHNOLOGY_COMPONENT),
                Ingredient.of(TItems.MISC_COMPONENT),
                RecipeCategory.MISC,
                TItems.ARCADE_COMPONENT.asItem())
                .unlocks("has_thingy", this.has(TItems.TECHNOLOGY_COMPONENT))
                .save(this.output, "thingamajigs:arcade_component");

        this.shapeless(RecipeCategory.MISC, TItems.APPLIANCE_COMPONENT, 4)
                .requires(TItems.TECHNOLOGY_COMPONENT)
                .requires(TItems.HOME_COMPONENT)
                .unlockedBy("has_thingy", this.has(TItems.HOME_COMPONENT))
                .group("components")
                .save(this.output);

        this.stonecutterAny(TItems.CAR_WASH_COMPONENT.asItem(),
                Ingredient.of(TItems.MISC_COMPONENT),
                TItems.CAR_WASH_COMPONENT.asItem(), 1)
                .unlockedBy("has_thingy",this.has(TItems.MISC_COMPONENT))
                .save(this.output);

        this.stonecutterAny(TItems.HOLIDAY_COMPONENT.asItem(),
                Ingredient.of(TItems.MISC_COMPONENT),
                TItems.HOLIDAY_COMPONENT.asItem(), 1)
                .unlockedBy("has_thingy",this.has(TItems.MISC_COMPONENT))
                .save(this.output);

        this.stonecutterAny(TItems.COMPUTER_COMPONENT.asItem(),
                Ingredient.of(TItems.TECHNOLOGY_COMPONENT),
                TItems.COMPUTER_COMPONENT.asItem(), 1)
                .unlockedBy("has_thingy",this.has(TItems.TECHNOLOGY_COMPONENT))
                .save(this.output);

        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(TItems.BASE_COMPONENT),
                Ingredient.of(Items.DISPENSER),
                Ingredient.of(Items.IRON_INGOT),
                RecipeCategory.MISC,
                TItems.FACTORY_COMPONENT.asItem())
                .unlocks("has_thingy",this.has(TItems.BASE_COMPONENT))
                .save(this.output, "thingamajigs:factory_component");

        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(TItems.BASE_COMPONENT),
                this.tag(ItemTags.WOOL),
                this.tag(ItemTags.PLANKS),
                RecipeCategory.MISC,
                TItems.FURNITURE_COMPONENT.asItem())
                .unlocks("has_thingy",this.has(TItems.BASE_COMPONENT))
                .save(this.output, "thingamajigs:furniture_component");

        this.stonecutterAny(TItems.GAME_CONSOLE_COMPONENT.asItem(),
                Ingredient.of(TItems.TECHNOLOGY_COMPONENT),
                TItems.GAME_CONSOLE_COMPONENT.asItem(), 1)
                .unlockedBy("has_thingy", this.has(TItems.TECHNOLOGY_COMPONENT))
                .save(this.output);

        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(TItems.TECHNOLOGY_COMPONENT),
                Ingredient.of(TItems.SCIENCE_COMPONENT),
                Ingredient.of(Items.GOLDEN_APPLE),
                RecipeCategory.MISC,
                TItems.HEALTH_COMPONENT.asItem())
                .unlocks("has_thingy",this.has(TItems.SCIENCE_COMPONENT))
                .save(this.output, "thingamajigs:health_component");

        this.shapeless(RecipeCategory.MISC,TItems.HOME_COMPONENT,1)
                .requires(TItems.FURNITURE_COMPONENT)
                .requires(TItems.MISC_COMPONENT)
                .unlockedBy("has_thingy",this.has(TItems.FURNITURE_COMPONENT))
                .group("components").save(this.output);

        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(TItems.BASE_COMPONENT),
                Ingredient.of(Items.SCAFFOLDING),
                Ingredient.of(Items.GOLD_INGOT),
                RecipeCategory.MISC,
                TItems.INFRASTRUCTURE_COMPONENT.asItem())
                .unlocks("has_thingy",this.has(TItems.BASE_COMPONENT))
                .save(this.output, "thingamajigs:infrastructure_component");

        this.stonecutterAny(TItems.MINI_COMPONENT.asItem(),
                Ingredient.of(TItems.MISC_COMPONENT),
                TItems.MINI_COMPONENT.asItem(),1)
                .unlockedBy("has_thingy",this.has(TItems.MISC_COMPONENT))
                .save(this.output);

        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(TItems.BASE_COMPONENT),
                Ingredient.of(Items.CRAFTING_TABLE),
                Ingredient.of(TItems.THINGAMAJIG_GLOB),
                RecipeCategory.MISC,
                TItems.MISC_COMPONENT.asItem())
                .unlocks("has_thingy",this.has(TItems.BASE_COMPONENT))
                .save(this.output, "thingamajigs:misc_component");

        this.shapeless(RecipeCategory.MISC,
                TItems.PHONE_COMPONENT,1)
                .requires(TItems.INFRASTRUCTURE_COMPONENT)
                .requires(TItems.TECHNOLOGY_COMPONENT)
                .unlockedBy("has_thingy",this.has(TItems.INFRASTRUCTURE_COMPONENT))
                .group("components").save(this.output);

        this.stonecutterAny(TItems.SAFETY_COMPONENT.asItem(),
                Ingredient.of(TItems.TECHNOLOGY_COMPONENT),
                TItems.SAFETY_COMPONENT.asItem(),1)
                .unlockedBy("has_thingy",this.has(TItems.TECHNOLOGY_COMPONENT))
                .save(this.output);

        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(TItems.TECHNOLOGY_COMPONENT),
                Ingredient.of(Items.POTION),
                Ingredient.of(Items.CRAFTING_TABLE),
                RecipeCategory.MISC,
                TItems.SCIENCE_COMPONENT.asItem())
                .unlocks("has_thingy",this.has(TItems.TECHNOLOGY_COMPONENT))
                .save(this.output, "thingamajigs:science_component");

        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(TItems.BASE_COMPONENT),
                Ingredient.of(Items.BOW),
                Ingredient.of(Items.SNOWBALL),
                RecipeCategory.MISC,
                TItems.SPORTS_COMPONENT.asItem())
                .unlocks("has_thingy", this.has(TItems.BASE_COMPONENT))
                .save(this.output, "thingamajigs:sports_component");

        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(TItems.BASE_COMPONENT),
                Ingredient.of(Items.BLAST_FURNACE),
                Ingredient.of(Items.REDSTONE),
                RecipeCategory.MISC,
                TItems.TECHNOLOGY_COMPONENT.asItem())
                .unlocks("has_thingy", this.has(TItems.BASE_COMPONENT))
                .save(this.output, "thingamajigs:technology_component");

        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(TItems.MISC_COMPONENT),
                Ingredient.of(TItems.HOME_COMPONENT),
                Ingredient.of(Items.SNOWBALL),
                RecipeCategory.MISC,
                TItems.TOY_COMPONENT.asItem())
                .unlocks("has_thingy", this.has(TItems.MISC_COMPONENT))
                .save(this.output, "thingamajigs:toy_component");

        this.shapeless(RecipeCategory.MISC,
                TItems.MUSIC_COMPONENT,4)
                .requires(TItems.MISC_COMPONENT)
                .requires(Items.NOTE_BLOCK)
                .requires(Items.JUKEBOX)
                .unlockedBy("has_thingy",this.has(TItems.MISC_COMPONENT))
                .group("components").save(this.output);
    }

    public RecipeBuilder stonecutterAny(Item requiredItem, Ingredient inputItem, Item result, int amt) {
        return SingleItemRecipeBuilder.stonecutting(inputItem, RecipeCategory.MISC, result, amt).unlockedBy("has_item",has(requiredItem));
    }

    /*public RecipeBuilder glowBlockBuilder(ItemLike glowBlock, Ingredient stainedGlass, int count) {
        return this.shaped(RecipeCategory.BUILDING_BLOCKS, glowBlock, count).define('g', (ItemLike)TItems.CLEAR_BULB_ITEM.get()).define('s', stainedGlass).pattern("sss").pattern("sgs").pattern("sss");
    }*/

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

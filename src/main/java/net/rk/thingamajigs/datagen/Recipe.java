package net.rk.thingamajigs.datagen;

import com.mojang.logging.LogUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ColorCollection;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.rk.thingamajigs.Utility;
import net.rk.thingamajigs.block.TBlocks;
import net.rk.thingamajigs.block.custom.ChairBlock;
import net.rk.thingamajigs.block.custom.GlowBlock;
import net.rk.thingamajigs.block.custom.TableBlock;
import net.rk.thingamajigs.item.TItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Recipe extends RecipeProvider {
    public Recipe(HolderLookup.Provider registries, RecipeOutput output){super(registries, output);}

    @Override
    public void buildRecipes() {
        LogUtils.getLogger().debug("Thingamajigs is running as fast as it can to make recipes!");
        // rubber block set
        generateRecipes(TBlockFamilies.RUBBER_BLOCK_FAMILY, FeatureFlagSet.of(FeatureFlags.VANILLA));
        planksFromLogs(TBlocks.RUBBER_PLANKS.asItem(),Tag.Item.RUBBER_LOGS,4);
        woodFromLogs(TBlocks.RUBBER_WOOD.asItem(),TBlocks.RUBBER_LOG.asItem());
        woodFromLogs(TBlocks.STRIPPED_RUBBER_WOOD.asItem(),TBlocks.STRIPPED_RUBBER_LOG.asItem());
        shelf(TBlocks.RUBBER_SHELF.asItem(),TBlocks.STRIPPED_RUBBER_LOG.asItem());
        chestBoat(TItems.RUBBER_CHEST_BOAT.asItem(),TBlocks.RUBBER_PLANKS.asItem());
        woodenBoat(TItems.RUBBER_BOAT.asItem(),TBlocks.RUBBER_PLANKS.asItem());
        //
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
        // tools
        // todo generate customizable block tool item recipes
        // components
        this.generateComponents();
        // torches
        clearBulb(TItems.CLEAR_BULB.asItem(),Items.IRON_NUGGET);
        fullBulb(TItems.FULL_BULB.asItem(),TItems.CLEAR_BULB.asItem());
        clearBulb(TItems.CLEAR_LANTERN.asItem(),Items.IRON_INGOT);
        fullBulb(TItems.FULL_LANTERN.asItem(),TItems.CLEAR_LANTERN.asItem());
        shapeless(RecipeCategory.MISC,TItems.RED_PAPER_LANTERN.asItem())
                .requires(Items.TORCH)
                .requires(Items.DYE.red())
                .requires(Items.PAPER)
                .requires(TItems.THINGAMAJIG_GLOB)
                .unlockedBy(Utility.HAS_ITEM,has(TItems.THINGAMAJIG_GLOB))
                .save(output);
        shapeless(RecipeCategory.MISC,TItems.WHITE_PAPER_LANTERN.asItem())
                .requires(Items.TORCH)
                .requires(Items.PAPER)
                .requires(TItems.THINGAMAJIG_GLOB)
                .unlockedBy(Utility.HAS_ITEM,has(TItems.THINGAMAJIG_GLOB))
                .save(output);
        List<DeferredHolder<Block,? extends Block>> registeredBlocks = TBlocks.BLOCKS.getEntries().stream().filter(block -> block.value() instanceof GlowBlock).toList();
        List<Item> dyes = List.of(Items.DYE.white(),Items.DYE.lightGray(),Items.DYE.gray(),Items.DYE.black(),Items.DYE.brown(),Items.DYE.red(),Items.DYE.orange(),Items.DYE.yellow(),Items.DYE.lime(),Items.DYE.green(),Items.DYE.cyan(),Items.DYE.lightBlue(),Items.DYE.blue(),Items.DYE.purple(),Items.DYE.magenta(),Items.DYE.pink());
        int glowBlockIndex = 0;
        for(DeferredHolder<Block, ?> block : registeredBlocks){
            if(glowBlockIndex >= 16){
                break;
            }
            glowBlock(block.value().asItem(),TItems.CLEAR_BULB.asItem(),dyes.get(glowBlockIndex));
            glowBlockIndex++;
        }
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
        // decorations
        shapeless(RecipeCategory.MISC,TBlocks.LASER_LIGHT.asItem(),1)
                .requires(Items.DROPPER)
                .requires(Tags.Items.GLASS_BLOCKS)
                .requires(ItemTags.DYES)
                .requires(TItems.MISC_COMPONENT)
                .group("dynamic_decoration")
                .unlockedBy(Utility.HAS_ITEM,has(TItems.MISC_COMPONENT))
                .save(output);
        shapeless(RecipeCategory.MISC,TBlocks.HOSPITAL_BED.asItem(),1)
                .requires(Items.BED.cyan())
                .requires(Items.DYE.lightBlue())
                .requires(Items.DYE.white())
                .requires(TItems.HEALTH_COMPONENT)
                .group("beds")
                .unlockedBy(Utility.HAS_ITEM,has(TItems.HEALTH_COMPONENT))
                .save(output);
        shapeless(RecipeCategory.MISC,TBlocks.ELECTRIC_HOSPITAL_BED.asItem(),1)
                .requires(Items.BED.blue())
                .requires(Items.IRON_INGOT)
                .requires(Items.IRON_INGOT)
                .requires(TItems.HEALTH_COMPONENT)
                .group("beds")
                .unlockedBy(Utility.HAS_ITEM,has(TItems.HEALTH_COMPONENT))
                .save(output);
        shapeless(RecipeCategory.MISC,TBlocks.CEILING_FAN.asItem(),1)
                .requires(Items.IRON_INGOT)
                .requires(Items.IRON_INGOT)
                .requires(TItems.HOME_COMPONENT)
                .requires(TItems.APPLIANCE_COMPONENT)
                .unlockedBy(Utility.HAS_ITEM,has(TItems.HOME_COMPONENT))
                .group("dynamic_decoration")
                .save(output);
        shapeless(RecipeCategory.MISC,TBlocks.TUBE_MAN_DECO.asItem(),1)
                .requires(Items.IRON_BARS)
                .requires(Items.HEAVY_WEIGHTED_PRESSURE_PLATE)
                .requires(ItemTags.DYES)
                .requires(ItemTags.WOOL)
                .requires(TItems.MISC_COMPONENT)
                .unlockedBy(Utility.HAS_ITEM,has(TItems.MISC_COMPONENT))
                .group("dynamic_decoration")
                .save(output);
        shapeless(RecipeCategory.MISC,TBlocks.HOLIDAY_WREATH.asItem(),4)
                .requires(Items.SWEET_BERRIES)
                .requires(ItemTags.LEAVES)
                .requires(TItems.HOLIDAY_COMPONENT)
                .unlockedBy(Utility.HAS_ITEM,has(TItems.HOLIDAY_COMPONENT))
                .group("wreathes")
                .save(output);
        shapeless(RecipeCategory.MISC,TBlocks.FALL_WREATH.asItem(),1)
                .requires(Items.SWEET_BERRIES)
                .requires(Items.DYE.red())
                .requires(Items.DYE.orange())
                .requires(Items.DYE.yellow())
                .requires(ItemTags.LEAVES)
                .requires(TItems.HOLIDAY_COMPONENT)
                .unlockedBy(Utility.HAS_ITEM,has(TItems.HOLIDAY_COMPONENT))
                .group("wreathes")
                .save(output);
        shaped(RecipeCategory.MISC,TBlocks.CUSTOMIZABLE_COPYING_DECO.asItem(),1)
                .define('x',TItems.THINGAMAJIG_GLOB)
                .define('a',TItems.MISC_COMPONENT)
                .define('i',TBlocks.NOT_QUITE.asItem())
                .pattern("ixi")
                .pattern("xax")
                .pattern("ixi")
                .unlockedBy(Utility.HAS_ITEM,has(TBlocks.NOT_QUITE.asItem()))
                .group("customizable_decoration")
                .save(output);
        shapeless(RecipeCategory.MISC,TBlocks.OLD_LEGENDARY_COMPUTER.asItem(),1)
                .requires(TItems.COMPUTER_COMPONENT)
                .requires(Items.REDSTONE)
                .requires(TItems.MISC_COMPONENT)
                .unlockedBy(Utility.HAS_ITEM,has(TItems.COMPUTER_COMPONENT))
                .group("computers")
                .save(output);


    }

    public void glowBlock(Item outputItem, Item glowingItem, Item dyeColor){
        shaped(RecipeCategory.MISC,outputItem,1)
                .define('g',glowingItem)
                .define('d',dyeColor)
                .define('l',Items.GLASS_PANE)
                .pattern("ldl")
                .pattern("dgd")
                .pattern("ldl")
                .group("glow_blocks")
                .unlockedBy(Utility.HAS_ITEM,has(glowingItem))
                .save(output);
    }

    public void fullBulb(Item bulbOutputItem, Item inputBulb){
        shaped(RecipeCategory.MISC,bulbOutputItem,4)
                .define('d',Items.DYE.yellow())
                .define('b', inputBulb)
                .pattern(" d ")
                .pattern("dbd")
                .pattern(" d ")
                .group("light_sources")
                .unlockedBy(Utility.HAS_ITEM,has(inputBulb))
                .save(output);
    }

    public void clearBulb(Item bulbOutputItem, Item specialIngredient){
        shaped(RecipeCategory.MISC,bulbOutputItem,4)
                .define('g', Tags.Items.GLASS_PANES_COLORLESS)
                .define('t', TItems.THINGAMAJIG_GLOB)
                .define('s', Tags.Items.DUSTS_GLOWSTONE)
                .define('l', specialIngredient)
                .pattern("gtg")
                .pattern("gsg")
                .pattern("lll")
                .group("light_sources")
                .unlockedBy(Utility.HAS_ITEM,has(Tags.Items.DUSTS_GLOWSTONE))
                .save(output);
    }

    public void table(Item slabTableTopMaterial, Item allAndLegMaterial, Item itemOutput){
        shaped(RecipeCategory.MISC,itemOutput,2)
                .define('s',slabTableTopMaterial)
                .define('l',allAndLegMaterial)
                .define('t',TItems.THINGAMAJIG)
                .pattern("sts")
                .pattern("l l")
                .pattern("l l")
                .group("tables")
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
                .group("chairs")
                .unlockedBy(Utility.HAS_ITEM,has(material))
                .save(output,itemOutput.getDescriptionId().toLowerCase().replaceAll("block.thingamajigs.","") + "_left");
        shaped(RecipeCategory.MISC,itemOutput,2)
                .define('l',legs)
                .define('m',material)
                .define('t',TItems.THINGAMAJIG)
                .pattern("  m")
                .pattern("mtm")
                .pattern("l l")
                .group("chairs")
                .unlockedBy(Utility.HAS_ITEM,has(material))
                .save(output,itemOutput.getDescriptionId().toLowerCase().replaceAll("block.thingamajigs.","") + "_right");
    }

    public void generateComponents(){
        // thingamajig glob
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(TItems.THINGAMAJIG),
                RecipeCategory.MISC, CookingBookCategory.BLOCKS,
                TItems.THINGAMAJIG_GLOB,0.1F,200)
                .unlockedBy(getHasName(TItems.THINGAMAJIG),this.has(TItems.THINGAMAJIG))
                .save(this.output,"thingamajig_glob_from_smelting");

        SimpleCookingRecipeBuilder.blasting(Ingredient.of(TItems.THINGAMAJIG),
                        RecipeCategory.MISC, CookingBookCategory.MISC,
                        TItems.THINGAMAJIG_GLOB,0.1F,170)
                .unlockedBy(getHasName(TItems.THINGAMAJIG),this.has(TItems.THINGAMAJIG))
                .save(this.output,"thingamajig_glob_from_blasting");

        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(TItems.THINGAMAJIG),
                        RecipeCategory.MISC,
                        TItems.THINGAMAJIG_GLOB,0.1f,320)
                .unlockedBy(getHasName(TItems.THINGAMAJIG),this.has(TItems.THINGAMAJIG))
                .save(this.output,"thingamajig_glob_from_campfire_cooking");
        // rubber
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(TItems.TREE_RESIN),
                        RecipeCategory.MISC, CookingBookCategory.MISC,
                        TItems.RUBBER,0.1F,400)
                .unlockedBy(getHasName(TItems.TREE_RESIN),this.has(TItems.TREE_RESIN))
                .save(this.output,"rubber_from_smelting");

        SimpleCookingRecipeBuilder.blasting(Ingredient.of(TItems.TREE_RESIN),
                        RecipeCategory.MISC, CookingBookCategory.MISC,
                        TItems.RUBBER,0.1F,300)
                .unlockedBy(getHasName(TItems.TREE_RESIN),this.has(TItems.TREE_RESIN))
                .save(this.output,"rubber_from_blasting");

        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(TItems.TREE_RESIN),
                        RecipeCategory.MISC,
                        TItems.RUBBER,0.1f,500)
                .unlockedBy(getHasName(TItems.TREE_RESIN),this.has(TItems.TREE_RESIN))
                .save(this.output,"rubber_from_campfire_cooking");
        this.shapeless(RecipeCategory.MISC, TItems.RUBBER, 1)
                .requires(Tag.Item.RESIN_INGREDIENTS)
                .requires(Items.BLAZE_POWDER)
                .unlockedBy("has_thingy", this.has(Items.BLAZE_POWDER))
                .group("crafting_ingredients")
                .save(this.output,"rubber_from_blazing_resins");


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

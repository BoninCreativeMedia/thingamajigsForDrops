package net.rk.thingamajigs.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.client.model.generators.blockstate.CustomBlockStateModelBuilder;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.TBlocks;
import net.rk.thingamajigs.item.TItems;

import java.util.Optional;
import java.util.stream.Stream;

import static net.minecraft.client.data.models.BlockModelGenerators.*;

public class Models extends ModelProvider {
    private static BlockModelGenerators blocks;
    private static ItemModelGenerators items;

    public Models(PackOutput output) {
        super(output, Thingamajigs.MODID);
    }

    public static TextureSlot CHAIR_TEXTURE = TextureSlot.create("chair");
    public static TextureSlot SEAT_TEXTURE = TextureSlot.create("seat");
    public static TextureSlot PARTICLE = TextureSlot.create("particle");

    public static ModelTemplate CHAIR = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:bases/base_chair")),
            Optional.empty(),
            CHAIR_TEXTURE,
            SEAT_TEXTURE
    );

    public static void createChair(Block blockToMakeModelFor, Block blockToUseAsSeatTexture, Block blockToUseAsChairTextureAndParticle){
        CHAIR.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(PARTICLE,TextureMapping.getBlockTexture(blockToUseAsChairTextureAndParticle))
                        .put(CHAIR_TEXTURE,TextureMapping.getBlockTexture(blockToUseAsChairTextureAndParticle))
                        .put(SEAT_TEXTURE,TextureMapping.getBlockTexture(blockToUseAsSeatTexture)),
                blocks.modelOutput);

        MultiVariant standardChair = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(blockToMakeModelFor));

        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,standardChair).with(ROTATION_HORIZONTAL_FACING));
    }

    public static void createChairCustomSeatAndChairTexture(Block blockToMakeModelFor, String seatTexture, String chairTextureAndParticle){
        CHAIR.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(PARTICLE,new Material(Identifier.parse(chairTextureAndParticle)))
                        .put(CHAIR_TEXTURE,new Material(Identifier.parse(chairTextureAndParticle)))
                        .put(SEAT_TEXTURE,new Material(Identifier.parse(seatTexture))),
                blocks.modelOutput);

        MultiVariant standardChair = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(blockToMakeModelFor));

        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,standardChair).with(ROTATION_HORIZONTAL_FACING));
    }

    public static void createChairCustomChairTexture(Block blockToMakeModelFor, Block blockForSeatTexture, String chairTextureAndParticle){
        CHAIR.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(PARTICLE,new Material(Identifier.parse(chairTextureAndParticle)))
                        .put(CHAIR_TEXTURE,new Material(Identifier.parse(chairTextureAndParticle)))
                        .put(SEAT_TEXTURE,TextureMapping.getBlockTexture(blockForSeatTexture)),
                blocks.modelOutput);

        MultiVariant standardChair = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(blockToMakeModelFor));

        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,standardChair).with(ROTATION_HORIZONTAL_FACING));
    }

    public static void createChairCustomChairTextureFromSide(Block blockToMakeModelFor, Block blockForSeatTexture, Block blockForChairTextures){
        CHAIR.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(PARTICLE,new Material(BuiltInRegistries.BLOCK.getKey(blockForChairTextures).withPrefix("block/").withSuffix("_side")))
                        .put(CHAIR_TEXTURE,new Material(BuiltInRegistries.BLOCK.getKey(blockForChairTextures).withPrefix("block/").withSuffix("_side")))
                        .put(SEAT_TEXTURE,TextureMapping.getBlockTexture(blockForSeatTexture)),
                blocks.modelOutput);

        MultiVariant standardChair = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(blockToMakeModelFor));

        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,standardChair).with(ROTATION_HORIZONTAL_FACING));
    }

    // the first block is the block to make a model for, the second uses the bottom texture if existent, and the third is uses the side texture if existent
    public static void createChairCustomChairTextureFromSideAndBottom(Block blockToMakeModelFor, Block blockForSeatTexture, Block blockForChairTextures){
        CHAIR.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(PARTICLE,new Material(BuiltInRegistries.BLOCK.getKey(blockForChairTextures).withPrefix("block/").withSuffix("_side")))
                        .put(CHAIR_TEXTURE,new Material(BuiltInRegistries.BLOCK.getKey(blockForChairTextures).withPrefix("block/").withSuffix("_side")))
                        .put(SEAT_TEXTURE,new Material(BuiltInRegistries.BLOCK.getKey(blockForSeatTexture).withPrefix("block/").withSuffix("_bottom"))),
                blocks.modelOutput);

        MultiVariant standardChair = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(blockToMakeModelFor));

        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,standardChair).with(ROTATION_HORIZONTAL_FACING));
    }

    @Override
    public void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        this.blocks = blockModels;
        this.items = itemModels;
        // blocks
        blockModels.createTrivialCube(TBlocks.NOT_QUITE.get());
        createChair(TBlocks.STONE_CHAIR.get(),Blocks.COBBLESTONE,Blocks.STONE);
        createChair(TBlocks.GOLD_CHAIR.get(),Blocks.GOLD_BLOCK,Blocks.GOLD_BLOCK);
        createChairCustomChairTextureFromSideAndBottom(TBlocks.QUARTZ_CHAIR.get(),Blocks.QUARTZ_BLOCK,Blocks.QUARTZ_PILLAR);
        createChair(TBlocks.NETHER_BRICK_CHAIR.get(),Blocks.CHISELED_NETHER_BRICKS,Blocks.NETHER_BRICKS);
        createChair(TBlocks.PRISMARINE_CHAIR.get(),Blocks.PRISMARINE,Blocks.PRISMARINE_BRICKS);
        createChairCustomChairTextureFromSide(TBlocks.PURPUR_CHAIR.get(),Blocks.PURPUR_BLOCK,Blocks.PURPUR_PILLAR);
        createChairCustomChairTextureFromSide(TBlocks.SCULK_CHAIR.get(),Blocks.SCULK,Blocks.SCULK_CATALYST);
        createChairCustomChairTexture(TBlocks.POOP_CHAIR.get(),Blocks.DYED_TERRACOTTA.brown(),"thingamajigs:block/poop_block");
        createChair(TBlocks.DIAMOND_CHAIR.get(),Blocks.DIAMOND_BLOCK,Blocks.DIAMOND_BLOCK);
        createChair(TBlocks.IRON_CHAIR.get(),Blocks.IRON_BLOCK,Blocks.IRON_BLOCK);
        blockModels.blockStateOutput.accept(createSimpleBlock(TBlocks.CUSTOMIZABLE_COPYING_DECO.get(),
                plainVariant(Identifier.parse("thingamajigs:block/customizable_copying_deco"))));
        // generic items
        itemModels.generateFlatItem(TItems.THINGAMAJIG.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.THINGAMAJIG_GLOB.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.TREE_RESIN.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.CUSTOMIZATION_TOOL.get(),ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(TItems.RANDOMIZE_AND_RESET_TOOL.get(),ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(TItems.RENDERING_TOOL.get(),ModelTemplates.FLAT_HANDHELD_ITEM);
        // furniture components
        itemModels.generateFlatItem(TItems.BASE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.CAR_WASH_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.COMPUTER_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.ARCADE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.APPLIANCE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.FACTORY_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.FURNITURE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.GAME_CONSOLE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.HEALTH_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.MINI_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.INFRASTRUCTURE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.MISC_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.HOME_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.HOLIDAY_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.MUSIC_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.PHONE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.SAFETY_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.SCIENCE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.SPORTS_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.TECHNOLOGY_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.TOY_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return TBlocks.BLOCKS.getEntries().stream().filter(x -> !x.is(TBlocks.CUSTOMIZABLE_COPYING_DECO));
    }

    @Override
    protected Stream<? extends Holder<Item>> getKnownItems() {
        return TItems.ITEMS.getEntries().stream().filter(x -> !x.is(TBlocks.CUSTOMIZABLE_COPYING_DECO.get().asItem().builtInRegistryHolder()));
    }
}

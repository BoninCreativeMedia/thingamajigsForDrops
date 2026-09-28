package net.rk.thingamajigs.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.TBlock;
import net.rk.thingamajigs.item.TItem;

import java.util.Optional;

import static net.minecraft.client.data.models.BlockModelGenerators.ROTATION_HORIZONTAL_FACING;

public class Models extends ModelProvider {
    private static BlockModelGenerators blocks;
    private static ItemModelGenerators items;

    public Models(PackOutput output) {
        super(output, Thingamajigs.MODID);
    }

    public static TextureSlot CHAIR_TEXTURE = TextureSlot.create("chair");
    public static TextureSlot SEAT_TEXTURE = TextureSlot.create("seat");

    public static ModelTemplate CHAIR = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:bases/base_chair")),
            Optional.empty(),
            CHAIR_TEXTURE,
            SEAT_TEXTURE
    );

    public static void createChair(Block blockToMakeModelFor, Block blockToUseAsSeatTexture, Block blockToUseAsChairTextureAndParticle){
        CHAIR.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(TextureSlot.PARTICLE,TextureMapping.getBlockTexture(blockToUseAsChairTextureAndParticle))
                        .put(CHAIR_TEXTURE,TextureMapping.getBlockTexture(blockToUseAsChairTextureAndParticle))
                        .put(SEAT_TEXTURE,TextureMapping.getBlockTexture(blockToUseAsSeatTexture)),
                blocks.modelOutput);

        MultiVariant standardChair = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(blockToMakeModelFor));

        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,standardChair).with(ROTATION_HORIZONTAL_FACING));
    }

    public static void createChairCustomSeatAndChairTexture(Block blockToMakeModelFor, String seatTexture, String chairTextureAndParticle){
        CHAIR.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(TextureSlot.PARTICLE,new Material(Identifier.parse(chairTextureAndParticle)))
                        .put(CHAIR_TEXTURE,new Material(Identifier.parse(chairTextureAndParticle)))
                        .put(SEAT_TEXTURE,new Material(Identifier.parse(seatTexture))),
                blocks.modelOutput);

        MultiVariant standardChair = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(blockToMakeModelFor));

        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,standardChair).with(ROTATION_HORIZONTAL_FACING));
    }

    public static void createChairCustomChairTexture(Block blockToMakeModelFor, Block blockForSeatTexture, String chairTextureAndParticle){
        CHAIR.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(TextureSlot.PARTICLE,new Material(Identifier.parse(chairTextureAndParticle)))
                        .put(CHAIR_TEXTURE,new Material(Identifier.parse(chairTextureAndParticle)))
                        .put(SEAT_TEXTURE,TextureMapping.getBlockTexture(blockForSeatTexture)),
                blocks.modelOutput);

        MultiVariant standardChair = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(blockToMakeModelFor));

        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,standardChair).with(ROTATION_HORIZONTAL_FACING));
    }

    @Override
    public void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        this.blocks = blockModels;
        this.items = itemModels;
        // blocks
        blockModels.createTrivialCube(TBlock.NOT_QUITE.get());
        createChair(TBlock.STONE_CHAIR.get(),Blocks.COBBLESTONE,Blocks.STONE);
        createChair(TBlock.GOLD_CHAIR.get(),Blocks.GOLD_BLOCK,Blocks.GOLD_BLOCK);
        createChair(TBlock.QUARTZ_CHAIR.get(),Blocks.QUARTZ_BLOCK,Blocks.QUARTZ_PILLAR);
        createChair(TBlock.NETHER_BRICK_CHAIR.get(),Blocks.CHISELED_NETHER_BRICKS,Blocks.NETHER_BRICKS);
        createChair(TBlock.PRISMARINE_CHAIR.get(),Blocks.PRISMARINE,Blocks.PRISMARINE_BRICKS);
        createChair(TBlock.PURPUR_CHAIR.get(),Blocks.PURPUR_BLOCK,Blocks.PURPUR_PILLAR);
        createChair(TBlock.SCULK_CHAIR.get(),Blocks.SCULK,Blocks.SCULK_CATALYST);
        createChairCustomChairTexture(TBlock.POOP_CHAIR.get(),Blocks.DYED_TERRACOTTA.brown(),"thingamajigs:block/poop_block");
        // generic items
        itemModels.generateFlatItem(TItem.THINGAMAJIG.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.TREE_RESIN.get(),ModelTemplates.FLAT_ITEM);
        // furniture components
        itemModels.generateFlatItem(TItem.BASE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.CAR_WASH_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.COMPUTER_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.ARCADE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.APPLIANCE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.FACTORY_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.FURNITURE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.GAME_CONSOLE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.HEALTH_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.MINI_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.INFRASTRUCTURE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.MISC_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.HOME_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.HOLIDAY_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.MUSIC_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.PHONE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.SAFETY_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.SCIENCE_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.SPORTS_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.TECHNOLOGY_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItem.TOY_COMPONENT.get(),ModelTemplates.FLAT_ITEM);
    }
}

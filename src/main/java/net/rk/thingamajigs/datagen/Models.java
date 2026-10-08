package net.rk.thingamajigs.datagen;

import com.mojang.math.Transformation;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.TBlocks;
import net.rk.thingamajigs.block.custom.GlowBlock;
import net.rk.thingamajigs.block.custom.LaneBlock;
import net.rk.thingamajigs.block.custom.TableBlock;
import net.rk.thingamajigs.block.custom.ThingamajigsDecorativeBlock;
import net.rk.thingamajigs.item.TItems;
import org.joml.Vector3f;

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
    public static TextureSlot TABLETOP = TextureSlot.create("tabletop");
    public static TextureSlot LEG = TextureSlot.create("leg");
    public static TextureSlot PARTICLE = TextureSlot.create("particle");
    public static TextureSlot ALL = TextureSlot.create("all");
    public static TextureSlot TORCH = TextureSlot.create("torch");
    public static TextureSlot TUBE_MAN = TextureSlot.create("tube_man");
    public static TextureSlot TUBE_MAN_SIDE = TextureSlot.create("tube_man_side");
    public static TextureSlot BASE = TextureSlot.create("base");
    public static TextureSlot SIDE = TextureSlot.create("side");
    public static TextureSlot METAL = TextureSlot.create("metal");
    public static TextureSlot LANE = TextureSlot.create("lane");

    public static ModelTemplate LANE_BLOCK = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:bases/base_lane")),
            Optional.empty(),
            LANE,
            SIDE
    );

    public static ModelTemplate STANDING_TORCH = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:bases/base_standing_torch")),
            Optional.empty(),
            TORCH,
            PARTICLE
    );

    public static ModelTemplate WALL_TORCH = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:bases/base_wall_torch")),
            Optional.empty(),
            TORCH,
            PARTICLE
    );

    public static ModelTemplate CHAIR = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:bases/base_chair")),
            Optional.empty(),
            CHAIR_TEXTURE,
            SEAT_TEXTURE
    );

    public static ModelTemplate TABLE = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:bases/base_table")),
            Optional.empty(),
            TABLETOP,
            LEG
    );
    public static ModelTemplate TABLE_CORNER = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:bases/base_table_corner")),
            Optional.empty(),
            TABLETOP,
            LEG
    );
    public static ModelTemplate TABLE_EDGE = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:bases/base_table_edge")),
            Optional.empty(),
            TABLETOP,
            LEG
    );
    public static ModelTemplate TABLE_MIDDLE = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:bases/base_table_middle")),
            Optional.empty(),
            TABLETOP,
            LEG
    );
    public static ModelTemplate GLOW_BLOCK = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:bases/base_glow_block")),
            Optional.empty(),
            PARTICLE,
            ALL
    );
    public static ModelTemplate TUBE_MAN_BASE_COMPRESSED = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:standalone/tube_man_components/tube_man_base_compressed")),
            Optional.empty(),
            METAL,
            TUBE_MAN,
            TUBE_MAN_SIDE,
            PARTICLE
    );
    public static ModelTemplate TUBE_MAN_BASE = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:standalone/tube_man_components/tube_man_base")),
            Optional.empty(),
            PARTICLE,
            BASE
    );
    public static ModelTemplate TUBE_MAN_BODY_SECTION = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:standalone/tube_man_components/tube_man_body_section")),
            Optional.empty(),
            PARTICLE,
            ALL
    );
    public static ModelTemplate TUBE_MAN_HEAD_SECTION = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:standalone/tube_man_components/tube_man_head_section")),
            Optional.empty(),
            PARTICLE,
            TUBE_MAN,
            SIDE
    );
    public static ModelTemplate TUBE_MAN_DECO = new ModelTemplate(
            Optional.of(Identifier.parse("thingamajigs:standalone/tube_man_components/tube_man_deco")),
            Optional.empty(),
            PARTICLE
    );

    public static ModelTemplate VERTICAL_ALL_SIDES = new ModelTemplate(
            Optional.of(Identifier.withDefaultNamespace("block/orientable_vertical")),
            Optional.empty(),
            TextureSlot.FRONT,
            SIDE
    );

    public static ModelTemplate HORIZONTAL_FRONT_TOP_ALL_SIDES = new ModelTemplate(
            Optional.of(Identifier.withDefaultNamespace("block/orientable")),
            Optional.empty(),
            TextureSlot.FRONT,
            SIDE,
            TextureSlot.TOP
    );

    public static Material getBlockTextureWithCustomPrefixBelowBlock(Block block, String customPrefixBelowBlock) {
        Identifier id = BuiltInRegistries.BLOCK.getKey(block);
        return new Material(id.withPrefix("block/" + customPrefixBelowBlock));
    }

    public static void createTubeMan(DyeColor color){
        Identifier dyedTubeManLocation = Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"standalone/tube_man_components/" + color.getName() + "_tube_man");
        TUBE_MAN_DECO.create(dyedTubeManLocation.withSuffix("_deco"),
                new TextureMapping()
                        .put(PARTICLE, new Material(dyedTubeManLocation
                                .withPrefix("block/aios/tube_man/").withSuffix("_side"))),
                blocks.modelOutput);
        TUBE_MAN_BODY_SECTION.create(dyedTubeManLocation.withSuffix("_body_section"),
                new TextureMapping()
                        .put(PARTICLE, new Material(dyedTubeManLocation
                                .withPrefix("block/aios/tube_man/").withSuffix("_side")))
                        .put(ALL, new Material(dyedTubeManLocation
                                .withPrefix("block/aios/tube_man/"))),
                blocks.modelOutput);
        TUBE_MAN_HEAD_SECTION.create(dyedTubeManLocation.withSuffix("_head_section"),
                new TextureMapping()
                        .put(PARTICLE, new Material(dyedTubeManLocation
                                .withPrefix("block/aios/tube_man/").withSuffix("_side")))
                        .put(SIDE, new Material(dyedTubeManLocation
                                .withPrefix("block/aios/tube_man/").withSuffix("_side")))
                        .put(TUBE_MAN, new Material(dyedTubeManLocation
                                .withPrefix("block/aios/tube_man/"))),
                blocks.modelOutput);
        TUBE_MAN_BASE_COMPRESSED.create(dyedTubeManLocation.withSuffix("_base_compressed"),
                new TextureMapping()
                        .put(METAL,new Material(dyedTubeManLocation
                                .withPrefix("block/aios/tube_man/").withSuffix("_side")))
                        .put(PARTICLE,new Material(dyedTubeManLocation
                                .withPrefix("block/aios/tube_man/").withSuffix("_side")))
                        .put(TUBE_MAN,new Material(dyedTubeManLocation
                                .withPrefix("block/aios/tube_man/")))
                        .put(TUBE_MAN_SIDE,new Material(dyedTubeManLocation
                                .withPrefix("block/aios/tube_man/").withSuffix("_side"))),
                blocks.modelOutput);
    }

    public static void createTubeManBase(Block tubeManBlock){
        ItemModel.Unbaked unbakedFromBlock = ItemModelUtils.plainModel(Identifier.parse("thingamajigs:standalone/tube_man_components/tube_man_base_compressed"));
        // generate the basic block model for the tube man
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(tubeManBlock,
                variant(plainModel(Identifier.parse("thingamajigs:standalone/tube_man_components/tube_man_deco")))));
        // generate the base client item for the tube man item model
        items.itemModelOutput.accept(tubeManBlock.asItem(),unbakedFromBlock);
    }

    public static void createFlatTorch(Block standingBlockToMakeModelFor, Block wallBlockToMakeModelFor, Item flatItemForBlocks){
        // make a model from the amazing standing torch template
        STANDING_TORCH.create(standingBlockToMakeModelFor,
                new TextureMapping()
                        .put(TORCH,getBlockTextureWithCustomPrefixBelowBlock(standingBlockToMakeModelFor,"torches/"))
                        .put(PARTICLE,getBlockTextureWithCustomPrefixBelowBlock(standingBlockToMakeModelFor,"torches/")),
                blocks.modelOutput);
        // make a model from the amazing wall torch template
        WALL_TORCH.create(wallBlockToMakeModelFor,
                new TextureMapping()
                        .put(TORCH,getBlockTextureWithCustomPrefixBelowBlock(standingBlockToMakeModelFor,"torches/"))
                        .put(PARTICLE,getBlockTextureWithCustomPrefixBelowBlock(standingBlockToMakeModelFor,"torches/")),
                blocks.modelOutput);
        // standing torches don't need to have multiple variants
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(standingBlockToMakeModelFor,
                variant(plainModel(ModelLocationUtils.getModelLocation(standingBlockToMakeModelFor)))));
        // wall torches are placed in four directions, so for each direction rotate the base model
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(wallBlockToMakeModelFor)
                .with(PropertyDispatch.initial(
                        WallTorchBlock.FACING
                )
                        .select(Direction.NORTH,
                                variant(plainModel(ModelLocationUtils.getModelLocation(wallBlockToMakeModelFor))
                                        ))
                        .select(Direction.SOUTH,
                                variant(plainModel(ModelLocationUtils.getModelLocation(wallBlockToMakeModelFor))
                                        .with(Y_ROT_180)))
                        .select(Direction.EAST,
                                variant(plainModel(ModelLocationUtils.getModelLocation(wallBlockToMakeModelFor))
                                        .with(Y_ROT_90)))
                        .select(Direction.WEST,
                                variant(plainModel(ModelLocationUtils.getModelLocation(wallBlockToMakeModelFor))
                                        .with(Y_ROT_270)))
                ));
        // make the item form of the torchlike that will place the two types of blocks
        items.createFlatItemModel(flatItemForBlocks,ModelTemplates.FLAT_HANDHELD_ITEM);
    }

    public static void createGlowBlock(Block blockToMakeModelFor){
        GLOW_BLOCK.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(PARTICLE,TextureMapping.getBlockTexture(blockToMakeModelFor))
                        .put(ALL,TextureMapping.getBlockTexture(blockToMakeModelFor)),
                blocks.modelOutput);
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,
                variant(plainModel(ModelLocationUtils.getModelLocation(blockToMakeModelFor)))));
    }

    public static void createTable(Block blockToMakeModelFor, Block blockToUseAsTableTop, Block blockToUseAsTableLegs){
        Identifier modelLocationBase = BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor);
        TABLE.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(PARTICLE,TextureMapping.getBlockTexture(blockToUseAsTableTop))
                        .put(TABLETOP,TextureMapping.getBlockTexture(blockToUseAsTableTop))
                        .put(LEG,TextureMapping.getBlockTexture(blockToUseAsTableLegs)),
                blocks.modelOutput);
        TABLE_CORNER.createWithOverride(blockToMakeModelFor,"_corner",
                new TextureMapping()
                        .put(PARTICLE,TextureMapping.getBlockTexture(blockToUseAsTableTop))
                        .put(TABLETOP,TextureMapping.getBlockTexture(blockToUseAsTableTop))
                        .put(LEG,TextureMapping.getBlockTexture(blockToUseAsTableLegs)),
                blocks.modelOutput);
        TABLE_EDGE.createWithOverride(blockToMakeModelFor,"_edge",
                new TextureMapping()
                        .put(PARTICLE,TextureMapping.getBlockTexture(blockToUseAsTableTop))
                        .put(TABLETOP,TextureMapping.getBlockTexture(blockToUseAsTableTop))
                        .put(LEG,TextureMapping.getBlockTexture(blockToUseAsTableLegs)),
                blocks.modelOutput);
        TABLE_MIDDLE.createWithOverride(blockToMakeModelFor,"_middle",
                new TextureMapping()
                        .put(PARTICLE,TextureMapping.getBlockTexture(blockToUseAsTableTop))
                        .put(TABLETOP,TextureMapping.getBlockTexture(blockToUseAsTableTop))
                        .put(LEG,TextureMapping.getBlockTexture(blockToUseAsTableLegs)),
                blocks.modelOutput);

        // all the table block states possible and the associated models, accounting for rotation to match an opposing block
        blocks.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(blockToMakeModelFor)
                        .with(
                                PropertyDispatch.initial(
                                        // all block states this generator will account for
                                        TableBlock.NORTH,TableBlock.SOUTH,TableBlock.EAST,TableBlock.WEST)
                                        .select(false,false,false,false,
                                                variant(plainModel(ModelLocationUtils.getModelLocation(blockToMakeModelFor))
                                                        .withUvLock(true)))
                                        // facing towards pieces
                                        // north facing towards (opposing table would be south)
                                        .select(true,false,false,false,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_edge")).with(Y_ROT_270).withUvLock(true)))
                                        // south facing towards (opposing table would be north)
                                        .select(false,true,false,false,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_edge")).with(Y_ROT_90).withUvLock(true)))
                                        // east facing towards (opposing table would be west)
                                        .select(false,false,true,false,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_edge")).withUvLock(true)))
                                        // west facing towards (opposing table would be east)
                                        .select(false,false,false,true,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_edge")).with(Y_ROT_180).withUvLock(true)))
                                        // corner pieces
                                        // northeast corner
                                        .select(true,false,true,false,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_corner")).with(Y_ROT_270).withUvLock(true)))
                                        // southeast corner
                                        .select(false,true,true,false,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_corner")).withUvLock(true)))
                                        // southwest corner
                                        .select(false,true,false,true,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_corner")).with(Y_ROT_90).withUvLock(true)))
                                        // northwest corner
                                        .select(true,false,false,true,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_corner")).with(Y_ROT_180).withUvLock(true)))
                                        // middle pieces
                                        // nse
                                        .select(true,true,true,false,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_middle")).withUvLock(true)))
                                        // esw
                                        .select(false,true,true,true,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_middle")).withUvLock(true)))
                                        // nsw
                                        .select(true,true,false,true,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_middle")).withUvLock(true)))
                                        // new (it's not new, rather north, east and west, respectively)
                                        .select(true,false,true,true,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_middle")).withUvLock(true)))
                                        // nsew
                                        .select(true,true,true,true,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_middle")).withUvLock(true)))
                                        // north-south
                                        .select(true,true,false,false,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_middle")).withUvLock(true)))
                                        // east-west
                                        .select(false,false,true,true,
                                                variant(plainModel(Identifier.parse(
                                                        BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getNamespace() +
                                                                ":block/" +
                                                                BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath() +
                                                                "_middle")).withUvLock(true)))
        ));
    }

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

    public static void createRotatedDecoration(Block decoration){
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(decoration)
                .with(PropertyDispatch.initial(
                        ThingamajigsDecorativeBlock.FACING
                )
                        .select(Direction.NORTH,variant(plainModel(ModelLocationUtils.getModelLocation(decoration)).withUvLock(false)))
                        .select(Direction.SOUTH,variant(plainModel(ModelLocationUtils.getModelLocation(decoration)).withUvLock(false).with(Y_ROT_180)))
                        .select(Direction.EAST,variant(plainModel(ModelLocationUtils.getModelLocation(decoration)).withUvLock(false).with(Y_ROT_90)))
                        .select(Direction.WEST,variant(plainModel(ModelLocationUtils.getModelLocation(decoration)).withUvLock(false).with(Y_ROT_270)))
                ));
    }

    public static BlockModelDefinitionGenerator createHospitalBed(Block block, Identifier headBedModel, Identifier feetBedModel) {
        Identifier hospitalBedHeadModel = headBedModel;
        Identifier hospitalBedFeetModel = feetBedModel;
        MultiVariant headVariant = variant(plainModel(hospitalBedHeadModel));
        MultiVariant feetVariant = variant(plainModel(hospitalBedFeetModel));
        // the offset for the foot bed piece
        Transformation footTransformation = new Transformation(new Vector3f(0.0F, 0.0F, 1.0F), null, null, null);
        // beds use two pieces to create one seamless item model
        ItemModel.Unbaked itemModelHead = ItemModelUtils.plainModel(hospitalBedFeetModel);
        ItemModel.Unbaked itemModelFoot = ItemModelUtils.plainModel(hospitalBedHeadModel, footTransformation);
        // generate the client item
        items.itemModelOutput.accept(block.asItem(), ItemModelUtils.composite(itemModelFoot, itemModelHead)); // reversed
        // return the bed variants for the blockstate definition file
        return MultiVariantGenerator.dispatch(block)
                .with(
                        PropertyDispatch.initial(BlockStateProperties.HORIZONTAL_FACING, BlockStateProperties.BED_PART)
                                // reversed from normal bed as model was set up as such
                                .select(Direction.NORTH, BedPart.HEAD, headVariant.with(Y_ROT_180))
                                .select(Direction.SOUTH, BedPart.HEAD, headVariant)
                                .select(Direction.EAST, BedPart.HEAD, headVariant.with(Y_ROT_270))
                                .select(Direction.WEST, BedPart.HEAD, headVariant.with(Y_ROT_90))
                                .select(Direction.NORTH, BedPart.FOOT, feetVariant.with(Y_ROT_180))
                                .select(Direction.SOUTH, BedPart.FOOT, feetVariant)
                                .select(Direction.EAST, BedPart.FOOT, feetVariant.with(Y_ROT_270))
                                .select(Direction.WEST, BedPart.FOOT, feetVariant.with(Y_ROT_90))
                );
    }

    public static void createSign(Block baseBlock, Block sign, Block wallSign){
        TextureMapping mapping = new TextureMapping()
                .put(TextureSlot.ALL, TextureMapping.getBlockTexture(sign))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(baseBlock));
        MultiVariant standingRot0 = BlockModelGenerators.plainVariant(
                ModelTemplates.SIGN_ROT_0.create(ModelLocationUtils.getModelLocation(sign, "_rot_0"), mapping, blocks.modelOutput)
        );
        MultiVariant standingRot1 = BlockModelGenerators.plainVariant(
                ModelTemplates.SIGN_ROT_1.create(ModelLocationUtils.getModelLocation(sign, "_rot_1"), mapping, blocks.modelOutput)
        );
        MultiVariant standingRot2 = BlockModelGenerators.plainVariant(
                ModelTemplates.SIGN_ROT_2.create(ModelLocationUtils.getModelLocation(sign, "_rot_2"), mapping, blocks.modelOutput)
        );
        MultiVariant standingRot3 = BlockModelGenerators.plainVariant(
                ModelTemplates.SIGN_ROT_3.create(ModelLocationUtils.getModelLocation(sign, "_rot_3"), mapping, blocks.modelOutput)
        );
        blocks.blockStateOutput.accept(BlockModelGenerators.createSign(sign, standingRot0, standingRot1, standingRot2, standingRot3));
        MultiVariant wallModel = BlockModelGenerators.plainVariant(
                ModelTemplates.WALL_SIGN.create(wallSign, mapping, blocks.modelOutput)
        );
        blocks.blockStateOutput
                .accept(MultiVariantGenerator.dispatch(wallSign, wallModel).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING_ALT));
        blocks.registerSimpleFlatItemModel(sign.asItem());
    }

    public static void createHangingSign(Block particleBlock, Block hangingSign, Block wallHangingSign){
        TextureMapping mapping = new TextureMapping()
                .put(TextureSlot.ALL, TextureMapping.getBlockTexture(hangingSign))
                .put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(particleBlock));
        blocks.blockStateOutput
                .accept(
                        BlockModelGenerators.createHangingSign(
                                hangingSign,
                                BlockModelGenerators.plainVariant(
                                        ModelTemplates.HANGING_SIGN_ROT_0
                                                .create(ModelLocationUtils.getModelLocation(hangingSign, "_rot_0"), mapping, blocks.modelOutput)
                                ),
                                BlockModelGenerators.plainVariant(
                                        ModelTemplates.HANGING_SIGN_ROT_1
                                                .create(ModelLocationUtils.getModelLocation(hangingSign, "_rot_1"), mapping, blocks.modelOutput)
                                ),
                                BlockModelGenerators.plainVariant(
                                        ModelTemplates.HANGING_SIGN_ROT_2
                                                .create(ModelLocationUtils.getModelLocation(hangingSign, "_rot_2"), mapping, blocks.modelOutput)
                                ),
                                BlockModelGenerators.plainVariant(
                                        ModelTemplates.HANGING_SIGN_ROT_3
                                                .create(ModelLocationUtils.getModelLocation(hangingSign, "_rot_3"), mapping, blocks.modelOutput)
                                ),
                                BlockModelGenerators.plainVariant(
                                        ModelTemplates.ATTACHED_HANGING_SIGN_ROT_0
                                                .create(ModelLocationUtils.getModelLocation(hangingSign, "_attached_rot_0"), mapping, blocks.modelOutput)
                                ),
                                BlockModelGenerators.plainVariant(
                                        ModelTemplates.ATTACHED_HANGING_SIGN_ROT_1
                                                .create(ModelLocationUtils.getModelLocation(hangingSign, "_attached_rot_1"), mapping, blocks.modelOutput)
                                ),
                                BlockModelGenerators.plainVariant(
                                        ModelTemplates.ATTACHED_HANGING_SIGN_ROT_2
                                                .create(ModelLocationUtils.getModelLocation(hangingSign, "_attached_rot_2"), mapping, blocks.modelOutput)
                                ),
                                BlockModelGenerators.plainVariant(
                                        ModelTemplates.ATTACHED_HANGING_SIGN_ROT_3
                                                .create(ModelLocationUtils.getModelLocation(hangingSign, "_attached_rot_3"), mapping, blocks.modelOutput)
                                )
                        )
                );
        MultiVariant wallModel = BlockModelGenerators.plainVariant(
                ModelTemplates.WALL_HANGING_SIGN.create(wallHangingSign, mapping, blocks.modelOutput)
        );
        blocks.blockStateOutput
                .accept(MultiVariantGenerator.dispatch(wallHangingSign, wallModel).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING_ALT));
        blocks.registerSimpleFlatItemModel(hangingSign.asItem());
    }

    public static void createMetalEncasedBlockAnimated(Block metalEncasedBlock){
        HORIZONTAL_FRONT_TOP_ALL_SIDES.create(metalEncasedBlock,
                new TextureMapping()
                        .put(SIDE,new Material(TextureMapping.getBlockTexture(Blocks.BLAST_FURNACE).sprite().withSuffix("_side")))
                        .put(TextureSlot.FRONT,new Material(BuiltInRegistries.BLOCK.getKey(metalEncasedBlock).withPrefix("block/animated/")))
                        .put(TextureSlot.TOP,new Material(TextureMapping.getBlockTexture(Blocks.BLAST_FURNACE).sprite().withSuffix("_top"))),
                blocks.modelOutput);

        MultiVariant casedVariant = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(metalEncasedBlock));
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(metalEncasedBlock,casedVariant).with(
                        PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
                                .select(Direction.EAST, Y_ROT_90)
                                .select(Direction.SOUTH, Y_ROT_180)
                                .select(Direction.WEST, Y_ROT_270)
                                .select(Direction.NORTH, NOP)));
    }

    public static void createMetalEncasedBlock(Block metalEncasedBlock){
        HORIZONTAL_FRONT_TOP_ALL_SIDES.create(metalEncasedBlock,
                new TextureMapping()
                        .put(SIDE,new Material(TextureMapping.getBlockTexture(Blocks.BLAST_FURNACE).sprite().withSuffix("_side")))
                        .put(TextureSlot.FRONT,new Material(BuiltInRegistries.BLOCK.getKey(metalEncasedBlock).withPrefix("block/")))
                        .put(TextureSlot.TOP,new Material(TextureMapping.getBlockTexture(Blocks.BLAST_FURNACE).sprite().withSuffix("_top"))),
                blocks.modelOutput);

        MultiVariant casedVariant = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(metalEncasedBlock));
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(metalEncasedBlock,casedVariant).with(
                PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
                        .select(Direction.EAST, Y_ROT_90)
                        .select(Direction.SOUTH, Y_ROT_180)
                        .select(Direction.WEST, Y_ROT_270)
                        .select(Direction.NORTH, NOP)));
    }

    public static void createUpFacingBlock(Block blockToMakeModelFor, Material top, Material all){
        VERTICAL_ALL_SIDES.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(SIDE,all)
                        .put(TextureSlot.FRONT,top),
                blocks.modelOutput);
        MultiVariant variant = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(blockToMakeModelFor));
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,variant));
    }

    public static void createPillar(Block blockToMakeModelFor){
        MultiVariant verticalModel = BlockModelGenerators.plainVariant(
                TexturedModel.COLUMN.create(blockToMakeModelFor, blocks.modelOutput));
        MultiVariant horizontalModel = BlockModelGenerators.plainVariant(
                TexturedModel.COLUMN_HORIZONTAL.create(blockToMakeModelFor,blocks.modelOutput)
        );
        blocks.blockStateOutput
                .accept(BlockModelGenerators.createRotatedPillarWithHorizontalVariant(blockToMakeModelFor, verticalModel, horizontalModel));
    }

    public static void createAnimatedPillar(Block blockToMakeModelFor, String top, String side){
        TextureMapping column = new TextureMapping()
                .put(TextureSlot.END,
                        new Material(Identifier.parse(top)))
                .put(TextureSlot.SIDE,
                        new Material(Identifier.parse(side)));

        ModelTemplate COLUMN_ANIMATED = new ModelTemplate(
                Optional.of(Identifier.withDefaultNamespace("block/cube_column")),
                Optional.empty(),
                TextureSlot.END,
                TextureSlot.SIDE
        );
        ModelTemplate COLUMN_HORIZONTAL_ANIMATED = new ModelTemplate(
                Optional.of(Identifier.withDefaultNamespace("block/cube_column_horizontal")),
                Optional.empty(),
                TextureSlot.END,
                TextureSlot.SIDE
        );

        MultiVariant verticalModel = BlockModelGenerators.plainVariant(
                COLUMN_ANIMATED.create(blockToMakeModelFor,column,blocks.modelOutput));
        MultiVariant horizontalModel = BlockModelGenerators.plainVariant(blocks.createSuffixedVariant(blockToMakeModelFor,"_horizontal",
                COLUMN_HORIZONTAL_ANIMATED,id -> column));
        blocks.blockStateOutput
                .accept(BlockModelGenerators.createRotatedPillarWithHorizontalVariant(blockToMakeModelFor, verticalModel, horizontalModel));
    }

    public static void createGlowCubeFromAnimatedTextures(Block blockToMakeModelFor){
        GLOW_BLOCK.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(PARTICLE,new Material(Identifier.fromNamespaceAndPath(
                                Thingamajigs.MODID,"block/animated/" + BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath())))
                        .put(ALL,new Material(Identifier.fromNamespaceAndPath(
                                Thingamajigs.MODID,"block/animated/" + BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath()))),
                blocks.modelOutput);
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,
                variant(plainModel(ModelLocationUtils.getModelLocation(blockToMakeModelFor)))));
    }

    public static void createCubeFromAnimatedTextures(Block blockToMakeModelFor){
        ModelTemplates.CUBE_ALL.create(blockToMakeModelFor,
                new TextureMapping()
                        .put(PARTICLE,new Material(Identifier.fromNamespaceAndPath(
                                Thingamajigs.MODID,"block/animated/" + BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath())))
                        .put(ALL,new Material(Identifier.fromNamespaceAndPath(
                Thingamajigs.MODID,"block/animated/" + BuiltInRegistries.BLOCK.getKey(blockToMakeModelFor).getPath()))),
                blocks.modelOutput);
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor,
                variant(plainModel(ModelLocationUtils.getModelLocation(blockToMakeModelFor)))));
    }

    public static void createLitBlock(Block blockToMakeModelFor){
        MultiVariant off = plainVariant(TexturedModel.CUBE.create(blockToMakeModelFor, blocks.modelOutput));
        MultiVariant on = plainVariant(blocks.createSuffixedVariant(blockToMakeModelFor, "_on",
                ModelTemplates.CUBE_ALL, TextureMapping::cube));
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor)
                .with(createBooleanModelDispatch(BlockStateProperties.LIT, on, off)));
    }

    public static void createLitBlockFromAnimatedTextures(Block blockToMakeModelFor){
        MultiVariant off = plainVariant(TexturedModel.CUBE.create(blockToMakeModelFor, blocks.modelOutput));

        MultiVariant on = plainVariant(
                ModelTemplates.CUBE_ALL.create(blockToMakeModelFor,
                        new TextureMapping()
                                .put(TextureSlot.ALL,new Material(TextureMapping.getBlockTexture(blockToMakeModelFor)
                                        .sprite().withPrefix("block/animated/"))),
                        blocks.modelOutput)
        );
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(blockToMakeModelFor)
                .with(createBooleanModelDispatch(BlockStateProperties.LIT, on, off)));
    }

    public static void createNeonBlock(Block neonBlock){
        MultiVariant off = plainVariant(
                ModelTemplates.CUBE_ALL.create(neonBlock,
                        new TextureMapping()
                                .put(TextureSlot.ALL,new Material(Identifier.parse("thingamajigs:block/neon_off"))),
                        blocks.modelOutput)
        );

        MultiVariant on = plainVariant(
                blocks.createSuffixedVariant(neonBlock,"_on",ModelTemplates.CUBE_ALL,
                        id -> new TextureMapping()
                                .put(TextureSlot.ALL,new Material(TextureMapping.getBlockTexture(neonBlock)
                                        .sprite().withPrefix("block/animated/")))));
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(neonBlock)
                .with(createBooleanModelDispatch(BlockStateProperties.LIT, on, off)));
    }

    public static void createLaneBlock(Block laneBlock, Block sideBlock){
        LANE_BLOCK.create(laneBlock,
                new TextureMapping()
                        .put(LANE,new Material(BuiltInRegistries.BLOCK.getKey(laneBlock).withPrefix("block/lane/")))
                        .put(SIDE,TextureMapping.getBlockTexture(sideBlock)),
                blocks.modelOutput);
        MultiVariant lane = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(laneBlock));
        blocks.blockStateOutput.accept(MultiVariantGenerator.dispatch(laneBlock,lane).with(
                PropertyDispatch.modify(LaneBlock.FACING)
                        .select(Direction.EAST, Y_ROT_90)
                        .select(Direction.SOUTH, Y_ROT_180)
                        .select(Direction.WEST, Y_ROT_270)
                        .select(Direction.NORTH, NOP)));
    }

    @Override
    public void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        this.blocks = blockModels;
        this.items = itemModels;
        // rubber block family
        blockModels.woodProvider(TBlocks.RUBBER_LOG.get())
                .logWithHorizontal(TBlocks.RUBBER_LOG.get());
        blockModels.woodProvider(TBlocks.RUBBER_WOOD.get())
                .wood(TBlocks.RUBBER_WOOD.get());
        blockModels.woodProvider(TBlocks.STRIPPED_RUBBER_LOG.get())
                .logWithHorizontal(TBlocks.STRIPPED_RUBBER_LOG.get());
        blockModels.woodProvider(TBlocks.STRIPPED_RUBBER_WOOD.get())
                .wood(TBlocks.STRIPPED_RUBBER_WOOD.get());
        createSign(TBlocks.RUBBER_PLANKS.get(),TBlocks.RUBBER_SIGN.get(),TBlocks.RUBBER_WALL_SIGN.get());
        createHangingSign(TBlocks.RUBBER_PLANKS.get(),TBlocks.RUBBER_HANGING_SIGN.get(),TBlocks.RUBBER_WALL_HANGING_SIGN.get());
        blockModels.family(TBlocks.RUBBER_PLANKS.get())
                .button(TBlocks.RUBBER_BUTTON.get())
                .fence(TBlocks.RUBBER_FENCE.get())
                .fenceGate(TBlocks.RUBBER_FENCE_GATE.get())
                .slab(TBlocks.RUBBER_SLAB.get())
                .pressurePlate(TBlocks.RUBBER_PRESSURE_PLATE.get())
                .stairs(TBlocks.RUBBER_STAIRS.get())
                .door(TBlocks.RUBBER_DOOR.get())
                .trapdoor(TBlocks.RUBBER_TRAPDOOR.get());
        blockModels.createShelf(TBlocks.RUBBER_SHELF.get(),TBlocks.STRIPPED_RUBBER_WOOD.get());
        blockModels.createTintedLeaves(TBlocks.RUBBER_LEAVES.get(),TexturedModel.LEAVES,-12012264);
        blockModels.createPlantWithDefaultItem(TBlocks.RUBBER_SAPLING.get(),TBlocks.POTTED_RUBBER_SAPLING.get(),BlockModelGenerators.PlantType.NOT_TINTED);
        itemModels.generateFlatItem(TItems.RUBBER_BOAT.asItem(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(TItems.RUBBER_CHEST_BOAT.asItem(),ModelTemplates.FLAT_ITEM);
        // blocks
        blockModels.createTrivialCube(TBlocks.NOT_QUITE.get());
        blockModels.createTrivialCube(TBlocks.MYSTERIOUS_WOOL.get());
        blockModels.createTrivialCube(TBlocks.OLD_TEAL_WOOL.get());
        blockModels.createTrivialCube(TBlocks.LOVE_SEAT_WOOL.get());
        for(DeferredHolder<Block,? extends Block> block : TBlocks.BLOCKS.getEntries().stream().filter(b -> b.value() instanceof GlowBlock).toList()){
            createGlowBlock(block.get());
        }
        // for all thingamajig decoration blocks
        for(DeferredHolder<Block,? extends Block> decoration: TBlocks.BLOCKS.getEntries().stream()
                .filter(d -> d.value() instanceof ThingamajigsDecorativeBlock).toList()){
            createRotatedDecoration(decoration.get());
        }
        // tables
        createTable(TBlocks.STONE_TABLE.get(),Blocks.STONE,Blocks.STONE);
        // chairs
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
        // torches
        createFlatTorch(TBlocks.CLEAR_BULB.get(),TBlocks.WALL_CLEAR_BULB.get(),TItems.CLEAR_BULB.asItem());
        createFlatTorch(TBlocks.FULL_BULB.get(),TBlocks.WALL_FULL_BULB.get(),TItems.FULL_BULB.asItem());
        createFlatTorch(TBlocks.CLEAR_LANTERN.get(),TBlocks.WALL_CLEAR_LANTERN.get(),TItems.CLEAR_LANTERN.asItem());
        createFlatTorch(TBlocks.FULL_LANTERN.get(),TBlocks.WALL_FULL_LANTERN.get(),TItems.FULL_LANTERN.asItem());
        createFlatTorch(TBlocks.RED_PAPER_LANTERN.get(),TBlocks.WALL_RED_PAPER_LANTERN.get(),TItems.RED_PAPER_LANTERN.asItem());
        createFlatTorch(TBlocks.WHITE_PAPER_LANTERN.get(),TBlocks.WALL_WHITE_PAPER_LANTERN.get(),TItems.WHITE_PAPER_LANTERN.asItem());
        // decorations
        blockModels.blockStateOutput.accept(createHospitalBed(TBlocks.HOSPITAL_BED.get(),
                Identifier.parse("thingamajigs:block/hospital_bed_top"),Identifier.parse("thingamajigs:block/hospital_bed_bottom")));
        blockModels.blockStateOutput.accept(createHospitalBed(TBlocks.ELECTRIC_HOSPITAL_BED.get(),
                Identifier.parse("thingamajigs:block/electric_hospital_bed_top"),Identifier.parse("thingamajigs:block/electric_hospital_bed_bottom")));
        blockModels.blockStateOutput.accept(createSimpleBlock(TBlocks.CEILING_FAN.get(),
                plainVariant(Identifier.parse("thingamajigs:block/ceiling_fan"))));
        createTubeManBase(TBlocks.TUBE_MAN_DECO.get());
        for(DyeColor color : DyeColor.values()){
            createTubeMan(color);
        }
        blockModels.createDispenserBlock(TBlocks.LASER_LIGHT.get());
        blockModels.createTrivialCube(TBlocks.BASIC_BATHROOM_TILE.get());
        blockModels.createTrivialCube(TBlocks.MINIGOLF_GRASS_BLOCK.get());
        createUpFacingBlock(TBlocks.MINIGOLF_HOLE.get(),
                new Material(Identifier.parse("thingamajigs:block/minigolf_grass_hole")),
                new Material(Identifier.parse("thingamajigs:block/minigolf_grass")));
        createMetalEncasedBlockAnimated(TBlocks.FAN_BLOCK.get());
        createMetalEncasedBlockAnimated(TBlocks.FAN_BLOCK_FAST.get());
        createMetalEncasedBlock(TBlocks.FAN_BLOCK_OFF.get());
        createMetalEncasedBlockAnimated(TBlocks.FAN_BLOCK_ULTRASONIC.get());
        createAnimatedPillar(TBlocks.TECHNO_PILLAR.get(),
                "thingamajigs:block/animated/techno_pillar_top",
                "thingamajigs:block/animated/techno_pillar_side");
        createGlowCubeFromAnimatedTextures(TBlocks.TECHNO_CORE.get());
        createNeonBlock(TBlocks.NEON_BLOCK.get());
        createNeonBlock(TBlocks.ALT_NEON_BLOCK.get());
        blockModels.createTrivialCube(TBlocks.GRATE.get());
        blockModels.createTrivialCube(TBlocks.BRICK_SIDEWALK.get());
        blockModels.createTrivialCube(TBlocks.BRICK_SIDEWALK_HB.get());
        blockModels.createTrivialCube(TBlocks.STORE_FLOORING.get());
        createLaneBlock(TBlocks.OAK_LANE.get(),Blocks.OAK_PLANKS);
        createLaneBlock(TBlocks.SPRUCE_LANE.get(),Blocks.SPRUCE_PLANKS);
        createLaneBlock(TBlocks.BIRCH_LANE.get(),Blocks.BIRCH_PLANKS);
        createLaneBlock(TBlocks.JUNGLE_LANE.get(),Blocks.JUNGLE_PLANKS);
        createLaneBlock(TBlocks.ACACIA_LANE.get(),Blocks.ACACIA_PLANKS);
        createLaneBlock(TBlocks.DARK_OAK_LANE.get(),Blocks.DARK_OAK_PLANKS);
        createLaneBlock(TBlocks.MANGROVE_LANE.get(),Blocks.MANGROVE_PLANKS);
        createLaneBlock(TBlocks.CHERRY_LANE.get(),Blocks.CHERRY_PLANKS);
        createLaneBlock(TBlocks.PALE_OAK_LANE.get(),Blocks.PALE_OAK_PLANKS);
        createLaneBlock(TBlocks.BAMBOO_LANE.get(),Blocks.BAMBOO_BLOCK);
        createLaneBlock(TBlocks.CRIMSON_LANE.get(),Blocks.CRIMSON_PLANKS);
        createLaneBlock(TBlocks.WARPED_LANE.get(),Blocks.WARPED_PLANKS);
        createLaneBlock(TBlocks.RUBBER_LANE.get(),TBlocks.RUBBER_PLANKS.get());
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

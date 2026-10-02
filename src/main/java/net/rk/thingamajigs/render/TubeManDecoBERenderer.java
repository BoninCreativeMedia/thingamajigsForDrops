package net.rk.thingamajigs.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.model.standalone.StandaloneModelKey;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.blockentity.TubeManDecoBE;
import net.rk.thingamajigs.model.AdditionalModels;
import net.rk.thingamajigs.render.state.TubeManDecoBERenderState;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class TubeManDecoBERenderer implements BlockEntityRenderer<TubeManDecoBE, TubeManDecoBERenderState> {
    public TubeManDecoBERenderer(BlockEntityRendererProvider.Context ctx){}

    @Override
    public TubeManDecoBERenderState createRenderState() {
        return new TubeManDecoBERenderState();
    }

    @Override
    public void extractRenderState(TubeManDecoBE tubeManDeco, TubeManDecoBERenderState renderState, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        TubeManDecoBERenderState.extractDataForRendering(tubeManDeco,renderState);
    }

    @Override
    public void submit(TubeManDecoBERenderState tubeManDecoBERenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        poseStack.pushPose();
        poseStack.rotateAround(Axis.YP.rotationDegrees(tubeManDecoBERenderState.yAngle),0.5f,0.5f,0.5f);
        poseStack.translate(0D,0D,0D);
        var baseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(AdditionalModels.TUBE_MAN_BASE);
        BlockStateModelPart compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                AdditionalModels.WHITE_TUBE_MAN_COMPRESSED);
        BlockStateModelPart bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                AdditionalModels.WHITE_TUBE_MAN_BODY);
        BlockStateModelPart headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                AdditionalModels.WHITE_TUBE_MAN_HEAD);

        switch (tubeManDecoBERenderState.color){
            case LIGHT_GRAY -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.LIGHT_GRAY_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.LIGHT_GRAY_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.LIGHT_GRAY_TUBE_MAN_HEAD);
            }
            case GRAY -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.GRAY_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.GRAY_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.GRAY_TUBE_MAN_HEAD);
            }
            case BLACK -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.BLACK_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.BLACK_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.BLACK_TUBE_MAN_HEAD);
            }
            case BROWN -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.BROWN_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.BROWN_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.BROWN_TUBE_MAN_HEAD);
            }
            case RED -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.RED_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.RED_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.RED_TUBE_MAN_HEAD);
            }
            case ORANGE -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.ORANGE_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.ORANGE_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.ORANGE_TUBE_MAN_HEAD);
            }
            case YELLOW -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.YELLOW_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.YELLOW_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.YELLOW_TUBE_MAN_HEAD);
            }
            case LIME -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.LIME_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.LIME_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.LIME_TUBE_MAN_HEAD);
            }
            case GREEN -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.GREEN_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.GREEN_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.GREEN_TUBE_MAN_HEAD);
            }
            case CYAN -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.CYAN_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.CYAN_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.CYAN_TUBE_MAN_HEAD);
            }
            case LIGHT_BLUE -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.LIGHT_BLUE_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.LIGHT_BLUE_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.LIGHT_BLUE_TUBE_MAN_HEAD);
            }
            case BLUE -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.BLUE_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.BLUE_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.BLUE_TUBE_MAN_HEAD);
            }
            case PURPLE -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.PURPLE_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.PURPLE_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.PURPLE_TUBE_MAN_HEAD);
            }
            case MAGENTA -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.MAGENTA_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.MAGENTA_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.MAGENTA_TUBE_MAN_HEAD);
            }
            case PINK -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.PINK_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.PINK_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.PINK_TUBE_MAN_HEAD);
            }
            default -> {
                compressedBaseModel = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.WHITE_TUBE_MAN_COMPRESSED);
                bodyPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.WHITE_TUBE_MAN_BODY);
                headPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                        AdditionalModels.WHITE_TUBE_MAN_HEAD);
            }
        }

        RenderType customRenderType = Sheets.cutoutBlockItemSheet();
        switch (tubeManDecoBERenderState.renderingType){
            case "end_portal" -> {
                customRenderType = RenderTypes.endPortal();
            }
            case "end_gateway" -> {
                customRenderType = RenderTypes.endGateway();
            }
            case "shiny" -> {
                customRenderType = RenderTypes.beaconBeam(Identifier.withDefaultNamespace("textures/block/diamond_block.png"),true);
            }
            case "default" -> {
                customRenderType = Sheets.cutoutBlockItemSheet();
            }
            case null, default -> {
                customRenderType = Sheets.cutoutBlockItemSheet();
            }
        }

        // put base here
        if(baseModel != null){
            submitNodeCollector.submitBlockModel(poseStack,customRenderType,
                    List.of(baseModel), BlockModelRenderState.EMPTY_TINTS,
                    tubeManDecoBERenderState.lightCoords, OverlayTexture.NO_OVERLAY,0);
        }

        if(tubeManDecoBERenderState.toggled){
            if(bodyPiece != null && headPiece != null){
                poseStack.translate(0,0.25,0);

                poseStack.rotateAround(Axis.ZP.rotationDegrees((-4.0f - Mth.sin(Util.getMillis() / 320f) + 4.0f) * (3.0f * tubeManDecoBERenderState.randomOffset - 1.0f)),0.5f,-0.2f,0.5f);
                poseStack.rotateAround(Axis.XP.rotationDegrees((-4.0f - Mth.sin(Util.getMillis() / 625f) + 4.0f) * (2.0f * tubeManDecoBERenderState.randomOffset - 2.0f)),0.5f,-0.2f,0.5f);

                // put body piece here
                submitNodeCollector.submitBlockModel(poseStack,customRenderType,
                        List.of(bodyPiece), BlockModelRenderState.EMPTY_TINTS,
                        tubeManDecoBERenderState.lightCoords, OverlayTexture.NO_OVERLAY,0);

                float clampedCosMid = (-3.0f - Mth.cos(Util.getMillis() / 495f) + 3.0f) * (3.0f + tubeManDecoBERenderState.randomOffset * 2.1f);

                poseStack.translate(0,1,0);
                poseStack.rotateAround(Axis.ZP.rotationDegrees((-2.0f - Mth.sin(Util.getMillis() / 475f) + 2.0f) * (4.0f + tubeManDecoBERenderState.randomOffset * 3.0f)),0.5f,0,0.5f);
                poseStack.rotateAround(Axis.XP.rotationDegrees(Mth.clamp(clampedCosMid,-15.0f,15.0f)),0.5f,0,0.5f);
                // put body piece here
                submitNodeCollector.submitBlockModel(poseStack,customRenderType,
                        List.of(bodyPiece), BlockModelRenderState.EMPTY_TINTS,
                        tubeManDecoBERenderState.lightCoords, OverlayTexture.NO_OVERLAY,0);

                poseStack.translate(0,1,0);
                poseStack.rotateAround(Axis.ZP.rotationDegrees((-4.0f - Mth.sin(Util.getMillis() / 210f)) + 4.0f),0.5f,0,0.5f);
                poseStack.rotateAround(Axis.XP.rotationDegrees((-5.0f - Mth.sin(Util.getMillis() / 202f) + 5.0f) * 3.0f),0.5f,0,0.5f);

                float clampedCosHeadSelectionZ = (-tubeManDecoBERenderState.randomOffset * 32.0f)
                        - Mth.cos(Util.getMillis() / 100f)
                        + (tubeManDecoBERenderState.randomOffset * 32.0f);

                float clampedCosHeadSelectionX = (-tubeManDecoBERenderState.randomOffset * 32.0f)
                        - Mth.cos(Util.getMillis() / 100f)
                        + (tubeManDecoBERenderState.randomOffset * 32.0f);

                poseStack.rotateAround(Axis.ZP.rotationDegrees(Mth.clamp(clampedCosHeadSelectionZ,-15.0f,15.0f)),
                        0.5f,0.5f,0.5f);
                poseStack.rotateAround(Axis.XP.rotationDegrees(Mth.clamp(clampedCosHeadSelectionX,-15.0f,15.0f)),
                        0.5f,0.5f,0.5f);

                // put head part here
                submitNodeCollector.submitBlockModel(poseStack,customRenderType,
                        List.of(headPiece), BlockModelRenderState.EMPTY_TINTS,
                        tubeManDecoBERenderState.lightCoords, OverlayTexture.NO_OVERLAY,0);

                poseStack.translate(1,-0.5,0.25);
                poseStack.rotateAround(Axis.ZP.rotationDegrees(90),0.5f,0.5f,0.5f);
                poseStack.scale(0.5f,1.2f,0.5f);
                poseStack.rotateAround(Axis.XP.rotationDegrees((-13.0f - Mth.sin(Util.getMillis() / 300f) + 13.0f) * (9.0f + tubeManDecoBERenderState.randomOffset)),0.5f,0.5f,0.5f);
                poseStack.rotateAround(Axis.ZP.rotationDegrees((-13.0f - Mth.sin(Util.getMillis() / 370f) + 13.0f) * (5.0f - tubeManDecoBERenderState.randomOffset)),0.5f,0.5f,0.5f);
                poseStack.rotateAround(Axis.YP.rotationDegrees((-5.0f - Mth.sin(Util.getMillis() / 190f) + 5.0f) * (4.0f + tubeManDecoBERenderState.randomOffset)),0.5f,0.5f,0.5f);

                // put body part for arms here
                submitNodeCollector.submitBlockModel(poseStack,customRenderType,
                        List.of(bodyPiece), BlockModelRenderState.EMPTY_TINTS,
                        tubeManDecoBERenderState.lightCoords, OverlayTexture.NO_OVERLAY,0);

                poseStack.translate(0,1.5,0);
                poseStack.rotateAround(Axis.YP.rotationDegrees((-5.0f - Mth.sin(Util.getMillis() / 170f) + 5.0f) * 8.0f),0.5f,0.5f,0.5f);
                // put body part for arms here
                submitNodeCollector.submitBlockModel(poseStack,customRenderType,
                        List.of(bodyPiece), BlockModelRenderState.EMPTY_TINTS,
                        tubeManDecoBERenderState.lightCoords, OverlayTexture.NO_OVERLAY,0);
            }
        }
        else{
            if(compressedBaseModel != null){
                // put compressed model here
                submitNodeCollector.submitBlockModel(poseStack,customRenderType,
                        List.of(compressedBaseModel), BlockModelRenderState.EMPTY_TINTS,
                        tubeManDecoBERenderState.lightCoords, OverlayTexture.NO_OVERLAY,0);
            }
        }
        poseStack.popPose();
    }
}

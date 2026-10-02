package net.rk.thingamajigs.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.rk.thingamajigs.blockentity.CeilingFanBE;
import net.rk.thingamajigs.model.AdditionalModels;
import net.rk.thingamajigs.render.state.CeilingFanBERenderState;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class CeilingFanBeRenderer implements BlockEntityRenderer<CeilingFanBE, CeilingFanBERenderState> {
    public CeilingFanBeRenderer(BlockEntityRendererProvider.Context ctx){}

    @Override
    public CeilingFanBERenderState createRenderState() {
        return new CeilingFanBERenderState();
    }

    @Override
    public void extractRenderState(CeilingFanBE ceilingFan, CeilingFanBERenderState renderState, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        CeilingFanBERenderState.extractDataForRendering(ceilingFan,renderState);
    }

    public void submitFanBlade(float bladeYAngle, CeilingFanBERenderState renderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState){
        poseStack.pushPose();
        final float bladeAngle = renderState.canRotate ? bladeYAngle + renderState.yAngle + Util.getMillis() / 2.0f : bladeYAngle;
        var fanBlade = Minecraft.getInstance().getModelManager().getStandaloneModel(AdditionalModels.CEILING_FAN_BLADE);
        if(fanBlade != null){
            if(renderState.canRotate){
                poseStack.rotateAround(Axis.YP.rotationDegrees(renderState.reversed ? -bladeAngle : bladeAngle),0.5f,0.5f,0.5f);
            }
            else{
                poseStack.rotateAround(Axis.YP.rotationDegrees(renderState.reversed ? -bladeAngle : bladeAngle),0.5f,0.5f,0.5f);
            }
            RenderType type = Sheets.cutoutBlockItemSheet();
            switch (renderState.renderingType){
                case "end_portal" -> {
                    type = RenderTypes.endPortal();
                }
                case "end_gateway" -> {
                    type = RenderTypes.endGateway();
                }
                case "shiny" -> {
                    type = RenderTypes.beaconBeam(Identifier.withDefaultNamespace("textures/block/diamond_block.png"),true);
                }
                case "default" -> {
                    type = Sheets.cutoutBlockItemSheet();
                }
                case null -> {
                    type = Sheets.cutoutBlockItemSheet();
                }
                default -> {
                    type = Sheets.cutoutBlockItemSheet();
                }
            }
            submitNodeCollector.order(3).submitBlockModel(poseStack,type,
                    List.of(fanBlade), BlockModelRenderState.EMPTY_TINTS,renderState.lightCoords,
                    OverlayTexture.NO_OVERLAY,0);
        }
        poseStack.popPose();
    }

    @Override
    public void submit(CeilingFanBERenderState renderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        poseStack.pushPose();
        var model = Minecraft.getInstance().getModelManager().getStandaloneModel(AdditionalModels.CEILING_FAN_BASE);
        var connector = Minecraft.getInstance().getModelManager().getStandaloneModel(AdditionalModels.CEILING_FAN_CONNECTOR);
        if(model != null){
            submitNodeCollector.order(1)
                    .submitBlockModel(poseStack,Sheets.cutoutBlockItemSheet(),
                            List.of(model), BlockModelRenderState.EMPTY_TINTS,renderState.lightCoords,
                            OverlayTexture.NO_OVERLAY,0);
        }

        if(connector != null){
            submitNodeCollector.order(2)
                    .submitBlockModel(poseStack,Sheets.cutoutBlockItemSheet(),
                            List.of(connector), BlockModelRenderState.EMPTY_TINTS,renderState.lightCoords,
                            OverlayTexture.NO_OVERLAY,0);
        }
        poseStack.popPose();
        // now render the blades
        submitFanBlade(0,renderState,poseStack,submitNodeCollector,cameraRenderState);
        submitFanBlade(90,renderState,poseStack,submitNodeCollector,cameraRenderState);
        submitFanBlade(180,renderState,poseStack,submitNodeCollector,cameraRenderState);
        submitFanBlade(270,renderState,poseStack,submitNodeCollector,cameraRenderState);
    }

    @Override
    public int getViewDistance() {
        return 72;
    }

    @Override
    public boolean shouldRenderOffScreen() {
        return true;
    }

    @Override
    public boolean shouldRender(CeilingFanBE blockEntity, Vec3 cameraPosition) {
        return Vec3.atCenterOf(blockEntity.getBlockPos()).multiply(2.0, 2.0, 2.0)
                .closerThan(cameraPosition.multiply(2.0, 2.0, 2.0), (double)this.getViewDistance());
    }

    @Override
    public AABB getRenderBoundingBox(CeilingFanBE blockEntity) {
        return new AABB(blockEntity.getBlockPos().getX() - 2, blockEntity.getBlockPos().getY() - 2, blockEntity.getBlockPos().getZ() - 2,
                blockEntity.getBlockPos().getX() + 2, blockEntity.getBlockPos().getY() + 2, blockEntity.getBlockPos().getZ() + 2);
    }
}

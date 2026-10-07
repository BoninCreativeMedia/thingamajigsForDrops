package net.rk.thingamajigs.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.phys.Vec3;
import net.rk.thingamajigs.Utility;
import net.rk.thingamajigs.block.custom.LaserLight;
import net.rk.thingamajigs.blockentity.LaserLightBE;
import net.rk.thingamajigs.model.AdditionalModels;
import net.rk.thingamajigs.render.state.LaserLightBERenderState;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class LaserLightBERenderer implements BlockEntityRenderer<LaserLightBE, LaserLightBERenderState> {
    public LaserLightBERenderer(BlockEntityRendererProvider.Context ctx){}

    @Override
    public LaserLightBERenderState createRenderState() {
        return new LaserLightBERenderState();
    }

    @Override
    public void extractRenderState(LaserLightBE blockEntity, LaserLightBERenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        LaserLightBERenderState.extractDataForRendering(blockEntity,state,partialTicks);
    }

    public static void renderLaserPiece(float oscillation, float voscillation, float horz_multi, float vert_multi, int offsetHeight, float partialTick, PoseStack poseStack, RenderType customRenderType, int lightCoords, SubmitNodeCollector submitNodeCollector){
        poseStack.pushPose();

        poseStack.translate(offsetHeight,0,0);


        poseStack.popPose();
    }

    @Override
    public void submit(LaserLightBERenderState renderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        long time = renderState.levelTime;
        float osc = renderState.horizontalOscillation;
        float vosc = renderState.verticalOscillation;
        float horz_multi = renderState.horizontalOscillationMultiplier;
        float vert_multi = renderState.verticalOscillationMultiplier;
        poseStack.pushPose();

        if(renderState.blockState.hasProperty(LaserLight.FACING)){
            if(renderState.blockState.getValue(LaserLight.FACING).equals(Direction.UP)){

            }
            else if(renderState.blockState.getValue(LaserLight.FACING).equals(Direction.DOWN)){
                poseStack.rotateAround(Axis.XP.rotationDegrees(180),
                        0.5f,0.5f,0.5f);
            }
            else{
                poseStack.rotateAround(Axis.XP.rotationDegrees(90),
                        0.5f,0.5f,0.5f);
                poseStack.rotateAround(Axis.ZP.rotationDegrees(renderState.blockState.getValue(LaserLight.FACING).toYRot()),
                        0.5f,0.5f,0.5f);
            }
        }

        float offsetX = 0;
        float offsetY = 0;

        float excessAngleX = 0;
        float excessAngleY = 0;

        float a = Mth.sin(osc * (Util.getMillis() / Mth.clamp(renderState.interval,1024.0f,32767.0f))) * horz_multi - excessAngleX + offsetX;
        float b = Mth.sin(vosc * (Util.getMillis() / Mth.clamp(renderState.interval,1024.0f,32767.0f))) * vert_multi - excessAngleY + offsetY;

        poseStack.rotateAround(Axis.XP.rotationDegrees(a),0.5f,0.5f,0.5f);
        poseStack.rotateAround(Axis.ZP.rotationDegrees(b),0.5f,0.5f,0.5f);

        if(renderState.useDyeColor){
            if(renderState.translucent){
                BeaconRenderer.submitBeaconBeam(poseStack,submitNodeCollector, BeaconRenderer.BEAM_LOCATION,
                        1.0f,1.0f,1,renderState.height,
                        renderState.customColor,0.0f,renderState.scale);
            }
            else{
                BeaconRenderer.submitBeaconBeam(poseStack,submitNodeCollector, BeaconRenderer.BEAM_LOCATION,
                        1.0f,1.0f,1,renderState.height,
                        renderState.customColor,renderState.scale,0.0f);
            }
        }
        else{
            if(renderState.translucent){
                BeaconRenderer.submitBeaconBeam(poseStack,submitNodeCollector, BeaconRenderer.BEAM_LOCATION,
                        1.0f,1.0f,1,renderState.height,
                        renderState.customColor,0.0f,renderState.scale);
            }
            else{
                BeaconRenderer.submitBeaconBeam(poseStack,submitNodeCollector, BeaconRenderer.BEAM_LOCATION,
                        1.0f,1.0f,1,renderState.height,
                        renderState.customColor,renderState.scale,0.0f);
            }
        }

        poseStack.popPose();
    }
}

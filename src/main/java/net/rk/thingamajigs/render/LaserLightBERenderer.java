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
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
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
        BlockStateModelPart laserPiece = Minecraft.getInstance().getModelManager().getStandaloneModel(
                AdditionalModels.WHITE_TUBE_MAN_BODY);

        if(laserPiece != null){
            submitNodeCollector.order(1).submitBlockModel(poseStack,customRenderType,
                    List.of(laserPiece), BlockModelRenderState.EMPTY_TINTS,
                    lightCoords, OverlayTexture.NO_OVERLAY,0);
        }
    }

    @Override
    public void submit(LaserLightBERenderState renderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        long time = renderState.levelTime;
        poseStack.pushPose();
        poseStack.translate(0.5D,0.5D,0.5D);
        float osc = renderState.horizontalOscillation;
        float vosc = renderState.verticalOscillation;
        float horz_multi = renderState.horizontalOscillationMultiplier;
        float vert_multi = renderState.verticalOscillationMultiplier;

        //poseStack.translate(0D,renderState.height + (16 * h),0D);

        float ftick = (float)time + renderState.partialTicks;
        renderLaserPiece(osc,vosc,horz_multi,vert_multi,
                0,
                ftick,poseStack,
                Sheets.translucentBlockItemSheet(),
                renderState.lightCoords,submitNodeCollector);

        poseStack.popPose();
    }
}

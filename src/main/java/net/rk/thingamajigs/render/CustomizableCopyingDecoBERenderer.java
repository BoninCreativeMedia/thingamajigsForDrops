package net.rk.thingamajigs.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.Vec3;
import net.rk.thingamajigs.Utility;
import net.rk.thingamajigs.blockentity.CustomizableCopyingDecoBE;
import net.rk.thingamajigs.render.state.CustomizableCopyingDecoBERenderState;

public class CustomizableCopyingDecoBERenderer implements BlockEntityRenderer<CustomizableCopyingDecoBE, CustomizableCopyingDecoBERenderState> {
    private final BlockModelResolver blockModelResolver;

    public CustomizableCopyingDecoBERenderer(BlockEntityRendererProvider.Context ctx){
        this.blockModelResolver = ctx.blockModelResolver();
    }

    @Override
    public CustomizableCopyingDecoBERenderState createRenderState() {
        return new CustomizableCopyingDecoBERenderState();
    }

    @Override
    public void extractRenderState(CustomizableCopyingDecoBE blockEntity, CustomizableCopyingDecoBERenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
        CustomizableCopyingDecoBERenderState.extractDataForRendering(blockEntity,state);
        blockModelResolver.update(state.modelToRender,state.transformableState, BlockDisplayContext.create());
    }

    @Override
    public void submit(CustomizableCopyingDecoBERenderState customizableCopyingDecoBERenderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        poseStack.pushPose();
        // don't allow air, liquids or blockentity blocks to be rendered
        if(!(customizableCopyingDecoBERenderState.transformableState.getBlock() instanceof LiquidBlock) && !(customizableCopyingDecoBERenderState.transformableState.getBlock() instanceof EntityBlock)){
            // modify the model translations and such
            // scale the model
            poseStack.scale(Mth.clamp((float)customizableCopyingDecoBERenderState.scale.x,0.01f,32.0f),
                    Mth.clamp((float)customizableCopyingDecoBERenderState.scale.y,0.01f,32.0f),
                    Mth.clamp((float)customizableCopyingDecoBERenderState.scale.z,0.01f,32.0f));
            // rotate the model
            poseStack.rotateAround(Axis.XP.rotationDegrees(Mth.wrapDegrees((float)customizableCopyingDecoBERenderState.rotation.x)),0.5f,0.5f,0.5f);
            poseStack.rotateAround(Axis.YP.rotationDegrees(Mth.wrapDegrees((float)customizableCopyingDecoBERenderState.rotation.y)),0.5f,0.5f,0.5f);
            poseStack.rotateAround(Axis.ZP.rotationDegrees(Mth.wrapDegrees((float)customizableCopyingDecoBERenderState.rotation.z)),0.5f,0.5f,0.5f);
            // translate the model
            // offset based on scale as scale will reposition visually where the model is
            double offsetX2 = customizableCopyingDecoBERenderState.offset.x;
            double offsetY2 = customizableCopyingDecoBERenderState.offset.y;
            double offsetZ2 = customizableCopyingDecoBERenderState.offset.z;
            poseStack.translate(offsetX2,offsetY2,offsetZ2);


            customizableCopyingDecoBERenderState.modelToRender.submit(poseStack,
                    submitNodeCollector,1, OverlayTexture.NO_OVERLAY, Utility.hexToInt("0xFFFFFF"));
        }
        poseStack.popPose();
    }
}

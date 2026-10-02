package net.rk.thingamajigs.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;
import net.rk.thingamajigs.blockentity.TubeManDecoBE;
import net.rk.thingamajigs.render.state.TubeManDecoBERenderState;
import org.jspecify.annotations.Nullable;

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


        poseStack.popPose();
    }
}

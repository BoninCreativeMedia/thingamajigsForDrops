package net.rk.thingamajigs.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;
import net.rk.thingamajigs.blockentity.LaserLightBE;
import net.rk.thingamajigs.render.state.LaserLightBERenderState;
import org.jspecify.annotations.Nullable;

public class LaserLightBERenderer implements BlockEntityRenderer<LaserLightBE, LaserLightBERenderState> {
    public LaserLightBERenderer(BlockEntityRendererProvider.Context ctx){}

    @Override
    public LaserLightBERenderState createRenderState() {
        return new LaserLightBERenderState();
    }

    @Override
    public void extractRenderState(LaserLightBE blockEntity, LaserLightBERenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        LaserLightBERenderState.extractDataForRendering(blockEntity,state);
    }

    @Override
    public void submit(LaserLightBERenderState renderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {

    }
}

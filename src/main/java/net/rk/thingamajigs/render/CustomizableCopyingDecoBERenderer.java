package net.rk.thingamajigs.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.rk.thingamajigs.blockentity.CustomizableCopyingDecoBE;
import net.rk.thingamajigs.model.AdditionalModels;
import net.rk.thingamajigs.render.state.CustomizableCopyingDecoBERenderState;

import java.util.List;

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
    public void submit(CustomizableCopyingDecoBERenderState deco, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        poseStack.pushPose();
        // don't allow air, liquids or blockentity blocks to be rendered
        if(!(deco.transformableState.getBlock() instanceof LiquidBlock) && !(deco.transformableState.getBlock() instanceof EntityBlock)){
            // modify the model translations and such
            // scale the model
            poseStack.scale(Mth.clamp((float)deco.scale.x,0.01f,32.0f),
                    Mth.clamp((float)deco.scale.y,0.01f,32.0f),
                    Mth.clamp((float)deco.scale.z,0.01f,32.0f));
            // rotate the model
            poseStack.rotateAround(Axis.XP.rotationDegrees(Mth.wrapDegrees((float)deco.rotation.x)),0.5f,0.5f,0.5f);
            poseStack.rotateAround(Axis.YP.rotationDegrees(Mth.wrapDegrees((float)deco.rotation.y)),0.5f,0.5f,0.5f);
            poseStack.rotateAround(Axis.ZP.rotationDegrees(Mth.wrapDegrees((float)deco.rotation.z)),0.5f,0.5f,0.5f);
            // translate the model
            // offset based on scale as scale will reposition visually where the model is
            double offsetX2 = deco.offset.x;
            double offsetY2 = deco.offset.y;
            double offsetZ2 = deco.offset.z;
            poseStack.translate(offsetX2,offsetY2,offsetZ2);

            // testing only
            /*var model = Minecraft.getInstance().getModelManager().getStandaloneModel(AdditionalModels.CEILING_FAN_BASE);
            if(model != null){
                submitNodeCollector.order(1)
                        .submitBlockModel(poseStack,RenderTypes.endGateway(),
                                List.of(model), BlockModelRenderState.EMPTY_TINTS,deco.lightCoords,
                                OverlayTexture.NO_OVERLAY,0);
            }*/

            // rendering changes use new stuff
            deco.modelToRender.submit(poseStack,
                    submitNodeCollector,deco.lightCoords, OverlayTexture.NO_OVERLAY, 0);
        }
        poseStack.popPose();
    }

    @Override
    public int getViewDistance() {
        return 256;
    }

    @Override
    public AABB getRenderBoundingBox(CustomizableCopyingDecoBE customDeco) {
        double actualRenderingPosX = customDeco.getBlockPos().getX() - customDeco.modelOffsets.x() + 0.5D;
        double actualRenderingPosY = customDeco.getBlockPos().getY() + customDeco.modelOffsets.y() + 0.5D;
        double actualRenderingPosZ = customDeco.getBlockPos().getZ() - customDeco.modelOffsets.z() + 0.5D;

        double scaledY = customDeco.modelScale.y * 3.5D;

        return new AABB(actualRenderingPosX - 32.0D, actualRenderingPosY - scaledY, actualRenderingPosZ - 32.0D,
                actualRenderingPosX + 32.0D, actualRenderingPosY + scaledY, actualRenderingPosZ + 32.0D);
    }

    @Override
    public boolean shouldRender(CustomizableCopyingDecoBE customDeco, Vec3 cameraPosition) {
        double actualRenderingPosX = customDeco.getBlockPos().getX() + customDeco.modelOffsets.x();
        double actualRenderingPosY = customDeco.getBlockPos().getY() + customDeco.modelOffsets.y();
        double actualRenderingPosZ = customDeco.getBlockPos().getZ() + customDeco.modelOffsets.z();

        // rendering condition does not seem to work well with changing scale
        BlockPos relativeBlockPos = new BlockPos((int)actualRenderingPosX,(int)actualRenderingPosY,(int)actualRenderingPosZ);// of note: precision loss
        return Vec3.atCenterOf(relativeBlockPos).multiply(3.0D,3.0D,3.0D)
                .closerThan(cameraPosition.multiply(3.0D,3.0D,3.0D), (double)this.getViewDistance());
    }

    @Override
    public boolean shouldRenderOffScreen() {
        return true;
    }
}

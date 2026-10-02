package net.rk.thingamajigs.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.phys.Vec3;
import net.rk.thingamajigs.blockentity.CeilingFanBE;
import net.rk.thingamajigs.model.AdditionalModels;
import net.rk.thingamajigs.render.state.CeilingFanBERenderState;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class CeilingFanBeRenderer implements BlockEntityRenderer<CeilingFanBE, CeilingFanBERenderState> {
    // testing only
            /*var model = Minecraft.getInstance().getModelManager().getStandaloneModel(AdditionalModels.CEILING_FAN_BASE);
            if(model != null){
                submitNodeCollector.order(1)
                        .submitBlockModel(poseStack,RenderTypes.endGateway(),
                                List.of(model), BlockModelRenderState.EMPTY_TINTS,deco.lightCoords,
                                OverlayTexture.NO_OVERLAY,0);
            }*/
    @Override
    public CeilingFanBERenderState createRenderState() {
        return new CeilingFanBERenderState();
    }

    @Override
    public void extractRenderState(CeilingFanBE ceilingFan, CeilingFanBERenderState renderState, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        CeilingFanBERenderState.extractDataForRendering(ceilingFan,renderState);
    }

    @Override
    public void submit(CeilingFanBERenderState renderState, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState cameraRenderState) {
        poseStack.pushPose();
        var model = Minecraft.getInstance().getModelManager().getStandaloneModel(AdditionalModels.CEILING_FAN_BASE);
        if(model != null){
            submitNodeCollector.order(1)
                    .submitBlockModel(poseStack,Sheets.cutoutBlockItemSheet(),
                            List.of(model), BlockModelRenderState.EMPTY_TINTS,renderState.lightCoords,
                            OverlayTexture.NO_OVERLAY,0);
        }
        poseStack.popPose();
    }
}

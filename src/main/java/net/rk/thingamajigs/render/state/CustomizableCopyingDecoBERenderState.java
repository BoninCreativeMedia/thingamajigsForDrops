package net.rk.thingamajigs.render.state;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.CrashReportCategory;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.rk.thingamajigs.blockentity.CustomizableCopyingDecoBE;

public class CustomizableCopyingDecoBERenderState extends BlockEntityRenderState {
    public BlockState transformableState;
    public Vec3 offset;
    public Vec3 scale;
    public Vec3 rotation;
    public boolean shouldBeTranslucent;
    public boolean shouldBeCutout;
    public String renderType;
    public final BlockModelRenderState modelToRender = new BlockModelRenderState(){
    };

    public CustomizableCopyingDecoBERenderState(){
    }

    public static void extractDataForRendering(CustomizableCopyingDecoBE be, CustomizableCopyingDecoBERenderState renderState){
        renderState.blockPos = be.getBlockPos();
        renderState.blockEntityType = be.getType();
        renderState.lightCoords = be.getLevel() != null ? LightCoordsUtil.getLightCoords(be.getLevel(), be.getBlockPos()) : 15728880;
        renderState.offset = be.modelOffsets;
        renderState.scale = be.modelScale;
        renderState.rotation = be.modelRotations;
        renderState.shouldBeCutout = be.renderingMode.equals("cutout");
        renderState.shouldBeTranslucent = be.renderingMode.equals("translucent");
        renderState.transformableState = be.blockTypeToCopy;
        renderState.renderType = be.renderingMode;
        renderState.modelToRender.blockLightCoords = be.getLevel() != null ? LightCoordsUtil.getLightCoords(be.getLevel(), be.getBlockPos()) : 15728880;
    }

    @Override
    public void fillCrashReportCategory(CrashReportCategory category) {
        super.fillCrashReportCategory(category);
        category.setDetail("CustomCopyDecoBERenderType",this.renderType);
        category.setDetail("CustomCopyDecoBERenderedState",this.transformableState);
    }
}

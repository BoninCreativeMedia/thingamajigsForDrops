package net.rk.thingamajigs.render.state;

import net.minecraft.CrashReportCategory;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.item.DyeColor;
import net.rk.thingamajigs.block.custom.TubeManDeco;
import net.rk.thingamajigs.blockentity.TubeManDecoBE;

public class TubeManDecoBERenderState extends BlockEntityRenderState {
    public float yAngle;
    public DyeColor color;
    public float randomOffset;
    public boolean toggled;
    public String renderingType;

    public TubeManDecoBERenderState(){}

    public static void extractDataForRendering(TubeManDecoBE tubeManDeco, TubeManDecoBERenderState renderState){
        renderState.blockPos = tubeManDeco.getBlockPos();
        renderState.blockEntityType = tubeManDeco.getType();
        renderState.lightCoords = tubeManDeco.getLevel() != null ? LightCoordsUtil.getLightCoords(tubeManDeco.getLevel(), tubeManDeco.getBlockPos()) : 15728880;
        renderState.randomOffset = tubeManDeco.randomOffset;
        renderState.yAngle = tubeManDeco.yAngle;
        if(tubeManDeco.getBlockState().hasProperty(TubeManDeco.TOGGLED)){
            renderState.toggled = tubeManDeco.getBlockState().getValue(TubeManDeco.TOGGLED);
        }
        else{
            renderState.toggled = false;
        }
        renderState.renderingType = tubeManDeco.renderType;
        renderState.color = tubeManDeco.color;
    }

    @Override
    public void fillCrashReportCategory(CrashReportCategory category) {
        super.fillCrashReportCategory(category);
        category.setDetail("TubeManDecoBERenderStateYAngle",this.yAngle);
        category.setDetail("TubeManDecoBERenderStateColor",this.color);
        category.setDetail("TubeManDecoBERenderStateRandomOffset",this.randomOffset);
    }
}

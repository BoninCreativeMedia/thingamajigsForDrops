package net.rk.thingamajigs.render.state;

import net.minecraft.CrashReportCategory;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.util.LightCoordsUtil;
import net.rk.thingamajigs.block.custom.CeilingFan;
import net.rk.thingamajigs.blockentity.CeilingFanBE;

public class CeilingFanBERenderState extends BlockEntityRenderState {
    public float yAngle;
    public boolean reversed;
    public boolean canRotate;
    public String renderingType;

    public CeilingFanBERenderState(){

    }

    public static void extractDataForRendering(CeilingFanBE be, CeilingFanBERenderState renderState){
        renderState.blockPos = be.getBlockPos();
        renderState.blockEntityType = be.getType();
        renderState.lightCoords = be.getLevel() != null ? LightCoordsUtil.getLightCoords(be.getLevel(), be.getBlockPos()) : 15728880;
        renderState.yAngle = be.yAngle;
        renderState.reversed = be.reversed;
        if(be.getBlockState().hasProperty(CeilingFan.TOGGLED)){
            renderState.canRotate = be.getBlockState().getValue(CeilingFan.TOGGLED);
        }
        else{
            renderState.canRotate = false;
        }
        renderState.renderingType = be.renderMode;
    }

    @Override
    public void fillCrashReportCategory(CrashReportCategory category) {
        super.fillCrashReportCategory(category);
        category.setDetail("CeilingFanBERenderStateYAngle",this.yAngle);
        category.setDetail("CeilingFanBERenderStateReversed",this.reversed);
        category.setDetail("CeilingFanBERenderStateRenderType",this.renderingType);
    }
}

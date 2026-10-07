package net.rk.thingamajigs.render.state;

import net.minecraft.CrashReportCategory;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.item.DyeColor;
import net.rk.thingamajigs.blockentity.LaserLightBE;

public class LaserLightBERenderState extends BlockEntityRenderState {
    public DyeColor laserColorByDye;
    public int customColor;
    public float horizontalOscillation;
    public float verticalOscillation;
    public float horizontalOscillationMultiplier;
    public float verticalOscillationMultiplier;
    public int height;
    public float xRot;
    public float yRot;
    public float zRot;
    public long levelTime;
    public float partialTicks;

    public LaserLightBERenderState(){}

    public static void extractDataForRendering(LaserLightBE laserLight, LaserLightBERenderState renderState, float partialTicks){
        renderState.laserColorByDye = laserLight.laserColorByDye;
        renderState.customColor = laserLight.customColor;
        renderState.horizontalOscillation = laserLight.horizontalOscillation;
        renderState.horizontalOscillationMultiplier = laserLight.horizontalOscillationMultiplier;
        renderState.verticalOscillation = laserLight.verticalOscillation;
        renderState.verticalOscillationMultiplier = laserLight.verticalOscillationMultiplier;

        renderState.height = laserLight.height;
        renderState.xRot = laserLight.xRot;
        renderState.yRot = laserLight.yRot;
        renderState.zRot = laserLight.zRot;
        if(laserLight.getLevel() != null){
            renderState.levelTime = laserLight.getLevel().getGameTime();
        }
        else{
            renderState.levelTime = 1;
        }
        renderState.partialTicks = partialTicks;
    }

    @Override
    public void fillCrashReportCategory(CrashReportCategory category) {
        super.fillCrashReportCategory(category);
        category.setDetail("LaserLightBERenderStateLaserDyeColor",laserColorByDye);
        category.setDetail("LaserLightBERenderStateCustomColor",customColor);
        category.setDetail("LaserLightBERenderStateHorzOsc",horizontalOscillation);
        category.setDetail("LaserLightBERenderStateHorzOscMulti",horizontalOscillationMultiplier);
        category.setDetail("LaserLightBERenderStateVertOsc",verticalOscillation);
        category.setDetail("LaserLightBERenderStateVertOscMulti",verticalOscillationMultiplier);
    }
}

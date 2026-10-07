package net.rk.thingamajigs.render.state;

import net.minecraft.CrashReportCategory;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.state.BlockState;
import net.rk.thingamajigs.blockentity.LaserLightBE;

public class LaserLightBERenderState extends BlockEntityRenderState {
    public DyeColor laserColorByDye;
    public int customColor;
    public boolean useDyeColor;
    public float horizontalOscillation;
    public float verticalOscillation;
    public float horizontalOscillationMultiplier;
    public float verticalOscillationMultiplier;
    public int height;
    public float scale;
    public boolean translucent;
    public long levelTime;
    public float partialTicks;
    public BlockState blockState;
    public float interval;

    public LaserLightBERenderState(){}

    public static void extractDataForRendering(LaserLightBE laserLight, LaserLightBERenderState renderState, float partialTicks){
        renderState.blockPos = laserLight.getBlockPos();
        renderState.blockEntityType = laserLight.getType();
        renderState.lightCoords = 15728880;
        renderState.horizontalOscillation = laserLight.horizontalOscillation;
        renderState.horizontalOscillationMultiplier = laserLight.horizontalOscillationMultiplier;
        renderState.verticalOscillation = laserLight.verticalOscillation;
        renderState.verticalOscillationMultiplier = laserLight.verticalOscillationMultiplier;
        renderState.blockState = laserLight.getBlockState();

        if(laserLight.getLevel() != null){
            renderState.levelTime = laserLight.getLevel().getGameTime(); // get the current game time
            renderState.height = Mth.clamp(laserLight.height,1,laserLight.getLevel().getHeight()); // the beam should be able to go the world height
        }
        else{
            renderState.levelTime = 1; // just set the time to 1 if nothing else works
            renderState.height = Mth.clamp(laserLight.height,1,32); // if the level is for some reason null, limit the height here (even if a null level means nothing works)
        }
        renderState.partialTicks = partialTicks;
        renderState.interval = laserLight.movementUpdateInterval;

        renderState.customColor = laserLight.customColor;
        renderState.scale = Mth.clamp(laserLight.scale,0.01f,32.0f);
        renderState.translucent = laserLight.translucent;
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
        category.setDetail("LaserLightBERenderStateHeight",height);
        category.setDetail("LaserLightBERenderStateUseDyeColor",useDyeColor);
    }
}

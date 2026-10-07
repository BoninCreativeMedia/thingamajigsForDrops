package net.rk.thingamajigs.container.special;

import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.jspecify.annotations.Nullable;

public class LaserLightPictureInPictureState implements PictureInPictureRenderState {
    public int colorOfLaser;
    public int height;
    public float scale;
    public LaserLightPictureInPictureState(int color, int h, float s){
        colorOfLaser = color;
        height = h;
        scale = s;
    }
    @Override
    public int x0() {
        return 0;
    }

    @Override
    public int x1() {
        return 0;
    }

    @Override
    public int y0() {
        return 132;
    }

    @Override
    public int y1() {
        return 132;
    }

    @Override
    public float scale() {
        return 1.0f;
    }

    @Override
    public @Nullable ScreenRectangle scissorArea() {
        return new ScreenRectangle(170,30,132,132);
    }

    @Override
    public @Nullable ScreenRectangle bounds() {
        return new ScreenRectangle(new ScreenPosition(170,30),132,132);
    }
}

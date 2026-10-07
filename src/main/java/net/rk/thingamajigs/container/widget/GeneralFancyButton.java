package net.rk.thingamajigs.container.widget;

import com.mojang.blaze3d.platform.cursor.CursorTypes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.client.gui.widget.ExtendedButton;
import net.rk.thingamajigs.Thingamajigs;

public class GeneralFancyButton extends ExtendedButton {
    // key of order: enabled, disabled, enabledFocused, disabledFocused
    public static final WidgetSprites BUTTON_SPRITES = new WidgetSprites(
            Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"container/general/normal_button"),
            Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"container/general/disabled_button"),
            Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"container/general/pressed_selected_button"),
            Identifier.fromNamespaceAndPath(Thingamajigs.MODID,"container/general/selected_button")
    );
    public final float buttonClickSoundPitch;
    public final SoundEvent buttonClickSound;

    public GeneralFancyButton(int x, int y, int width, int height, Component message, OnPress onPress, CreateNarration createNarration) {
        super(x, y, width, height, message, onPress, createNarration);
        buttonClickSoundPitch = 1.0f;
        buttonClickSound = SoundEvents.UI_LOOM_SELECT_PATTERN;
    }

    public GeneralFancyButton(int x, int y, int width, int height, Component message, OnPress onPress, CreateNarration createNarration, float pitchOfSound) {
        super(x, y, width, height, message, onPress, createNarration);
        buttonClickSoundPitch = pitchOfSound;
        buttonClickSound = SoundEvents.UI_LOOM_SELECT_PATTERN;
    }

    public GeneralFancyButton(int x, int y, int width, int height, Component message, OnPress onPress, CreateNarration createNarration, float pitchOfSound, SoundEvent clickSound) {
        super(x, y, width, height, message, onPress, createNarration);
        buttonClickSoundPitch = pitchOfSound;
        buttonClickSound = clickSound;
    }

    @Override
    public void playDownSound(SoundManager soundManager) {
        soundManager.play(SimpleSoundInstance.forUI(buttonClickSound,buttonClickSoundPitch));
    }

    @Override
    public void extractContents(GuiGraphicsExtractor guiGraphicsExtractor, int i, int i1, float v) {
        Minecraft mc = Minecraft.getInstance();
        guiGraphicsExtractor.blitSprite(RenderPipelines.GUI_TEXTURED, BUTTON_SPRITES.get(this.active, this.isHoveredOrFocused()), this.getX(), this.getY(), this.getWidth(), this.getHeight());

        final FormattedText buttonText = mc.font.ellipsize(this.getMessage(), this.width - 6); // Remove 6 pixels so that the text is always contained within the button's borders
        guiGraphicsExtractor.centeredText(mc.font, Language.getInstance().getVisualOrder(buttonText), this.getX() + this.width / 2, this.getY() + (this.height - 8) / 2, getFGColor());

        if (this.isHovered())
            guiGraphicsExtractor.requestCursor(this.isActive() ? CursorTypes.POINTING_HAND : CursorTypes.NOT_ALLOWED);
    }
}

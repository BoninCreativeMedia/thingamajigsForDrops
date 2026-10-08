package net.rk.thingamajigs.container.screen;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Checkbox;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.client.gui.widget.ExtendedButton;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.container.LaserLightMenu;
import net.rk.thingamajigs.container.widget.GeneralFancyButton;
import net.rk.thingamajigs.network.data.UpdateLaserLightBEPayload;

public class LaserLightScreen extends AbstractContainerScreen<LaserLightMenu> {
    public ExtendedButton updateLaserLight;

    public ExtendedButton decHorzOsc;
    public ExtendedButton incHorzOsc;
    public ExtendedButton decHorzOscMulti;
    public ExtendedButton incHorzOscMulti;

    public ExtendedButton decVertOsc;
    public ExtendedButton incVertOsc;
    public ExtendedButton decVertOscMulti;
    public ExtendedButton incVertOscMulti;

    public GeneralFancyButton decMovementInterval;
    public GeneralFancyButton incMovementInterval;

    public GeneralFancyButton decScale;
    public GeneralFancyButton incScale;

    public GeneralFancyButton decHeight;
    public GeneralFancyButton incHeight;

    boolean translucentModeCopy = false;
    boolean isShiftPressed = false;

    public Checkbox translucentMode = Checkbox.builder(
            Component.translatable("checkbox.thingamajigs.laser_light.translucent_mode_toggle"),this.font)
            .onValueChange(new Checkbox.OnValueChange() {
                @Override
                public void onValueChange(Checkbox checkbox, boolean b) {
                    translucentModeCopy = b;
                    ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                            menu.laserLight.getBlockPos(),
                            menu.laserLight.horizontalOscillation,
                            menu.laserLight.horizontalOscillationMultiplier,
                            menu.laserLight.verticalOscillation,
                            menu.laserLight.verticalOscillationMultiplier,
                            menu.laserLight.movementUpdateInterval,
                            menu.laserLight.scale,
                            menu.customColorSetting,
                            menu.laserLight.height,
                            b
                    ));
                }
            })
            .selected(this.menu.translucentSetting)
            .build();

    public static final Identifier BG =
            Identifier.fromNamespaceAndPath(Thingamajigs.MODID, "textures/gui/laser_light_menu.png");

    public static final int leftButtonX = 17;
    public static final int rightButtonX = 79;
    public static final int horizontalOscY = 47;
    public static final int horizontalOscMultiY = 70;
    public static final int verticalOscY = 93;
    public static final int verticalOscMultiY = 116;

    @Override
    public boolean keyPressed(KeyEvent event) {
        isShiftPressed = event.hasShiftDown();
        return super.keyPressed(event);
    }

    public LaserLightScreen(LaserLightMenu menu, Inventory inventory, Component title) {
        super(menu, inventory,Component.translatable("screen.thingamajigs.laser_light.title").withStyle(ChatFormatting.WHITE),320,240);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }

    @Override
    public void init() {
        super.init();
        int buttonWidth = 58;
        int buttonHeight = 16;

        translucentMode.active = true;
        translucentMode.setX(this.leftPos + 170);
        translucentMode.setY(this.topPos + 201);

        decScale = new GeneralFancyButton(this.leftPos + leftButtonX, this.topPos + 139, buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.dec_scale"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale - (isShiftPressed ? 0.5f : 0.01f),
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.dec_scale"));
        incScale = new GeneralFancyButton(this.leftPos + rightButtonX, this.topPos + 139, buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.inc_scale"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale + (isShiftPressed ? 0.5f : 0.01f),
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.inc_scale"));

        decHeight = new GeneralFancyButton(this.leftPos + leftButtonX, this.topPos + 162, buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.dec_height"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height - 1,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.dec_height"));
        incHeight = new GeneralFancyButton(this.leftPos + rightButtonX, this.topPos + 162, buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.inc_height"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height + 1,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.inc_height"));

        decMovementInterval = new GeneralFancyButton(this.leftPos + leftButtonX, this.topPos + 185, buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.dec_interval"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval - (isShiftPressed ? 5.0f : 1.0f),
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.dec_interval"));
        incMovementInterval = new GeneralFancyButton(this.leftPos + rightButtonX, this.topPos + 185, buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.inc_interval"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval + (isShiftPressed ? 5.0f : 1.0f),
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.inc_interval"));

        updateLaserLight = new GeneralFancyButton(this.leftPos + 170, this.topPos + 174, buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.general.update"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height,
                    translucentModeCopy
            ));
        }, supplier -> Component.translatable("button.thingamajigs.general.update"),
                1.0f,SoundEvents.UI_LOOM_TAKE_RESULT);
        // horizontal oscillation
        decHorzOsc = new GeneralFancyButton(this.leftPos + leftButtonX, this.topPos + horizontalOscY, buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.dec_hosc"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation - 1.0f,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.dec_hosc"));
        incHorzOsc = new GeneralFancyButton(this.leftPos + rightButtonX, decHorzOsc.getY(), buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.inc_hosc"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation + 1.0f,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.inc_hosc"));
        // horizontal oscillation multiplier
        decHorzOscMulti = new GeneralFancyButton(this.leftPos + leftButtonX, this.topPos + horizontalOscMultiY, buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.dec_hosc_multi"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier - 1.0f,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.dec_hosc_multi"));
        incHorzOscMulti = new GeneralFancyButton(this.leftPos + rightButtonX, decHorzOscMulti.getY(), buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.inc_hosc_multi"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier + 1.0f,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.inc_hosc_multi"));
        // vertical oscillation
        decVertOsc = new GeneralFancyButton(this.leftPos + leftButtonX, this.topPos + verticalOscY, buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.dec_vosc"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation - 1.0f,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.dec_vosc"));
        incVertOsc = new GeneralFancyButton(this.leftPos + rightButtonX, decVertOsc.getY(), buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.inc_vosc"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation + 1.0f,
                    menu.laserLight.verticalOscillationMultiplier,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.inc_vosc"));
        // vertical oscillation multiplier
        decVertOscMulti = new GeneralFancyButton(this.leftPos + leftButtonX, this.topPos + verticalOscMultiY, buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.dec_vosc_multi"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier - 1.0f,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.dec_vosc_multi"));
        incVertOscMulti = new GeneralFancyButton(this.leftPos + rightButtonX, decVertOscMulti.getY(), buttonWidth, buttonHeight,
                Component.translatable("button.thingamajigs.laser_light.inc_vosc_multi"), button -> {
            ClientPacketDistributor.sendToServer(new UpdateLaserLightBEPayload(
                    menu.laserLight.getBlockPos(),
                    menu.laserLight.horizontalOscillation,
                    menu.laserLight.horizontalOscillationMultiplier,
                    menu.laserLight.verticalOscillation,
                    menu.laserLight.verticalOscillationMultiplier + 1.0f,
                    menu.laserLight.movementUpdateInterval,
                    menu.laserLight.scale,
                    menu.customColorSetting,
                    menu.laserLight.height,
                    menu.translucentSetting
            ));
        }, supplier -> Component.translatable("button.thingamajigs.laser_light.inc_vosc_multi"));
        //
        addRenderableWidget(updateLaserLight);
        // horizontal
        addRenderableWidget(decHorzOsc);
        addRenderableWidget(incHorzOsc);
        addRenderableWidget(decHorzOscMulti);
        addRenderableWidget(incHorzOscMulti);
        // vertical
        addRenderableWidget(decVertOsc);
        addRenderableWidget(incVertOsc);
        addRenderableWidget(decVertOscMulti);
        addRenderableWidget(incVertOscMulti);
        // scale
        addRenderableWidget(decScale);
        addRenderableWidget(incScale);
        // movement
        addRenderableWidget(decMovementInterval);
        addRenderableWidget(incMovementInterval);
        // height
        addRenderableWidget(decHeight);
        addRenderableWidget(incHeight);
        // checkboxes
        addRenderableWidget(translucentMode);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        graphics.blit(RenderPipelines.GUI_TEXTURED,BG, x, y, 0, 0,
                imageWidth, imageHeight, 320, 240);

        int red = ARGB.red(menu.customColorSetting);
        int green = ARGB.green(menu.customColorSetting);
        int blue = ARGB.blue(menu.customColorSetting);
        int alpha = 255;

        graphics.blit(RenderPipelines.GUI_TEXTURED,Identifier.fromNamespaceAndPath(Thingamajigs.MODID,
                        "textures/gui/sprites/container/general/normal_button.png"),
                this.leftPos + 160,this.topPos + 18,
                18,18,
                128,96,
                18,18,
                18,18,
                ARGB.color(255,255,255,255));

        graphics.pose().pushMatrix();
        graphics.pose().shearX(-0.35f);
        // what the laser color will look like when opaque
        graphics.blit(RenderPipelines.GUI_TEXTURED,Identifier.fromNamespaceAndPath(Thingamajigs.MODID,
                        "textures/gui/sprites/container/general/selected_button.png"),
                this.leftPos + 200,this.topPos + 30,
                18,18,
                64,64,
                18,18,
                18,18,
                ARGB.color(alpha,red,green,blue));
        // what the laser color will look like when translucent
        graphics.blit(RenderPipelines.GUI_TEXTURED,Identifier.fromNamespaceAndPath(Thingamajigs.MODID,
                        "textures/gui/sprites/container/general/selected_button.png"),
                this.leftPos + 280,this.topPos + 72,
                18,18,
                32,32,
                18,18,
                18,18,
                ARGB.color(25,red,green,blue));
        // what the laser color would look like against any transparency type
        graphics.blit(RenderPipelines.GUI_TEXTURED,Identifier.fromNamespaceAndPath(Thingamajigs.MODID,
                        "textures/gui/sprites/container/general/pressed_selected_button.png"),
                this.leftPos + 280,this.topPos + 40,
                18,18,
                16,16,
                18,18,
                18,18,
                ARGB.color(Mth.clamp(Mth.sin(Util.getMillis() / 3600.0f),0,255),menu.customColorSetting));
        graphics.pose().popMatrix();
    }

    @Override
    public void extractLabels(GuiGraphicsExtractor graphics, int xm, int ym) {
        graphics.text(this.font, this.title, this.titleLabelX, this.titleLabelY, -12566464, false);
        // color label
        graphics.text(this.font,
                Component.translatable("label.screen.thingamajigs.laser_light.color",
                        String.valueOf(this.menu.customColorSetting)),
                this.titleLabelX + 170, this.titleLabelY + 120,
                DyeColor.WHITE.getTextureDiffuseColor(), false);
        // translucent label
        graphics.text(this.font,
                Component.translatable("label.screen.thingamajigs.laser_light.translucent",
                        String.valueOf(this.menu.translucentSetting)),
                this.titleLabelX + 170, this.titleLabelY + 130,
                DyeColor.WHITE.getTextureDiffuseColor(), false);
        if(this.menu.laserLight != null){
            // interval label
            graphics.text(this.font,
                    Component.translatable("label.screen.thingamajigs.laser_light.interval",
                            String.valueOf(this.menu.laserLight.movementUpdateInterval)),
                    this.titleLabelX + 170, this.titleLabelY + 140,
                    DyeColor.WHITE.getTextureDiffuseColor(), false);
            // text scaling
            graphics.pose().pushMatrix();
            graphics.pose().scale(0.7f);
            // oscillations label
            graphics.text(this.font,
                    Component.translatable("label.screen.thingamajigs.laser_light.oscillations",
                            String.valueOf(this.menu.laserLight.horizontalOscillation),
                            String.valueOf(this.menu.laserLight.horizontalOscillationMultiplier),
                            String.valueOf(this.menu.laserLight.verticalOscillation),
                            String.valueOf(this.menu.laserLight.verticalOscillationMultiplier)),
                    this.titleLabelX + 200, this.titleLabelY + 220,
                    DyeColor.WHITE.getTextureDiffuseColor(), false);
            // height and scale label
            graphics.text(this.font,
                    Component.translatable("label.screen.thingamajigs.laser_light.height_scale",
                            String.valueOf(this.menu.laserLight.height),
                            String.valueOf(this.menu.laserLight.scale)),
                    this.titleLabelX + 200, this.titleLabelY + 230,
                    DyeColor.WHITE.getTextureDiffuseColor(), false);
            graphics.pose().popMatrix();
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractRenderState(graphics, mouseX, mouseY, a);
        graphics.pose().pushMatrix();
        graphics.pose().shearX(0.5f);
        graphics.pose().popMatrix();
    }
}

package net.rk.thingamajigs.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.rk.thingamajigs.container.LaserLightMenu;
import org.jspecify.annotations.Nullable;

public class LaserLightBE extends BlockEntity implements MenuProvider {
    public int customColor = DyeColor.WHITE.getFireworkColor();
    public int height = 3;
    public float scale = 0.25f;
    public float horizontalOscillation = 0.0f;
    public float verticalOscillation = 0.0f;
    public float horizontalOscillationMultiplier = 0.0f;
    public float verticalOscillationMultiplier = 0.0f;
    public boolean translucent = false;
    public float movementUpdateInterval = 9024.0f;

    public LaserLightBE(BlockPos worldPosition, BlockState blockState) {
        super(TBlockEntity.LASER_LIGHT_BE.get(), worldPosition, blockState);
    }

    public void updateBlock(){
        this.setChanged();
        if(this.getLevel() != null) {
            BlockState bs2 = this.getLevel().getBlockState(this.getBlockPos());
            this.getLevel().sendBlockUpdated(this.getBlockPos(), bs2, bs2, 3);
        }
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void handleUpdateTag(ValueInput input) {
        this.loadAdditional(input);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithFullMetadata(registries);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("custom_laser_color",customColor);
        output.putBoolean("translucent",translucent);
        output.putFloat("update_interval",Mth.clamp(movementUpdateInterval,1024.0f,32767.0f));

        output.putInt("height",Mth.clamp(height,1,32767));
        output.putFloat("horz_osc",horizontalOscillation);
        output.putFloat("vert_osc",verticalOscillation);
        output.putFloat("horz_osc_multi",horizontalOscillationMultiplier);
        output.putFloat("vert_osc_multi",verticalOscillationMultiplier);
        output.putFloat("scale",Mth.clamp(scale,0.01f,32.0f));
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        customColor = input.getIntOr("custom_laser_color", DyeColor.WHITE.getTextureDiffuseColor());
        translucent = input.getBooleanOr("translucent",false);
        movementUpdateInterval = Mth.clamp(input.getFloatOr("update_interval",9024.0f),1024.0f,32767.0f);

        height = Mth.clamp(input.getIntOr("height",3),1,32767);
        horizontalOscillation = input.getFloatOr("horz_osc", 0.0f);
        verticalOscillation = input.getFloatOr("vert_osc", 0.0f);
        horizontalOscillationMultiplier = input.getFloatOr("horz_osc_multi", 0.0f);
        verticalOscillationMultiplier = input.getFloatOr("vert_osc_multi", 0.0f);
        scale = Mth.clamp(input.getFloatOr("scale",0.25f),0.01f,32.0f);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("screen.thingamajigs.laser_light.title");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int i, Inventory inventory, Player player) {
        return new LaserLightMenu(i,inventory,this);
    }
}

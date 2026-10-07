package net.rk.thingamajigs.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class LaserLightBE extends BlockEntity {
    public DyeColor laserColorByDye = DyeColor.WHITE;
    public int customColor = DyeColor.WHITE.getFireworkColor();
    public float xRot = 0.0f;
    public float yRot = 0.0f;
    public float zRot = 0.0f;
    public int height = 3;
    public float horizontalOscillation = 0.0f;
    public float verticalOscillation = 0.0f;
    public float horizontalOscillationMultiplier = 0.0f;
    public float verticalOscillationMultiplier = 0.0f;
    public String renderType = "default";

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
        output.putInt("dye_laser_color",laserColorByDye.getId());
        output.putInt("custom_laser_color",customColor);

        output.putInt("height",height);
        output.putFloat("x_rot",xRot);
        output.putFloat("y_rot",yRot);
        output.putFloat("z_rot",zRot);
        output.putFloat("horz_osc",horizontalOscillation);
        output.putFloat("vert_osc",verticalOscillation);
        output.putFloat("horz_osc_multi",horizontalOscillationMultiplier);
        output.putFloat("vert_osc_multi",verticalOscillationMultiplier);

        output.putString("render_type",renderType);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        laserColorByDye = DyeColor.byId(input.getIntOr("dye_laser_color", DyeColor.WHITE.getId()));
        customColor = input.getIntOr("custom_laser_color", DyeColor.WHITE.getTextureDiffuseColor());

        height = input.getIntOr("height",3);
        xRot = input.getFloatOr("x_rot",0.0f);
        yRot = input.getFloatOr("y_rot",0.0f);
        zRot = input.getFloatOr("z_rot",0.0f);
        horizontalOscillation = input.getFloatOr("horz_osc", 0.0f);
        verticalOscillation = input.getFloatOr("vert_osc", 0.0f);
        horizontalOscillationMultiplier = input.getFloatOr("horz_osc_multi", 0.0f);
        verticalOscillationMultiplier = input.getFloatOr("vert_osc_multi", 0.0f);

        renderType = input.getStringOr("render_type","default");
    }
}

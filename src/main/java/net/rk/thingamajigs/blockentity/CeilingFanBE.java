package net.rk.thingamajigs.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.rk.thingamajigs.block.custom.CeilingFan;

public class CeilingFanBE extends BlockEntity {
    public float yAngle = 0.0f;
    public boolean reversed = false;
    public String renderMode = "default";

    public CeilingFanBE(BlockPos pos, BlockState blockState) {
        super(TBlockEntity.CEILING_FAN_BE.get(), pos, blockState);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putFloat("y_angle",yAngle);
        output.putBoolean("reversed",reversed);
        output.putString("render_mode",renderMode);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        yAngle = input.getFloatOr("y_angle",0.0f);
        reversed = input.getBooleanOr("reversed",false);
        renderMode = input.getStringOr("render_mode",renderMode);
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
    public CompoundTag getUpdateTag(HolderLookup.Provider prov) {
        return this.saveWithFullMetadata(prov);
    }

    public static void clientTick(Level level, BlockPos pos, BlockState blockState, CeilingFanBE be){
        // weird crashes were happening here (in-production), so a check was added
        if(level.getBlockState(pos).getBlock() instanceof CeilingFan && level.getBlockState(pos).hasProperty(CeilingFan.TOGGLED)) {
            if (level.getBlockState(pos).getValue(CeilingFan.TOGGLED)) {
                be.yAngle += 1.7f;
                be.yAngle = Mth.clamp(be.yAngle, 0.0f, 360.0f);
                if (be.yAngle >= 360.0f) {
                    be.yAngle = 0.0f;
                }
            } else {
                be.yAngle = 0.0f;
            }
        }
        else{
            be.yAngle = 0.0f;
        }
    }
}

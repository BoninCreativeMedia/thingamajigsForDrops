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
import net.rk.thingamajigs.Utility;

public class TubeManDecoBE extends BlockEntity {
    public float yAngle = 0.0f;
    public DyeColor color = DyeColor.WHITE;
    public float randomOffset = 0.0f;
    public String renderType = "default";

    public TubeManDecoBE(BlockPos pos, BlockState blockState) {
        super(TBlockEntity.TUBE_MAN_DECO_BE.get(), pos, blockState);
        randomOffset = Utility.nextFloatBetweenInclusive(2.11f,3.29f);
    }

    public float getRandomOffset(){
        return this.randomOffset;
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
        output.putFloat("y_angle",yAngle);
        output.putInt("color",color.getId());
        output.putFloat("random_offset",randomOffset);
        output.putString("render_type",renderType);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        yAngle = input.getFloatOr("y_angle",0f);
        color = DyeColor.byId(input.getIntOr("color",DyeColor.WHITE.getId()));
        randomOffset = input.getFloatOr("random_offset",0f);
        renderType = input.getStringOr("render_type","default");
    }
}

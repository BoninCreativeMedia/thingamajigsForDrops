package net.rk.thingamajigs.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.model.data.ModelData;
import net.rk.thingamajigs.block.custom.CustomizableCopyingDeco;

import static net.minecraft.world.level.block.Block.UPDATE_CLIENTS;
import static net.minecraft.world.level.block.Block.UPDATE_NEIGHBORS;

public class CustomizableCopyingDecoBE extends BlockEntity {
    public BlockState blockTypeToCopy = Blocks.AIR.defaultBlockState();
    public Vec3 modelRotations = new Vec3(0D, 0D, 0D);
    public Vec3 modelOffsets = new Vec3(0D, 0D, 0D);
    public Vec3 modelScale = new Vec3(1.0D, 1.0D, 1.0D);
    public String renderingMode = "solid";

    enum ModelRenderingMode implements StringRepresentable {
        SOLID("solid"),
        CUTOUT("cutout"),
        TRANSLUCENT("translucent");

        private String name;

        ModelRenderingMode(String name) {
            this.name = name;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }

    public CustomizableCopyingDecoBE(BlockPos pos, BlockState state) {
        super(TBlockEntity.CUSTOMIZABLE_COPYING_DECO_BE.get(), pos, state);
    }

    @Override
    public ModelData getModelData() {
        return ModelData.builder().with(CustomizableCopyingDeco.BLOCKSTATE_ID, blockTypeToCopy).build();
    }

    public void updateBlock() {
        this.setChanged();
        if (level != null) {
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), UPDATE_CLIENTS + UPDATE_NEIGHBORS);
        }
    }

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
    public void onDataPacket(Connection net, ValueInput valueInput) {
        super.onDataPacket(net, valueInput);
        if(level.isClientSide()){
            level.sendBlockUpdated(getBlockPos(), getBlockState(), getBlockState(), 3);
        }
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        blockTypeToCopy = input.read("blockState",BlockState.CODEC).orElse(Blocks.AIR.defaultBlockState());
        renderingMode = input.getStringOr("rendering_mode","solid");
        modelScale = new Vec3(
                input.getDoubleOr("model_scale_x",0D),
                input.getDoubleOr("model_scale_y",0D),
                input.getDoubleOr("model_scale_z",0D));
        modelRotations = new Vec3(
                input.getDoubleOr("model_rotation_x",0D),
                input.getDoubleOr("model_rotation_y",0D),
                input.getDoubleOr("model_rotation_z",0D));
        modelOffsets = new Vec3(
                input.getDoubleOr("model_offset_x",0D),
                input.getDoubleOr("model_offset_y",0D),
                input.getDoubleOr("model_offset_z",0D));
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        if(blockTypeToCopy != null){
            output.store("blockState",BlockState.CODEC,this.blockTypeToCopy);
        }
        output.putString("rendering_mode",renderingMode);
        output.putDouble("model_scale_x", modelScale.x);
        output.putDouble("model_scale_y", modelScale.y);
        output.putDouble("model_scale_z", modelScale.z);

        output.putDouble("model_rotation_x", modelRotations.x);
        output.putDouble("model_rotation_y", modelRotations.y);
        output.putDouble("model_rotation_z", modelRotations.z);

        output.putDouble("model_offset_x", modelOffsets.x);
        output.putDouble("model_offset_y", modelOffsets.y);
        output.putDouble("model_offset_z", modelOffsets.z);
    }
}

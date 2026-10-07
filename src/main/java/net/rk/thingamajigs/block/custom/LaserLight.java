package net.rk.thingamajigs.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.rk.thingamajigs.blockentity.LaserLightBE;
import net.rk.thingamajigs.blockentity.TBlockEntity;
import org.jspecify.annotations.Nullable;

public class LaserLight extends BaseEntityBlock {
    public MapCodec<LaserLight> CODEC = simpleCodec(LaserLight::new);
    public static final EnumProperty<Direction> FACING = BlockStateProperties.FACING;
    public LaserLight(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        LaserLightBE laserLight = (LaserLightBE)level.getBlockEntity(pos);
        if(level.isClientSide()){
            if(laserLight instanceof LaserLightBE){
                if(player.getItemInHand(hand).has(DataComponents.DYE)){
                    player.playSound(SoundEvents.DYE_USE);
                    return InteractionResult.SUCCESS;
                }
            }
        }
        else{
            if(laserLight instanceof LaserLightBE){
                if(player.getItemInHand(hand).has(DataComponents.DYE)){
                    laserLight.laserColorByDye = player.get(DataComponents.DYE);
                    laserLight.updateBlock();
                    return InteractionResult.SUCCESS_SERVER;
                }
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
    }

    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getNearestLookingDirection().getOpposite());
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new LaserLightBE(blockPos,blockState);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        return createTickerHelper(type,TBlockEntity.LASER_LIGHT_BE.get(),
                level.isClientSide() ? null : LaserLightBE::serverTick);
    }
}

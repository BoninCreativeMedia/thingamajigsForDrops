package net.rk.thingamajigs.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

import java.util.stream.Stream;

public class TableBlock extends Block implements SimpleWaterloggedBlock {
    public static final MapCodec<TableBlock> CTB_CODEC = net.minecraft.world.level.block.Block.simpleCodec(TableBlock::new);
    @Override
    public MapCodec<TableBlock> codec() {return CTB_CODEC;}

    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public static final BooleanProperty NORTH = BooleanProperty.create("north");
    public static final BooleanProperty SOUTH = BooleanProperty.create("south");
    public static final BooleanProperty EAST = BooleanProperty.create("east");
    public static final BooleanProperty WEST = BooleanProperty.create("west");

    // shapes
    public static final VoxelShape TOP = net.minecraft.world.level.block.Block.box(0,14,0,16,16, 16);


    public static final VoxelShape NORTH_CORNER =
            Shapes.join(net.minecraft.world.level.block.Block.box(0, 14, 0, 16, 16, 16),
                    net.minecraft.world.level.block.Block.box(0, 0, 0, 2, 14, 2), BooleanOp.OR);
    public static final VoxelShape EAST_CORNER =
            Shapes.join(net.minecraft.world.level.block.Block.box(14, 0, 0, 16, 14, 2),
                    net.minecraft.world.level.block.Block.box(0, 14, 0, 16, 16, 16), BooleanOp.OR);
    public static final VoxelShape SOUTH_CORNER =
            Shapes.join(net.minecraft.world.level.block.Block.box(14, 0, 14, 16, 14, 16),
                    net.minecraft.world.level.block.Block.box(0, 14, 0, 16, 16, 16), BooleanOp.OR);
    public static final VoxelShape WEST_CORNER = Shapes.join(net.minecraft.world.level.block.Block.box(0, 0, 14, 2, 14, 16),
            net.minecraft.world.level.block.Block.box(0, 14, 0, 16, 16, 16), BooleanOp.OR);


    /*
        ->W
    */
    public static final VoxelShape NORTH_EDGE = Stream.of(
            net.minecraft.world.level.block.Block.box(0, 0, 0, 2, 14, 2),
            net.minecraft.world.level.block.Block.box(0, 0, 14, 2, 14, 16),
            net.minecraft.world.level.block.Block.box(0, 14, 0, 16, 16, 16)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();

    /*
        d
        N
    */
    public static final VoxelShape EAST_EDGE = Stream.of(
            net.minecraft.world.level.block.Block.box(14, 0, 0, 16, 14, 2),
            net.minecraft.world.level.block.Block.box(0, 0, 0, 2, 14, 2),
            net.minecraft.world.level.block.Block.box(0, 14, 0, 16, 16, 16)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();

    /*
       E<-
    */
    public static final VoxelShape SOUTH_EDGE = Stream.of(
            net.minecraft.world.level.block.Block.box(14, 0, 14, 16, 14, 16),
            net.minecraft.world.level.block.Block.box(14, 0, 0, 16, 14, 2),
            net.minecraft.world.level.block.Block.box(0, 14, 0, 16, 16, 16)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();

    /*  S
        ^
    */
    public static final VoxelShape WEST_EDGE = Stream.of(
            net.minecraft.world.level.block.Block.box(0, 0, 14, 2, 14, 16),
            net.minecraft.world.level.block.Block.box(14, 0, 14, 16, 14, 16),
            net.minecraft.world.level.block.Block.box(0, 14, 0, 16, 16, 16)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();

    public static final VoxelShape NORTH_SOUTH_EDGE = Shapes.join(NORTH_EDGE,SOUTH_EDGE,BooleanOp.OR);
    public static final VoxelShape EAST_WEST_EDGE = Shapes.join(EAST_EDGE,WEST_EDGE,BooleanOp.OR);

    public static final VoxelShape ALL = Stream.of(
            Block.box(0, 14, 0, 16, 16, 16),
            Block.box(0, 0, 0, 2, 14, 2),
            Block.box(14, 0, 0, 16, 14, 2),
            Block.box(0, 0, 14, 2, 14, 16),
            Block.box(14, 0, 14, 16, 14, 16)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();

    public TableBlock(BlockBehaviour.Properties p) {
        super(p.noOcclusion());
        this.registerDefaultState(this.getStateDefinition().any()
                .setValue(NORTH,false)
                .setValue(SOUTH,false)
                .setValue(EAST,false)
                .setValue(WEST,false)
                .setValue(WATERLOGGED, false));
    }

    @SuppressWarnings("deprecated")
    @Override
    public VoxelShape getShape(BlockState bs, BlockGetter bg, BlockPos bp, CollisionContext cc) {
        boolean n = bs.getValue(NORTH);
        boolean e = bs.getValue(EAST);
        boolean s = bs.getValue(SOUTH);
        boolean w = bs.getValue(WEST);

        // none
        if(!n && !e && !s && !w){
            return TableBlock.ALL;
        }
        else{
            if(n && !e && !s && !w){
                return WEST_EDGE; // 270deg -> 2 legs
            }
            else if(!n && e && !s && !w){
                return NORTH_EDGE; // 0deg -> 2 legs
            }
            else if(!n && !e && s && !w){
                return EAST_EDGE; // 90deg -> 2 legs
            }
            else if(!n && !e && !s && w){
                return SOUTH_EDGE; // 180deg -> 2 legs
            }
            else{
                if(n && e && !s && !w){
                    return WEST_CORNER;
                }
                else if(!n && e && s && !w){
                    return NORTH_CORNER;
                }
                else if(!n && !e && s && w){
                    return EAST_CORNER;
                }
                else if(n && !e && !s && w){
                    return SOUTH_CORNER;
                }
                else{
                    return TOP; // all other cases are middle pieces
                }
            }
        }
    }


    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction directionToNeighbour, BlockPos neighbourPos, BlockState neighbourState, RandomSource random) {
        boolean n = level.getBlockState(pos.north()).getBlock() == this;
        boolean s = level.getBlockState(pos.south()).getBlock() == this;
        boolean e = level.getBlockState(pos.east()).getBlock() == this;
        boolean w = level.getBlockState(pos.west()).getBlock() == this;
        return state.setValue(NORTH,n).setValue(SOUTH,s).setValue(EAST,e).setValue(WEST,w);
    }


    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        FluidState fluidState = context.getLevel().getFluidState(context.getClickedPos());
        return this.defaultBlockState().setValue(WATERLOGGED, fluidState.getType() == Fluids.WATER);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(NORTH,SOUTH,EAST,WEST,WATERLOGGED);
    }
}

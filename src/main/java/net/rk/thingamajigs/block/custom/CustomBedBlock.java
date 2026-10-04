package net.rk.thingamajigs.block.custom;

import com.mojang.math.OctahedralGroup;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.rk.thingamajigs.block.TBlocks;

import java.util.stream.Stream;

public class CustomBedBlock extends BedBlock {
    public static final VoxelShape COMMON_SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 6.0D, 32.0D);
    public static final VoxelShape NORTH_SHAPE = Stream.of(
            Block.box(0, 2, 0, 16, 6, 16),
            Block.box(0, 2, 16, 16, 6, 32),
            Block.box(1, 6, 23, 15, 8, 31),
            Block.box(0, 0, 0, 3, 2, 3),
            Block.box(13, 0, 0, 16, 2, 3),
            Block.box(13, 0, 29, 16, 2, 32),
            Block.box(0, 0, 29, 3, 2, 32)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
    public static final VoxelShape SOUTH_SHAPE = Stream.of(
            Block.box(0, 2, 0, 16, 6, 16),
            Block.box(0, 2, -16, 16, 6, 0),
            Block.box(1, 6, -15, 15, 8, -7),
            Block.box(13, 0, 13, 16, 2, 16),
            Block.box(0, 0, 13, 3, 2, 16),
            Block.box(0, 0, -16, 3, 2, -13),
            Block.box(13, 0, -16, 16, 2, -13)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
    public static final VoxelShape EAST_SHAPE = Stream.of(
            Block.box(0, 2, 0, 16, 6, 16),
            Block.box(-16, 2, 0, 0, 6, 16),
            Block.box(-15, 6, 1, -7, 8, 15),
            Block.box(13, 0, 0, 16, 2, 3),
            Block.box(13, 0, 13, 16, 2, 16),
            Block.box(-16, 0, 13, -13, 2, 16),
            Block.box(-16, 0, 0, -13, 2, 3)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
    public static final VoxelShape WEST_SHAPE = Stream.of(
            Block.box(0, 2, 0, 16, 6, 16),
            Block.box(16, 2, 0, 32, 6, 16),
            Block.box(23, 6, 1, 31, 8, 15),
            Block.box(0, 0, 13, 3, 2, 16),
            Block.box(0, 0, 0, 3, 2, 3),
            Block.box(29, 0, 0, 32, 2, 3),
            Block.box(29, 0, 13, 32, 2, 16)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();

    public static final VoxelShape NORTH_HEAD = Stream.of(
            Block.box(0, 2, 0, 16, 6, 16),
            Stream.of(
                    Block.box(16, 7, 3, 17, 8, 8),
                    Block.box(-1, 7, 3, 0, 8, 8),
                    Block.box(-1, 7, -1, 0, 8, 2),
                    Block.box(16, 7, -1, 17, 8, 2),
                    Block.box(16, 3, 8, 17, 9, 9),
                    Block.box(16, 3, 2, 17, 9, 3),
                    Block.box(-1, 3, 8, 0, 9, 9),
                    Block.box(-1, 3, 2, 0, 9, 3)
            ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
            Shapes.join(Block.box(13, 0, 13, 16, 2, 16), Block.box(0, 0, 13, 3, 2, 16), BooleanOp.OR),
            Block.box(2, 6, 9, 14, 7, 14)
            ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
    public static final VoxelShape EAST_HEAD = Shapes.rotate(NORTH_HEAD, OctahedralGroup.BLOCK_ROT_Y_90);
    public static final VoxelShape SOUTH_HEAD = Shapes.rotate(NORTH_HEAD, OctahedralGroup.BLOCK_ROT_Y_180);
    public static final VoxelShape WEST_HEAD = Shapes.rotate(NORTH_HEAD, OctahedralGroup.BLOCK_ROT_Y_270);

    public static final VoxelShape NORTH_FEET = Stream.of(
            Block.box(0, 2, 0, 16, 6, 16),
            Block.box(6, 2, -2, 10, 7, -1),
            Stream.of(
                    Block.box(-1, 7, 1, 0, 8, 6),
                    Block.box(16, 7, 1, 17, 8, 6),
                    Block.box(16, 7, 7, 17, 8, 12),
                    Block.box(-1, 7, 7, 0, 8, 12),
                    Block.box(16, 7, 13, 17, 8, 16),
                    Block.box(-1, 7, 13, 0, 8, 16),
                    Block.box(12, 5, -1, 15, 7, 0),
                    Block.box(1, 5, -1, 4, 7, 0),
                    Block.box(5, 4, -1, 11, 8, 0),
                    Block.box(4, 3, -1, 5, 9, 0),
                    Block.box(11, 3, -1, 12, 9, 0),
                    Block.box(6, 7, -2, 10, 8, -1),
                    Block.box(15, 3, -1, 16, 9, 0),
                    Block.box(0, 3, -1, 1, 9, 0),
                    Block.box(16, 3, 12, 17, 9, 13),
                    Block.box(16, 3, 6, 17, 9, 7),
                    Block.box(16, 3, 0, 17, 9, 1),
                    Block.box(-1, 3, 12, 0, 9, 13),
                    Block.box(-1, 3, 6, 0, 9, 7),
                    Block.box(-1, 3, 0, 0, 9, 1)
            ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get(),
            Shapes.join(Block.box(0, 0, 0, 3, 2, 3), Block.box(13, 0, 0, 16, 2, 3), BooleanOp.OR)
            ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();

    public static final VoxelShape EAST_FEET = Shapes.rotate(NORTH_FEET, OctahedralGroup.BLOCK_ROT_Y_90);
    public static final VoxelShape SOUTH_FEET = Shapes.rotate(NORTH_FEET, OctahedralGroup.BLOCK_ROT_Y_180);
    public static final VoxelShape WEST_FEET = Shapes.rotate(NORTH_FEET, OctahedralGroup.BLOCK_ROT_Y_270);

    public static final VoxelShape NORTH_ELECTRIC_SHAPE = Stream.of(
            Block.box(0, 7, -4, 16, 10, 6),
            Block.box(-1, 6, -5, 0, 13, 8),
            Block.box(16, 6, -5, 17, 13, 8),
            Block.box(-1, 3, -6, 17, 15, -5),
            Block.box(-0.00999999999999801, 5, 22, 15.99, 15, 23),
            Block.box(-2, 8, 1, -1, 12, 8),
            Block.box(-2, 9, -3, -1, 13, -1),
            Block.box(1, 1, -2, 15, 2, -1),
            Block.box(1, 1, 17, 15, 2, 18),
            Block.box(0, 0, -3, 1, 3, 0),
            Block.box(15, 0, -3, 16, 3, 0),
            Block.box(15, 0, 16, 16, 3, 19),
            Block.box(0, 0, 16, 1, 3, 19),
            Block.box(7, 2, -4, 9, 4, 24),
            Block.box(5, 1, 0, 7, 5, 2),
            Block.box(9, 1, 0, 11, 5, 2),
            Block.box(9, 1, 14, 11, 5, 16),
            Block.box(5, 1, 14, 7, 5, 16),
            Block.box(4, 5, 0, 12, 6, 17),
            Block.box(13, 3, 23, 14, 11, 24),
            Block.box(7, 2, 24, 14, 4, 25),
            Block.box(12, 11, 23, 15, 12, 24),
            Block.box(0, 7, 6, 16, 9, 11),
            Block.box(0, 6, 11, 16, 8, 13),
            Block.box(0, 7, 13, 16, 9, 15),
            Block.box(0, 9, 15, 16, 13, 17),
            Block.box(0, 12, 17, 16, 16, 21),
            Block.box(16, 4, 10, 17, 12, 22),
            Block.box(-1, 4, 10, 0, 12, 22),
            Block.box(16, 12, 17, 17, 15, 24),
            Block.box(-1, 12, 17, 0, 15, 24)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
    public static final VoxelShape EAST_ELECTRIC_SHAPE = Stream.of(
            Block.box(10, 7, 0, 20, 10, 16),
            Block.box(8, 6, -1, 21, 13, 0),
            Block.box(8, 6, 16, 21, 13, 17),
            Block.box(21, 3, -1, 22, 15, 17),
            Block.box(-7, 5, -0.00999999999999801, -6, 15, 15.99),
            Block.box(8, 8, -2, 15, 12, -1),
            Block.box(17, 9, -2, 19, 13, -1),
            Block.box(17, 1, 1, 18, 2, 15),
            Block.box(-2, 1, 1, -1, 2, 15),
            Block.box(16, 0, 0, 19, 3, 1),
            Block.box(16, 0, 15, 19, 3, 16),
            Block.box(-3, 0, 15, 0, 3, 16),
            Block.box(-3, 0, 0, 0, 3, 1),
            Block.box(-8, 2, 7, 20, 4, 9),
            Block.box(14, 1, 5, 16, 5, 7),
            Block.box(14, 1, 9, 16, 5, 11),
            Block.box(0, 1, 9, 2, 5, 11),
            Block.box(0, 1, 5, 2, 5, 7),
            Block.box(-1, 5, 4, 16, 6, 12),
            Block.box(-8, 3, 13, -7, 11, 14),
            Block.box(-9, 2, 7, -8, 4, 14),
            Block.box(-8, 11, 12, -7, 12, 15),
            Block.box(5, 7, 0, 10, 9, 16),
            Block.box(3, 6, 0, 5, 8, 16),
            Block.box(1, 7, 0, 3, 9, 16),
            Block.box(-1, 9, 0, 1, 13, 16),
            Block.box(-5, 12, 0, -1, 16, 16),
            Block.box(-6, 4, 16, 6, 12, 17),
            Block.box(-6, 4, -1, 6, 12, 0),
            Block.box(-8, 12, 16, -1, 15, 17),
            Block.box(-8, 12, -1, -1, 15, 0)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
    public static final VoxelShape SOUTH_ELECTRIC_SHAPE = Stream.of(
            Block.box(0, 7, 10, 16, 10, 20),
            Block.box(16, 6, 8, 17, 13, 21),
            Block.box(-1, 6, 8, 0, 13, 21),
            Block.box(-1, 3, 21, 17, 15, 22),
            Block.box(0.009999999999999787, 5, -7, 16.009999999999998, 15, -6),
            Block.box(17, 8, 8, 18, 12, 15),
            Block.box(17, 9, 17, 18, 13, 19),
            Block.box(1, 1, 17, 15, 2, 18),
            Block.box(1, 1, -2, 15, 2, -1),
            Block.box(15, 0, 16, 16, 3, 19),
            Block.box(0, 0, 16, 1, 3, 19),
            Block.box(0, 0, -3, 1, 3, 0),
            Block.box(15, 0, -3, 16, 3, 0),
            Block.box(7, 2, -8, 9, 4, 20),
            Block.box(9, 1, 14, 11, 5, 16),
            Block.box(5, 1, 14, 7, 5, 16),
            Block.box(5, 1, 0, 7, 5, 2),
            Block.box(9, 1, 0, 11, 5, 2),
            Block.box(4, 5, -1, 12, 6, 16),
            Block.box(2, 3, -8, 3, 11, -7),
            Block.box(2, 2, -9, 9, 4, -8),
            Block.box(1, 11, -8, 4, 12, -7),
            Block.box(0, 7, 5, 16, 9, 10),
            Block.box(0, 6, 3, 16, 8, 5),
            Block.box(0, 7, 1, 16, 9, 3),
            Block.box(0, 9, -1, 16, 13, 1),
            Block.box(0, 12, -5, 16, 16, -1),
            Block.box(-1, 4, -6, 0, 12, 6),
            Block.box(16, 4, -6, 17, 12, 6),
            Block.box(-1, 12, -8, 0, 15, -1),
            Block.box(16, 12, -8, 17, 15, -1)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
    public static final VoxelShape WEST_ELECTRIC_SHAPE = Stream.of(
            Block.box(-4, 7, 0, 6, 10, 16),
            Block.box(-5, 6, 16, 8, 13, 17),
            Block.box(-5, 6, -1, 8, 13, 0),
            Block.box(-6, 3, -1, -5, 15, 17),
            Block.box(22, 5, 0.009999999999999787, 23, 15, 16.009999999999998),
            Block.box(1, 8, 17, 8, 12, 18),
            Block.box(-3, 9, 17, -1, 13, 18),
            Block.box(-2, 1, 1, -1, 2, 15),
            Block.box(17, 1, 1, 18, 2, 15),
            Block.box(-3, 0, 15, 0, 3, 16),
            Block.box(-3, 0, 0, 0, 3, 1),
            Block.box(16, 0, 0, 19, 3, 1),
            Block.box(16, 0, 15, 19, 3, 16),
            Block.box(-4, 2, 7, 24, 4, 9),
            Block.box(0, 1, 9, 2, 5, 11),
            Block.box(0, 1, 5, 2, 5, 7),
            Block.box(14, 1, 5, 16, 5, 7),
            Block.box(14, 1, 9, 16, 5, 11),
            Block.box(0, 5, 4, 17, 6, 12),
            Block.box(23, 3, 2, 24, 11, 3),
            Block.box(24, 2, 2, 25, 4, 9),
            Block.box(23, 11, 1, 24, 12, 4),
            Block.box(6, 7, 0, 11, 9, 16),
            Block.box(11, 6, 0, 13, 8, 16),
            Block.box(13, 7, 0, 15, 9, 16),
            Block.box(15, 9, 0, 17, 13, 16),
            Block.box(17, 12, 0, 21, 16, 16),
            Block.box(10, 4, -1, 22, 12, 0),
            Block.box(10, 4, 16, 22, 12, 17),
            Block.box(17, 12, -1, 24, 15, 0),
            Block.box(17, 12, 16, 24, 15, 17)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
    public static final VoxelShape ELECTRIC_NORTH_FEET = Stream.of(
            Block.box(0, 7, 2, 16, 10, 12),
            Block.box(-1, 6, 1, 0, 13, 14),
            Block.box(16, 6, 1, 17, 13, 14),
            Block.box(-1, 3, 0, 17, 15, 1),
            Block.box(-2, 8, 7, -1, 12, 14),
            Block.box(-2, 9, 3, -1, 13, 5),
            Block.box(1, 1, 4, 15, 2, 5),
            Block.box(0, 0, 3, 1, 3, 6),
            Block.box(15, 0, 3, 16, 3, 6),
            Block.box(7, 2, 2, 9, 4, 30),
            Block.box(5, 1, 6, 7, 5, 8),
            Block.box(9, 1, 6, 11, 5, 8),
            Block.box(4, 5, 6, 12, 6, 23),
            Block.box(-1.5, 7, 4, -1.5, 9, 8)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
    public static final VoxelShape ELECTRIC_EAST_FEET = Shapes.rotate(ELECTRIC_NORTH_FEET, OctahedralGroup.BLOCK_ROT_Y_90);
    public static final VoxelShape ELECTRIC_SOUTH_FEET = Shapes.rotate(ELECTRIC_NORTH_FEET, OctahedralGroup.BLOCK_ROT_Y_180);
    public static final VoxelShape ELECTRIC_WEST_FEET = Shapes.rotate(ELECTRIC_NORTH_FEET, OctahedralGroup.BLOCK_ROT_Y_270);
    public static final VoxelShape ELECTRIC_NORTH_HEAD = Stream.of(
            Block.box(-1, 4, 1, 0, 15, 14),
            Block.box(16, 4, 1, 17, 15, 14),
            Block.box(0, 5, -4, 16, 7, 4),
            Block.box(0, 5, 4, 16, 11, 9),
            Block.box(0, 10, 8, 16, 16, 11),
            Block.box(-0.01, 5, 12, 15.99, 15, 13),
            Block.box(5, 1, 4, 7, 5, 6),
            Block.box(9, 1, 4, 11, 5, 6),
            Block.box(0, 0, 6, 1, 3, 9),
            Block.box(1, 1, 7, 15, 2, 8),
            Block.box(15, 0, 6, 16, 3, 9),
            Block.box(7, 2, 14, 14, 4, 15),
            Block.box(13, 3, 13, 14, 11, 14),
            Block.box(12, 11, 13, 15, 12, 14)
    ).reduce((v1, v2) -> Shapes.join(v1, v2, BooleanOp.OR)).get();
    public static final VoxelShape ELECTRIC_EAST_HEAD = Shapes.rotate(ELECTRIC_NORTH_HEAD, OctahedralGroup.BLOCK_ROT_Y_90);
    public static final VoxelShape ELECTRIC_SOUTH_HEAD = Shapes.rotate(ELECTRIC_NORTH_HEAD, OctahedralGroup.BLOCK_ROT_Y_180);
    public static final VoxelShape ELECTRIC_WEST_HEAD = Shapes.rotate(ELECTRIC_NORTH_HEAD, OctahedralGroup.BLOCK_ROT_Y_270);

    public CustomBedBlock(DyeColor color, Properties properties) {
        super(color, properties.strength(1.25F,10F).noOcclusion());
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if(state.is(TBlocks.ELECTRIC_HOSPITAL_BED.get())){
            if(state.getValue(BedBlock.PART).equals(BedPart.HEAD)){
                switch (state.getValue(FACING)){
                    case NORTH -> {return ELECTRIC_SOUTH_HEAD;}
                    case SOUTH -> {return ELECTRIC_NORTH_HEAD;}
                    case EAST -> {return ELECTRIC_WEST_HEAD;}
                    case WEST -> {return ELECTRIC_EAST_HEAD;}
                    default -> {return Shapes.block();}
                }
            }
            else{
                switch (state.getValue(FACING)){
                    case NORTH -> {return ELECTRIC_SOUTH_FEET;}
                    case SOUTH -> {return ELECTRIC_NORTH_FEET;}
                    case EAST -> {return ELECTRIC_WEST_FEET;}
                    case WEST -> {return ELECTRIC_EAST_FEET;}
                    default -> {return Shapes.block();}
                }
            }
        }
        if(state.getValue(BedBlock.PART).equals(BedPart.HEAD)){
            switch (state.getValue(FACING)){
                case NORTH -> {return SOUTH_HEAD;}
                case SOUTH -> {return NORTH_HEAD;}
                case EAST -> {return WEST_HEAD;}
                case WEST -> {return EAST_HEAD;}
                default -> {return Shapes.block();}
            }
        }
        else{
            switch (state.getValue(FACING)){
                case NORTH -> {return SOUTH_FEET;}
                case SOUTH -> {return NORTH_FEET;}
                case EAST -> {return WEST_FEET;}
                case WEST -> {return EAST_FEET;}
                default -> {return Shapes.block();}
            }
        }
    }
}

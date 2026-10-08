package net.rk.thingamajigs.block;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.custom.*;
import net.rk.thingamajigs.datagen.world.TTreeGrower;
import net.rk.thingamajigs.item.TItems;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;

public class TBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Thingamajigs.MODID);
    // todo add awning
    // and add these tables and chairs:
    /*
        emerald
        redstone
        amethyst
        netherite
        deepslate
        blackstone
        red nether brick
        bone
        resin
        sponge
        sandstone
        red sandstone
    */

    public static final BlockBehaviour.Properties COMMON_GLASS_PROPERTIES = BlockBehaviour.Properties.of()
            .noOcclusion()
            .isValidSpawn(TBlocks::never)
            .isSuffocating(TBlocks::never)
            .isViewBlocking(TBlocks::never)
            .isRedstoneConductor(TBlocks::never);

    public static final BlockBehaviour.Properties COMMON_TORCH_PROPERTIES = BlockBehaviour.Properties.of()
            .noCollision()
            .instabreak()
            .lightLevel(state -> 14)
            .pushReaction(PushReaction.DESTROY);

    // rubber wood block family
    public static final DeferredBlock<Block> RUBBER_LOG = register("rubber_log",
            properties -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_BLOCK)
                    .setId(Thingamajigs.rKeyBlock("rubber_log"))));
    public static final DeferredBlock<Block> STRIPPED_RUBBER_LOG = register("stripped_rubber_log",
            properties -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_BAMBOO_BLOCK)
                    .setId(Thingamajigs.rKeyBlock("stripped_rubber_log"))));
    public static final DeferredBlock<Block> RUBBER_WOOD = register("rubber_wood",
            properties -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_BLOCK)
                    .setId(Thingamajigs.rKeyBlock("rubber_wood"))));
    public static final DeferredBlock<Block> STRIPPED_RUBBER_WOOD = register("stripped_rubber_wood",
            properties -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_BAMBOO_BLOCK)
                    .setId(Thingamajigs.rKeyBlock("stripped_rubber_wood"))));
    public static final DeferredBlock<Block> RUBBER_LEAVES = register("rubber_leaves",
            properties -> new TintedParticleLeavesBlock(0.01f,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_LEAVES)
                            .sound(SoundType.AZALEA_LEAVES)
                    .setId(Thingamajigs.rKeyBlock("rubber_leaves"))));
    public static final DeferredBlock<Block> RUBBER_SAPLING = register("rubber_sapling",
            properties -> new SaplingBlock(TTreeGrower.RUBBER,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_SAPLING)
                            .setId(Thingamajigs.rKeyBlock("rubber_sapling"))));
    public static final DeferredBlock<Block> POTTED_RUBBER_SAPLING = registerWithoutItem("potted_rubber_sapling",
            properties -> new FlowerPotBlock(TBlocks.RUBBER_SAPLING.get(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_JUNGLE_SAPLING)
                            .setId(Thingamajigs.rKeyBlock("potted_rubber_sapling"))));
    public static final DeferredBlock<Block> RUBBER_PLANKS = register("rubber_planks",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PLANKS)
                    .setId(Thingamajigs.rKeyBlock("rubber_planks"))));
    public static final DeferredBlock<Block> RUBBER_STAIRS = register("rubber_stairs",
            properties -> new StairBlock(TBlocks.RUBBER_PLANKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_STAIRS)
                            .setId(Thingamajigs.rKeyBlock("rubber_stairs"))));
    public static final DeferredBlock<Block> RUBBER_SLAB = register("rubber_slab",
            properties -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_SLAB)
                    .setId(Thingamajigs.rKeyBlock("rubber_slab"))));
    public static final DeferredBlock<Block> RUBBER_DOOR = register("rubber_door",
            properties -> new DoorBlock(TBlockSetAndWoodTypes.RUBBER,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_DOOR)
                            .noOcclusion()
                            .setId(Thingamajigs.rKeyBlock("rubber_door"))));
    public static final DeferredBlock<Block> RUBBER_TRAPDOOR = register("rubber_trapdoor",
            properties -> new TrapDoorBlock(TBlockSetAndWoodTypes.RUBBER,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_TRAPDOOR)
                            .noOcclusion()
                            .setId(Thingamajigs.rKeyBlock("rubber_trapdoor"))));
    public static final DeferredBlock<Block> RUBBER_SIGN = registerWithoutItem("rubber_sign",
            properties -> new StandingSignBlock(TBlockSetAndWoodTypes.RUBBER_WOOD,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_SIGN)
                            .setId(Thingamajigs.rKeyBlock("rubber_sign"))));
    public static final DeferredBlock<Block> RUBBER_WALL_SIGN = registerWithoutItem("rubber_wall_sign",
            properties -> new WallSignBlock(TBlockSetAndWoodTypes.RUBBER_WOOD,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_WALL_SIGN)
                            .setId(Thingamajigs.rKeyBlock("rubber_wall_sign"))){
                @Override
                public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData, Player player) {
                    return TBlocks.RUBBER_SIGN.get().asItem().getDefaultInstance();
                }
            });
    public static final DeferredBlock<Block> RUBBER_HANGING_SIGN = registerWithoutItem("rubber_hanging_sign",
            properties -> new CeilingHangingSignBlock(TBlockSetAndWoodTypes.RUBBER_WOOD,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_HANGING_SIGN)
                            .noOcclusion()
                            .setId(Thingamajigs.rKeyBlock("rubber_hanging_sign"))));
    public static final DeferredBlock<Block> RUBBER_WALL_HANGING_SIGN = registerWithoutItem("rubber_wall_hanging_sign",
            properties -> new WallHangingSignBlock(TBlockSetAndWoodTypes.RUBBER_WOOD,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_WALL_HANGING_SIGN)
                            .noOcclusion()
                            .setId(Thingamajigs.rKeyBlock("rubber_wall_hanging_sign"))){
                @Override
                public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData, Player player) {
                    return TBlocks.RUBBER_HANGING_SIGN.get().asItem().getDefaultInstance();
                }
            });
    public static final DeferredBlock<Block> RUBBER_PRESSURE_PLATE = register("rubber_pressure_plate",
            properties -> new PressurePlateBlock(TBlockSetAndWoodTypes.RUBBER,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_PRESSURE_PLATE)
                            .setId(Thingamajigs.rKeyBlock("rubber_pressure_plate"))));
    public static final DeferredBlock<Block> RUBBER_BUTTON = register("rubber_button",
            properties -> new ButtonBlock(TBlockSetAndWoodTypes.RUBBER,15,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_BUTTON)
                            .setId(Thingamajigs.rKeyBlock("rubber_button"))));
    public static final DeferredBlock<Block> RUBBER_FENCE = register("rubber_fence",
            properties -> new FenceBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_FENCE)
                            .setId(Thingamajigs.rKeyBlock("rubber_fence"))));
    public static final DeferredBlock<Block> RUBBER_FENCE_GATE = register("rubber_fence_gate",
            properties -> new FenceGateBlock(TBlockSetAndWoodTypes.RUBBER_WOOD,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_FENCE_GATE)
                            .setId(Thingamajigs.rKeyBlock("rubber_fence_gate"))));
    public static final DeferredBlock<Block> RUBBER_SHELF = register("rubber_shelf",
            properties -> new ShelfBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO_SHELF)
                            .setId(Thingamajigs.rKeyBlock("rubber_shelf"))));



    public static final DeferredBlock<Block> NOT_QUITE = registerWithDesc(
            "not_quite",
            properties -> new TransparentBlock(COMMON_GLASS_PROPERTIES
                    .strength(1f,5f)
                    .setId(Thingamajigs.rKeyBlock("not_quite"))
                    .sound(SoundType.NETHERITE_BLOCK)
                    .lightLevel(state -> 7)));

    public static final DeferredBlock<Block> BASIC_BATHROOM_TILE = register("basic_bathroom_tile",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(1f).requiresCorrectToolForDrops().sound(SoundType.CALCITE)
                    .setId(Thingamajigs.rKeyBlock("basic_bathroom_tile"))));
    public static final DeferredBlock<Block> MINIGOLF_GRASS_BLOCK = register("minigolf_grass",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)
                    .strength(1.1f).sound(SoundType.GRASS)
                    .setId(Thingamajigs.rKeyBlock("minigolf_grass"))));
    public static final DeferredBlock<Block> MINIGOLF_HOLE = register("minigolf_hole",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)
                    .strength(1.1f).sound(SoundType.GRASS)
                    .setId(Thingamajigs.rKeyBlock("minigolf_hole"))));

    public static final DeferredBlock<Block> FAN_BLOCK_ULTRASONIC = register("fan_block_ultrasonic",
            properties -> new FanBlock(BlockBehaviour.Properties.of().strength(1f).
                    requiresCorrectToolForDrops().sound(SoundType.METAL)
                    .setId(Thingamajigs.rKeyBlock("fan_block_ultrasonic"))));
    public static final DeferredBlock<Block> FAN_BLOCK_FAST = register("fan_block_fast",
            properties -> new FanBlock(BlockBehaviour.Properties.of().strength(1f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)
                    .setId(Thingamajigs.rKeyBlock("fan_block_fast"))));
    public static final DeferredBlock<Block> FAN_BLOCK = register("fan_block",
            properties -> new FanBlock(BlockBehaviour.Properties.of().strength(1f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)
                    .setId(Thingamajigs.rKeyBlock("fan_block"))));
    public static final DeferredBlock<Block> FAN_BLOCK_OFF = register("fan_block_off",
            properties -> new FanBlock(BlockBehaviour.Properties.of().strength(1f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL)
                    .setId(Thingamajigs.rKeyBlock("fan_block_off"))));

    public static final DeferredBlock<Block> TECHNO_PILLAR = register("techno_pillar",
            properties -> new RotatedPillarBlock(BlockBehaviour.Properties.of()
                    .strength(1.2f,24F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.NETHERITE_BLOCK)
                    .emissiveRendering(TBlocks::always)
                    .setId(Thingamajigs.rKeyBlock("techno_pillar"))));
    public static final DeferredBlock<Block> TECHNO_CORE = register("techno_core",
            properties -> new Block(BlockBehaviour.Properties.of()
                    .strength(1.5f,32F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.NETHERITE_BLOCK)
                    .emissiveRendering(TBlocks::always)
                    .setId(Thingamajigs.rKeyBlock("techno_core"))));

    public static final DeferredBlock<Block> NEON_BLOCK = register("neon_block",
            properties -> new RedstoneLampBlock(BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL).lightLevel(litEmission(15))
                    .setId(Thingamajigs.rKeyBlock("neon_block"))));
    public static final DeferredBlock<Block> ALT_NEON_BLOCK = register("alternative_neon_block",
            properties -> new RedstoneLampBlock(BlockBehaviour.Properties.of().strength(2f)
                    .requiresCorrectToolForDrops().sound(SoundType.METAL).lightLevel(litEmission(15))
                    .setId(Thingamajigs.rKeyBlock("alternative_neon_block"))));
    public static final DeferredBlock<Block> GRATE = register("grate",
            properties -> new Grate(BlockBehaviour.Properties.of().isRedstoneConductor(TBlocks::never)
                    .isSuffocating(TBlocks::never).isViewBlocking(TBlocks::never).noOcclusion()
                    .setId(Thingamajigs.rKeyBlock("grate"))));
    public static final DeferredBlock<Block> BRICK_SIDEWALK = register("brick_sidewalk",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).strength(1f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)
                    .setId(Thingamajigs.rKeyBlock("brick_sidewalk"))));
    public static final DeferredBlock<Block> BRICK_SIDEWALK_HB = register("brick_sidewalk_hb",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).strength(1f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)
                    .setId(Thingamajigs.rKeyBlock("brick_sidewalk_hb"))));
    public static final DeferredBlock<Block> STORE_FLOORING = register("store_flooring",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).strength(1f)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)
                    .setId(Thingamajigs.rKeyBlock("store_flooring"))));

    // lanes
    public static final DeferredBlock<Block> OAK_LANE = register("oak_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD).sound(SoundType.WOOD).ignitedByLava()
                    .setId(Thingamajigs.rKeyBlock("oak_lane"))));
    public static final DeferredBlock<Block> SPRUCE_LANE = register("spruce_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BROWN).sound(SoundType.WOOD).ignitedByLava()
                    .setId(Thingamajigs.rKeyBlock("spruce_lane"))));
    public static final DeferredBlock<Block> BIRCH_LANE = register("birch_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND).sound(SoundType.WOOD).ignitedByLava()
                    .setId(Thingamajigs.rKeyBlock("birch_lane"))));
    public static final DeferredBlock<Block> JUNGLE_LANE = register("jungle_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_ORANGE).sound(SoundType.WOOD).ignitedByLava()
                    .setId(Thingamajigs.rKeyBlock("jungle_lane"))));
    public static final DeferredBlock<Block> ACACIA_LANE = register("acacia_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_ORANGE).sound(SoundType.WOOD).ignitedByLava()
                    .setId(Thingamajigs.rKeyBlock("acacia_lane"))));
    public static final DeferredBlock<Block> DARK_OAK_LANE = register("dark_oak_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_BROWN).sound(SoundType.WOOD).ignitedByLava()
                    .setId(Thingamajigs.rKeyBlock("dark_oak_lane"))));
    public static final DeferredBlock<Block> MANGROVE_LANE = register("mangrove_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_RED).sound(SoundType.WOOD).ignitedByLava()
                    .setId(Thingamajigs.rKeyBlock("mangrove_lane"))));
    public static final DeferredBlock<Block> CHERRY_LANE = register("cherry_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_PINK).sound(SoundType.CHERRY_WOOD).ignitedByLava()
                    .setId(Thingamajigs.rKeyBlock("cherry_lane"))));
    public static final DeferredBlock<Block> PALE_OAK_LANE = register("pale_oak_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.WOOD).ignitedByLava()
                    .setId(Thingamajigs.rKeyBlock("pale_oak_lane"))));
    public static final DeferredBlock<Block> BAMBOO_LANE = register("bamboo_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_YELLOW).sound(SoundType.BAMBOO_WOOD).ignitedByLava()
                    .setId(Thingamajigs.rKeyBlock("bamboo_lane"))));
    public static final DeferredBlock<Block> CRIMSON_LANE = register("crimson_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.CRIMSON_NYLIUM).sound(SoundType.NETHER_WOOD)
                    .setId(Thingamajigs.rKeyBlock("crimson_lane"))));
    public static final DeferredBlock<Block> WARPED_LANE = register("warped_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WARPED_NYLIUM).sound(SoundType.NETHER_WOOD)
                    .setId(Thingamajigs.rKeyBlock("warped_lane"))));
    public static final DeferredBlock<Block> RUBBER_LANE = register("rubber_lane",
            properties -> new LaneBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.BAMBOO_WOOD).ignitedByLava()
                    .setId(Thingamajigs.rKeyBlock("rubber_lane"))));


    // bulbs, lanterns and torches
    public static final DeferredBlock<Block> CLEAR_BULB = registerWithoutItem("clear_bulb",
            properties -> new NoParticleTorchBlock(COMMON_TORCH_PROPERTIES.sound(SoundType.METAL)
                    .setId(Thingamajigs.rKeyBlock("clear_bulb"))));
    public static final DeferredBlock<Block> WALL_CLEAR_BULB = registerWithoutItem("wall_clear_bulb",
            properties -> new NoParticleWallTorchBlock(COMMON_TORCH_PROPERTIES.sound(SoundType.METAL)
                    .setId(Thingamajigs.rKeyBlock("wall_clear_bulb"))));

    public static final DeferredBlock<Block> FULL_BULB = registerWithoutItem("full_bulb",
            properties -> new NoParticleTorchBlock(COMMON_TORCH_PROPERTIES.sound(SoundType.METAL)
                    .setId(Thingamajigs.rKeyBlock("full_bulb"))));
    public static final DeferredBlock<Block> WALL_FULL_BULB = registerWithoutItem("wall_full_bulb",
            properties -> new NoParticleWallTorchBlock(COMMON_TORCH_PROPERTIES.sound(SoundType.METAL)
                    .setId(Thingamajigs.rKeyBlock("wall_full_bulb"))));

    public static final DeferredBlock<Block> CLEAR_LANTERN = registerWithoutItem("clear_lantern",
            properties -> new TorchBlock(ParticleTypes.FLAME,COMMON_TORCH_PROPERTIES.sound(SoundType.LANTERN)
                    .setId(Thingamajigs.rKeyBlock("clear_lantern"))));
    public static final DeferredBlock<Block> WALL_CLEAR_LANTERN = registerWithoutItem("wall_clear_lantern",
            properties -> new WallTorchBlock(ParticleTypes.FLAME,COMMON_TORCH_PROPERTIES.sound(SoundType.LANTERN)
                    .setId(Thingamajigs.rKeyBlock("wall_clear_lantern"))));

    public static final DeferredBlock<Block> FULL_LANTERN = registerWithoutItem("full_lantern",
            properties -> new NoParticleTorchBlock(COMMON_TORCH_PROPERTIES.sound(SoundType.LANTERN)
                    .setId(Thingamajigs.rKeyBlock("full_lantern"))));
    public static final DeferredBlock<Block> WALL_FULL_LANTERN = registerWithoutItem("wall_full_lantern",
            properties -> new NoParticleWallTorchBlock(COMMON_TORCH_PROPERTIES.sound(SoundType.LANTERN)
                    .setId(Thingamajigs.rKeyBlock("wall_full_lantern"))));

    public static final DeferredBlock<Block> RED_PAPER_LANTERN = registerWithoutItem("red_paper_lantern",
            properties -> new NoParticleTorchBlock(COMMON_TORCH_PROPERTIES.sound(SoundType.SCAFFOLDING)
                    .setId(Thingamajigs.rKeyBlock("red_paper_lantern"))));
    public static final DeferredBlock<Block> WALL_RED_PAPER_LANTERN = registerWithoutItem("wall_red_paper_lantern",
            properties -> new NoParticleWallTorchBlock(COMMON_TORCH_PROPERTIES.sound(SoundType.SCAFFOLDING)
                    .setId(Thingamajigs.rKeyBlock("wall_red_paper_lantern"))));

    public static final DeferredBlock<Block> WHITE_PAPER_LANTERN = registerWithoutItem("white_paper_lantern",
            properties -> new NoParticleTorchBlock(COMMON_TORCH_PROPERTIES.sound(SoundType.SCAFFOLDING)
                    .setId(Thingamajigs.rKeyBlock("white_paper_lantern"))));
    public static final DeferredBlock<Block> WALL_WHITE_PAPER_LANTERN = registerWithoutItem("wall_white_paper_lantern",
            properties -> new NoParticleWallTorchBlock(COMMON_TORCH_PROPERTIES.sound(SoundType.SCAFFOLDING)
                    .setId(Thingamajigs.rKeyBlock("wall_white_paper_lantern"))));

    // wool
    public static final DeferredBlock<Block> MYSTERIOUS_WOOL = registerWithDesc(
            "mysterious_wool",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.pink())
                    .setId(Thingamajigs.rKeyBlock("mysterious_wool"))));
    public static final DeferredBlock<Block> OLD_TEAL_WOOL = register(
            "old_teal_wool",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.cyan())
                    .setId(Thingamajigs.rKeyBlock("old_teal_wool"))));
    public static final DeferredBlock<Block> LOVE_SEAT_WOOL = register("love_seat_wool",
            properties -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.WOOL.brown())
                    .setId(Thingamajigs.rKeyBlock("love_seat_wool"))));
    // glow blocks
    public static final DeferredBlock<Block> WHITE_GLOW_BLOCK = register(
            "white_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.white())
                    .setId(Thingamajigs.rKeyBlock("white_glow_block"))));
    public static final DeferredBlock<Block> LIGHT_GRAY_GLOW_BLOCK = register(
            "light_gray_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.lightGray())
                    .setId(Thingamajigs.rKeyBlock("light_gray_glow_block"))));
    public static final DeferredBlock<Block> GRAY_GLOW_BLOCK = register(
            "gray_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.gray())
                    .setId(Thingamajigs.rKeyBlock("gray_glow_block"))));
    public static final DeferredBlock<Block> BLACK_GLOW_BLOCK = register(
            "black_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.black())
                    .setId(Thingamajigs.rKeyBlock("black_glow_block"))));
    public static final DeferredBlock<Block> BROWN_GLOW_BLOCK = register(
            "brown_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.brown())
                    .setId(Thingamajigs.rKeyBlock("brown_glow_block"))));
    public static final DeferredBlock<Block> RED_GLOW_BLOCK = register(
            "red_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.red())
                    .setId(Thingamajigs.rKeyBlock("red_glow_block"))));
    public static final DeferredBlock<Block> ORANGE_GLOW_BLOCK = register(
            "orange_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.orange())
                    .setId(Thingamajigs.rKeyBlock("orange_glow_block"))));
    public static final DeferredBlock<Block> YELLOW_GLOW_BLOCK = register(
            "yellow_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.yellow())
                    .setId(Thingamajigs.rKeyBlock("yellow_glow_block"))));
    public static final DeferredBlock<Block> LIME_GLOW_BLOCK = register(
            "lime_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.lime())
                    .setId(Thingamajigs.rKeyBlock("lime_glow_block"))));
    public static final DeferredBlock<Block> GREEN_GLOW_BLOCK = register(
            "green_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.green())
                    .setId(Thingamajigs.rKeyBlock("green_glow_block"))));
    public static final DeferredBlock<Block> CYAN_GLOW_BLOCK = register(
            "cyan_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.cyan())
                    .setId(Thingamajigs.rKeyBlock("cyan_glow_block"))));
    public static final DeferredBlock<Block> LIGHT_BLUE_GLOW_BLOCK = register(
            "light_blue_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.lightBlue())
                    .setId(Thingamajigs.rKeyBlock("light_blue_glow_block"))));
    public static final DeferredBlock<Block> BLUE_GLOW_BLOCK = register(
            "blue_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.blue())
                    .setId(Thingamajigs.rKeyBlock("blue_glow_block"))));
    public static final DeferredBlock<Block> PURPLE_GLOW_BLOCK = register(
            "purple_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.purple())
                    .setId(Thingamajigs.rKeyBlock("purple_glow_block"))));
    public static final DeferredBlock<Block> MAGENTA_GLOW_BLOCK = register(
            "magenta_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.magenta())
                    .setId(Thingamajigs.rKeyBlock("magenta_glow_block"))));
    public static final DeferredBlock<Block> PINK_GLOW_BLOCK = register(
            "pink_glow_block",
            properties -> new GlowBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DYED_TERRACOTTA.pink())
                    .setId(Thingamajigs.rKeyBlock("pink_glow_block"))));

    // tables
    public static final DeferredBlock<Block> STONE_TABLE = register(
            "stone_table",
            properties -> new TableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .setId(Thingamajigs.rKeyBlock("stone_table"))));
    // chairs
    public static final DeferredBlock<Block> STONE_CHAIR = register(
            "stone_chair",
            properties -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .setId(Thingamajigs.rKeyBlock("stone_chair")),SoundEvents.STONE_STEP));
    public static final DeferredBlock<Block> GOLD_CHAIR = register(
            "gold_chair",
            properties -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GOLD_BLOCK)
                    .setId(Thingamajigs.rKeyBlock("gold_chair")),SoundEvents.METAL_STEP));
    public static final DeferredBlock<Block> QUARTZ_CHAIR = register(
            "quartz_chair",
            properties -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.QUARTZ_BLOCK)
                    .setId(Thingamajigs.rKeyBlock("quartz_chair")),SoundEvents.STONE_STEP));
    public static final DeferredBlock<Block> NETHER_BRICK_CHAIR = register(
            "nether_brick_chair",
            properties -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.NETHER_BRICKS)
                    .setId(Thingamajigs.rKeyBlock("nether_brick_chair")),SoundEvents.NETHER_BRICKS_STEP));
    public static final DeferredBlock<Block> PRISMARINE_CHAIR = register(
            "prismarine_chair",
            properties -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PRISMARINE)
                    .setId(Thingamajigs.rKeyBlock("prismarine_chair")),SoundEvents.STONE_STEP));
    public static final DeferredBlock<Block> PURPUR_CHAIR = register(
            "purpur_chair",
            properties -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PURPUR_BLOCK)
                    .setId(Thingamajigs.rKeyBlock("purpur_chair")),SoundEvents.STONE_STEP));
    public static final DeferredBlock<Block> SCULK_CHAIR = register(
            "sculk_chair",
            properties -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .sound(SoundType.SCULK_CATALYST)
                    .setId(Thingamajigs.rKeyBlock("sculk_chair")),SoundEvents.SCULK_CATALYST_STEP));
    public static final DeferredBlock<Block> POOP_CHAIR = register(
            "poop_chair",
            properties -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SLIME_BLOCK)
                    .sound(SoundType.SLIME_BLOCK)
                    .setId(Thingamajigs.rKeyBlock("poop_chair")),SoundEvents.SLIME_BLOCK_HIT));
    public static final DeferredBlock<Block> DIAMOND_CHAIR = register(
            "diamond_chair",
            properties -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK)
                    .sound(SoundType.METAL)
                    .setId(Thingamajigs.rKeyBlock("diamond_chair")),SoundEvents.METAL_STEP));
    public static final DeferredBlock<Block> IRON_CHAIR = register(
            "iron_chair",
            properties -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                    .sound(SoundType.IRON)
                    .setId(Thingamajigs.rKeyBlock("iron_chair")),SoundEvents.IRON_STEP));

    /*
    public static final DeferredBlock<Block> COPPER_CHAIR = register("copper_chair",
            () -> new WeatheringCopperChairBlock(
                    TWeatheringCopperOther.State.UNAFFECTED,
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE)));
    public static final DeferredBlock<Block> EXPOSED_COPPER_CHAIR = register("exposed_copper_chair",
            () -> new WeatheringCopperChairBlock(
                    TWeatheringCopperOther.State.EXPOSED,
                    BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));
    public static final DeferredBlock<Block> WEATHERED_COPPER_CHAIR = register("weathered_copper_chair",
            () -> new WeatheringCopperChairBlock(
                    TWeatheringCopperOther.State.WEATHERED,
                    BlockBehaviour.Properties.of().mapColor(MapColor.WARPED_STEM)));
    public static final DeferredBlock<Block> OXIDIZED_COPPER_CHAIR = register("oxidized_copper_chair",
            () -> new WeatheringCopperChairBlock(
                    TWeatheringCopperOther.State.OXIDIZED,
                    BlockBehaviour.Properties.of().mapColor(MapColor.WARPED_NYLIUM)));
    public static final DeferredBlock<Block> WAXED_COPPER_CHAIR = register("waxed_copper_chair",
            () -> new WaxedCopperChairBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.COPPER)));
    public static final DeferredBlock<Block> WAXED_EXPOSED_COPPER_CHAIR = register("waxed_exposed_copper_chair",
            () -> new WaxedCopperChairBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_LIGHT_GRAY).requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.COPPER)));
    public static final DeferredBlock<Block> WAXED_WEATHERED_COPPER_CHAIR = register("waxed_weathered_copper_chair",
            () -> new WaxedCopperChairBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WARPED_STEM).requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.COPPER)));
    public static final DeferredBlock<Block> WAXED_OXIDIZED_COPPER_CHAIR = register("waxed_oxidized_copper_chair",
            () -> new WaxedCopperChairBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WARPED_NYLIUM).requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.COPPER)));
     */
    // decorations

    public static final DeferredBlock<Block> LASER_LIGHT = registerWithDesc("laser_light",
            properties -> new LaserLight(BlockBehaviour.Properties.of()
                    .setId(Thingamajigs.rKeyBlock("laser_light"))));

    public static final DeferredBlock<Block> HOSPITAL_BED = register(
            "hospital_bed",
            properties -> new CustomBedBlock(DyeColor.LIGHT_BLUE,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).pushReaction(PushReaction.BLOCK)
                    .setId(Thingamajigs.rKeyBlock("hospital_bed"))));

    public static final DeferredBlock<Block> ELECTRIC_HOSPITAL_BED = register(
            "electric_hospital_bed",
            properties -> new CustomBedBlock(DyeColor.BLUE,BlockBehaviour.Properties.of()
                    .sound(SoundType.IRON).mapColor(MapColor.COLOR_BLUE).pushReaction(PushReaction.BLOCK)
                    .setId(Thingamajigs.rKeyBlock("electric_hospital_bed"))));

    public static final DeferredBlock<Block> CEILING_FAN = registerWithDesc(
            "ceiling_fan",
            properties -> new CeilingFan(BlockBehaviour.Properties.of()
                    .setId(Thingamajigs.rKeyBlock("ceiling_fan"))));
    public static final DeferredBlock<Block> TUBE_MAN_DECO = registerWithDesc(
            "tube_man_deco",
            properties -> new TubeManDeco(BlockBehaviour.Properties.of()
                    .setId(Thingamajigs.rKeyBlock("tube_man_deco"))));

    // special decorations
    public static final DeferredBlock<Block> CUSTOMIZABLE_COPYING_DECO = registerWithDesc(
            "customizable_copying_deco",
            properties -> new CustomizableCopyingDeco(BlockBehaviour.Properties.of()
                    .strength(0.75f)
                    .sound(SoundType.STONE).mapColor(MapColor.STONE)
                    .setId(Thingamajigs.rKeyBlock("customizable_copying_deco"))));

    public static final DeferredBlock<Block> OLD_LEGENDARY_COMPUTER = register(
            "old_legendary_computer",
            properties -> new UsableComputer(BlockBehaviour.Properties.of()
                    .strength(1f,10f)
                    .sound(SoundType.LANTERN).mapColor(MapColor.TERRACOTTA_WHITE)
                    .setId(Thingamajigs.rKeyBlock("old_legendary_computer"))));

    public static final DeferredBlock<Block> HOLIDAY_WREATH = register(
            "holiday_wreath",
            properties -> new WreathBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_LEAVES)
                            .sound(SoundType.SWEET_BERRY_BUSH)
                            .setId(Thingamajigs.rKeyBlock("holiday_wreath")).noCollision()));

    public static final DeferredBlock<Block> FALL_WREATH = register(
            "fall_wreath",
            properties -> new WreathBlock(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.ACACIA_LEAVES)
                            .sound(SoundType.SWEET_BERRY_BUSH)
                    .setId(Thingamajigs.rKeyBlock("fall_wreath")).noCollision()));


    private static <T extends Block> DeferredBlock<T> registerWithDesc(String blockName, Function<BlockBehaviour.Properties, T> propertiesFunc){
        DeferredBlock<T> deferredBlock = BLOCKS.registerBlock(blockName,propertiesFunc);
        TItems.ITEMS.registerItem(blockName, properties -> new BlockItem(deferredBlock.get(),properties.useBlockDescriptionPrefix()){
            @Override
            public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                builder.accept(Component.translatable("block.thingamajigs." + blockName + ".desc")
                        .withStyle(ChatFormatting.GRAY));
            }
        });
        return deferredBlock;
    }

    private static <T extends Block> DeferredBlock<T> register(String blockName, Function<BlockBehaviour.Properties, T> propertiesFunc){
        DeferredBlock<T> deferredBlock = BLOCKS.registerBlock(blockName,propertiesFunc);
        TItems.ITEMS.registerItem(blockName, properties -> new BlockItem(deferredBlock.get(),properties.useBlockDescriptionPrefix()));
        return deferredBlock;
    }

    private static <T extends Block> DeferredBlock<T> registerWithoutItem(String blockName, Function<BlockBehaviour.Properties, T> propertiesFunc){
        DeferredBlock<T> deferredBlock = BLOCKS.registerBlock(blockName,propertiesFunc);
        return deferredBlock;
    }

    private static ToIntFunction<BlockState> litEmission(int i) {
        return (properties) -> {
            return properties.getValue(BlockStateProperties.LIT) ? i : 0;
        };
    }

    private static boolean always(BlockState blockState) {
        return true;
    }

    private static boolean never(BlockState blockState) {
        return false;
    }


    private static boolean always(BlockState state, BlockGetter blockGetter, BlockPos blockPos, EntityType<?> entityType) {
        return true;
    }

    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos blockPos, EntityType<?> entityType) {
        return false;
    }

    private static boolean always(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return true;
    }

    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }
}

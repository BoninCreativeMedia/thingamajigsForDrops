package net.rk.thingamajigs.block;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.TransparentBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.custom.ChairBlock;
import net.rk.thingamajigs.item.TItem;

import java.util.function.Consumer;
import java.util.function.Function;

public class TBlock {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Thingamajigs.MODID);
    // todo add awning

    public static final BlockBehaviour.Properties COMMON_GLASS_PROPERTIES = BlockBehaviour.Properties.of()
            .noOcclusion()
            .isValidSpawn(TBlock::never)
            .isSuffocating(TBlock::never)
            .isViewBlocking(TBlock::never)
            .isRedstoneConductor(TBlock::never);

    public static final DeferredBlock<Block> NOT_QUITE = registerWithDesc(
            "not_quite",
            properties -> new TransparentBlock(COMMON_GLASS_PROPERTIES
                    .strength(1f,5f)
                    .setId(Thingamajigs.rKeyBlock("not_quite"))
                    .sound(SoundType.NETHERITE_BLOCK)
                    .lightLevel(state -> 7)));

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

    /*
    public static final DeferredBlock<Block> DIAMOND_CHAIR = register("diamond_chair",
            () -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIAMOND_BLOCK),SoundEvents.METAL_HIT));

    public static final DeferredBlock<Block> IRON_CHAIR = register("iron_chair",
            () -> new ChairBlock(BlockBehaviour.Properties.of().strength(1.1f,2f),SoundEvents.METAL_HIT));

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


    private static <T extends Block> DeferredBlock<T> registerWithDesc(String blockName, Function<BlockBehaviour.Properties, T> propertiesFunc){
        DeferredBlock<T> deferredBlock = BLOCKS.registerBlock(blockName,propertiesFunc);
        TItem.ITEMS.registerItem(blockName,properties -> new BlockItem(deferredBlock.get(),properties.useBlockDescriptionPrefix()){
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
        TItem.ITEMS.registerItem(blockName,properties -> new BlockItem(deferredBlock.get(),properties.useBlockDescriptionPrefix()));
        return deferredBlock;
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

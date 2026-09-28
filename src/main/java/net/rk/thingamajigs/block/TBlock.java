package net.rk.thingamajigs.block;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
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

    public static final BlockBehaviour.Properties COMMON_GLASS_PROPERTIES = BlockBehaviour.Properties.of()
            .noOcclusion()
            .isValidSpawn(TBlock::never)
            .isSuffocating(TBlock::never)
            .isViewBlocking(TBlock::never)
            .isRedstoneConductor(TBlock::never);

    public static final DeferredBlock<Block> NOT_QUITE = register(
            "not_quite",
            properties -> new TransparentBlock(COMMON_GLASS_PROPERTIES
                    .strength(1f,5f)
                    .setId(makeResourceKey("not_quite"))
                    .sound(SoundType.NETHERITE_BLOCK)
                    .lightLevel(state -> 7)),"desc.block.thingamajigs.not_quite");

    public static final DeferredBlock<Block> STONE_CHAIR = register(
            "stone_chair",
            properties -> new ChairBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .setId(makeResourceKey("stone_chair"))));






    public static ResourceKey<Block> makeResourceKey(String registryName){
        return ResourceKey.create(Registries.BLOCK,Thingamajigs.id(registryName));
    }

    /**
     * Makes a deferred block with a custom description
     * @param blockName The block identifier name
     * @param propertiesFunc The function that provides the BlockBehavior.Properties
     * @param descKey The translation key for the description of the block
     * @return The DeferredBlock
     * @param <T> The block type class
     */
    private static <T extends Block> DeferredBlock<T> register(String blockName, Function<BlockBehaviour.Properties, T> propertiesFunc, String descKey){
        DeferredBlock<T> deferredBlock = BLOCKS.registerBlock(blockName,propertiesFunc);
        TItem.ITEMS.registerItem(blockName,properties -> new BlockItem(deferredBlock.get(),properties.useBlockDescriptionPrefix()){
            @Override
            public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                builder.accept(Component.translatable(descKey)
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

package net.rk.thingamajigs.datagen.world;

import com.google.common.collect.ImmutableList;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.blockpredicates.ReplaceablePredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FallenTreeConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AlterGroundDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLogsDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TrunkVineDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer;
import net.rk.thingamajigs.Thingamajigs;
import net.rk.thingamajigs.block.TBlocks;

import java.util.List;
import java.util.OptionalInt;

public class TConfiguredFeature {
    public static final ResourceKey<ConfiguredFeature<?, ?>> RUBBER_KEY = registerKey("rubber");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_RUBBER_KEY = registerKey("fallen_rubber");
    /*public static final ResourceKey<net.minecraft.world.level.levelgen.feature.ConfiguredFeature<?, ?>> DRY_BRAMBLE_KEY = registerKey("dry_bramble");
    public static final ResourceKey<ConfiguredFeature<?,?>> WISPY_WEEDS_FEATURE = registerKey("wispy_weeds");
    public static final ResourceKey<ConfiguredFeature<?,?>> BULBLETS_PATCH_FEATURE = registerKey("bulblet_patch");*/

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?,?>> context){
        HolderGetter<Block> holdergetter = context.lookup(Registries.BLOCK);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        BlockPredicate blockpredicate = BlockPredicate.matchesBlocks();
        BlockStateProvider belowTrunkProvider = TreeConfiguration.defaultPlaceBelowTreeTrunkProvider(biomes);

        FeatureUtils.register(context, RUBBER_KEY, Feature.TREE, createRubberTree(
                TBlocks.RUBBER_LOG.get(),
                TBlocks.RUBBER_LEAVES.get(),
                belowTrunkProvider).build());
        FeatureUtils.register(context, FALLEN_RUBBER_KEY, Feature.FALLEN_TREE, createFallenRubberTree(TBlocks.RUBBER_LOG.get()).build());
    }

    public static FallenTreeConfiguration.FallenTreeConfigurationBuilder createFallenRubberTree(Block logBlock) {
        return new FallenTreeConfiguration.FallenTreeConfigurationBuilder(BlockStateProvider.simple(logBlock), UniformInt.of(4, 7))
                .logDecorators(
                        ImmutableList.of(
                                new AttachedToLogsDecorator(
                                        0.1f,
                                        new WeightedStateProvider(
                                                WeightedList.<BlockState>builder()
                                                        .add(Blocks.RED_MUSHROOM.defaultBlockState(), 5)
                                                        .add(Blocks.BROWN_MUSHROOM.defaultBlockState(), 4)
                                                        .add(TBlocks.RUBBER_LEAVES.get().defaultBlockState()
                                                                .setValue(LeavesBlock.PERSISTENT,false),1)
                                        ),
                                        List.of(Direction.UP)
                                )
                        )
                ).stumpDecorators(ImmutableList.of(TrunkVineDecorator.INSTANCE));
    }

    private static TreeConfiguration.TreeConfigurationBuilder createRubberTree(Block logBlock, Block leavesBlock, BlockStateProvider belowTrunkProvider) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(logBlock),
                new FancyTrunkPlacer(5, 9, 0),
                BlockStateProvider.simple(leavesBlock),
                new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(2), 1),
                new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(7)),
                belowTrunkProvider
        ).ignoreVines();
    }

    public static ResourceKey<net.minecraft.world.level.levelgen.feature.ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(Thingamajigs.MODID, name));
    }
}

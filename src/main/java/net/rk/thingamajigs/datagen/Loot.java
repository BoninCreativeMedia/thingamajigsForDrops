package net.rk.thingamajigs.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.rk.thingamajigs.block.TBlock;

import java.util.Set;

public class Loot extends BlockLootSubProvider {
    private static final Set<Item> RESISTANT_TO_EXPLOSIONS = Set.of();

    public Loot(HolderLookup.Provider registries) {
        super(RESISTANT_TO_EXPLOSIONS, FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    public void generate() {
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        HolderLookup.RegistryLookup<Item> items = this.registries.lookupOrThrow(Registries.ITEM);

        this.dropSelf(TBlock.NOT_QUITE.get());
        this.dropSelf(TBlock.STONE_CHAIR.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return TBlock.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
        // enable the filter when needed
        /*.filter(x -> !x.is(TBlock.NOT_QUITE)
                ).map(block -> (Block)block.value()).toList();*/
    }
}

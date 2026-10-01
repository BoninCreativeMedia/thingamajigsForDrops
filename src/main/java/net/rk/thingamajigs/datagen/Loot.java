package net.rk.thingamajigs.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.rk.thingamajigs.block.TBlocks;
import net.rk.thingamajigs.block.custom.ChairBlock;
import net.rk.thingamajigs.block.custom.GlowBlock;
import net.rk.thingamajigs.block.custom.TableBlock;

import java.util.List;
import java.util.Set;

public class Loot extends BlockLootSubProvider {
    private static final Set<Item> RESISTANT_TO_EXPLOSIONS = Set.of();

    public Loot(HolderLookup.Provider registries) {
        super(RESISTANT_TO_EXPLOSIONS, FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    public void generate() {
        HolderLookup.RegistryLookup<Block> blocks = this.registries.lookupOrThrow(Registries.BLOCK);
        HolderLookup.RegistryLookup<Enchantment> enchantments = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        HolderLookup.RegistryLookup<Item> items = this.registries.lookupOrThrow(Registries.ITEM);

        this.dropSelf(TBlocks.NOT_QUITE.get());
        this.add(TBlocks.CUSTOMIZABLE_COPYING_DECO.get(),noDrop());
        this.dropSelf(TBlocks.MYSTERIOUS_WOOL.get());
        this.dropSelf(TBlocks.OLD_TEAL_WOOL.get());
        // ain't typing that many blocks
        List<DeferredHolder<Block,? extends Block>> registeredBlocks = TBlocks.BLOCKS.getEntries().stream().filter(block -> block.value() instanceof ChairBlock || block.value() instanceof TableBlock || block.value() instanceof GlowBlock).toList();
        for(DeferredHolder<Block, ?> block : registeredBlocks){
            this.dropSelf(block.get());
        }
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return TBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
        // enable the filter when needed
        /*.filter(x -> !x.is(TBlocks.NOT_QUITE)
                ).map(block -> (Block)block.value()).toList();*/
    }
}

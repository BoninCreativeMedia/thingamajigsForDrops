package net.rk.thingamajigs.datagen;

import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.rk.thingamajigs.block.TBlocks;
import net.rk.thingamajigs.block.custom.ChairBlock;
import net.rk.thingamajigs.block.custom.GlowBlock;
import net.rk.thingamajigs.block.custom.TableBlock;
import net.rk.thingamajigs.block.custom.ThingamajigsDecorativeBlock;
import net.rk.thingamajigs.item.TItems;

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

        // rubber wood block
        this.add(TBlocks.RUBBER_LEAVES.get(),createLeavesDrops(TBlocks.RUBBER_LEAVES.get(),TBlocks.RUBBER_SAPLING.get(),0.15f));
        this.add(TBlocks.POTTED_RUBBER_SAPLING.get(),createPotFlowerItemTable(TBlocks.RUBBER_SAPLING.asItem()));
        this.dropSelf(TBlocks.RUBBER_SAPLING.get());
        this.dropSelf(TBlocks.RUBBER_PLANKS.get());
        this.dropSelf(TBlocks.RUBBER_LOG.get());
        this.dropSelf(TBlocks.RUBBER_WOOD.get());
        this.dropSelf(TBlocks.STRIPPED_RUBBER_LOG.get());
        this.dropSelf(TBlocks.STRIPPED_RUBBER_WOOD.get());
        this.dropSelf(TBlocks.RUBBER_STAIRS.get());
        this.dropSelf(TBlocks.RUBBER_TRAPDOOR.get());
        this.dropSelf(TBlocks.RUBBER_BUTTON.get());
        this.dropSelf(TBlocks.RUBBER_PRESSURE_PLATE.get());
        this.dropSelf(TBlocks.RUBBER_FENCE.get());
        this.dropSelf(TBlocks.RUBBER_FENCE_GATE.get());
        this.dropSelf(TBlocks.RUBBER_SHELF.get());
        this.dropSelf(TBlocks.RUBBER_SIGN.get());
        this.dropOther(TBlocks.RUBBER_WALL_SIGN.get(),TBlocks.RUBBER_SIGN.get().asItem());
        this.dropSelf(TBlocks.RUBBER_HANGING_SIGN.get());
        this.dropOther(TBlocks.RUBBER_WALL_HANGING_SIGN.get(),TBlocks.RUBBER_HANGING_SIGN.get().asItem());
        this.add(TBlocks.RUBBER_SLAB.get(),createSlabItemTable(TBlocks.RUBBER_SLAB.get()));
        this.add(TBlocks.RUBBER_DOOR.get(),createDoorTable(TBlocks.RUBBER_DOOR.get()));
        // blocks
        this.dropSelf(TBlocks.NOT_QUITE.get());
        this.dropSelf(TBlocks.CUSTOMIZABLE_COPYING_DECO.get());
        this.dropSelf(TBlocks.MYSTERIOUS_WOOL.get());
        this.dropSelf(TBlocks.OLD_TEAL_WOOL.get());
        // ain't typing that many blocks
        List<DeferredHolder<Block,? extends Block>> registeredBlocks = TBlocks.BLOCKS.getEntries().stream().filter(block -> block.value() instanceof ChairBlock || block.value() instanceof TableBlock || block.value() instanceof GlowBlock || block.value() instanceof ThingamajigsDecorativeBlock).toList();
        for(DeferredHolder<Block, ?> block : registeredBlocks){
            this.dropSelf(block.get());
        }
        this.dropOther(TBlocks.CLEAR_BULB.get(),TItems.CLEAR_BULB.asItem());
        this.dropOther(TBlocks.WALL_CLEAR_BULB.get(),TItems.CLEAR_BULB.asItem());
        this.dropOther(TBlocks.FULL_BULB.get(),TItems.FULL_BULB.asItem());
        this.dropOther(TBlocks.WALL_FULL_BULB.get(),TItems.FULL_BULB.asItem());
        this.dropOther(TBlocks.CLEAR_LANTERN.get(),TItems.CLEAR_LANTERN.asItem());
        this.dropOther(TBlocks.WALL_CLEAR_LANTERN.get(),TItems.CLEAR_LANTERN.asItem());
        this.dropOther(TBlocks.FULL_LANTERN.get(),TItems.FULL_LANTERN.asItem());
        this.dropOther(TBlocks.WALL_FULL_LANTERN.get(),TItems.FULL_LANTERN.asItem());
        this.dropOther(TBlocks.RED_PAPER_LANTERN.get(),TItems.RED_PAPER_LANTERN.asItem());
        this.dropOther(TBlocks.WALL_RED_PAPER_LANTERN.get(),TItems.RED_PAPER_LANTERN.asItem());
        this.dropOther(TBlocks.WHITE_PAPER_LANTERN.get(),TItems.WHITE_PAPER_LANTERN.asItem());
        this.dropOther(TBlocks.WALL_WHITE_PAPER_LANTERN.get(),TItems.WHITE_PAPER_LANTERN.asItem());
        // decorations
        this.add(TBlocks.HOSPITAL_BED.get(),(block) -> createSinglePropConditionTable(block,BedBlock.PART,BedPart.HEAD));
        this.add(TBlocks.ELECTRIC_HOSPITAL_BED.get(),(block) -> createSinglePropConditionTable(block,BedBlock.PART,BedPart.HEAD));
        this.dropSelf(TBlocks.CEILING_FAN.get());
        this.dropSelf(TBlocks.TUBE_MAN_DECO.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return TBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
        // enable the filter when needed
        /*.filter(x -> !x.is(TBlocks.NOT_QUITE)
                ).map(block -> (Block)block.value()).toList();*/
    }
}

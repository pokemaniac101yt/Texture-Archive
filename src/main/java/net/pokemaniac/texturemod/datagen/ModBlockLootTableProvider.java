package net.pokemaniac.texturemod.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.pokemaniac.texturemod.block.ModBlocks;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get());

        dropSelf(ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_131655.get());
        dropSelf(ModBlocks.COBBLESTONE_STAIRS_PRE_CLASSIC_RD_131655.get());
        add(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_131655.get(), createSlabItemTable(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_131655.get()));
        dropSelf(ModBlocks.COBBLESTONE_WALL_PRE_CLASSIC_RD_131655.get());

        add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get(), (block -> createSingleItemTableWithSilkTouch(block, ModBlocks.DIRT_PRE_CLASSIC_RD_20090515)));
        dropSelf(ModBlocks.DIRT_PRE_CLASSIC_RD_20090515.get());

        dropSelf(ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_20090515.get());
        dropSelf(ModBlocks.COBBLESTONE_STAIRS_PRE_CLASSIC_RD_20090515.get());
        add(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_20090515.get(), createSlabItemTable(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_20090515.get()));
        dropSelf(ModBlocks.COBBLESTONE_WALL_PRE_CLASSIC_RD_20090515.get());

        add(ModBlocks.STONE_PRE_CLASSIC_RD_20090515.get(), block -> createSingleItemTableWithSilkTouch(block, ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_20090515));
        dropSelf(ModBlocks.STONE_STAIRS_PRE_CLASSIC_RD_20090515.get());
        add(ModBlocks.STONE_SLAB_PRE_CLASSIC_RD_20090515.get(), createSlabItemTable(ModBlocks.STONE_SLAB_PRE_CLASSIC_RD_20090515.get()));
        dropSelf(ModBlocks.STONE_PRESSURE_PLATE_PRE_CLASSIC_RD_20090515.get());
        dropSelf(ModBlocks.STONE_BUTTON_PRE_CLASSIC_RD_20090515.get());

        dropSelf(ModBlocks.OAK_PLANKS_PRE_CLASSIC_RD_20090515.get());
        dropSelf(ModBlocks.OAK_STAIRS_PRE_CLASSIC_RD_20090515.get());
        add(ModBlocks.OAK_SLAB_PRE_CLASSIC_RD_20090515.get(), createSlabItemTable(ModBlocks.OAK_SLAB_PRE_CLASSIC_RD_20090515.get()));
        dropSelf(ModBlocks.OAK_FENCE_PRE_CLASSIC_RD_20090515.get());
        dropSelf(ModBlocks.OAK_FENCE_GATE_PRE_CLASSIC_RD_20090515.get());
        dropSelf(ModBlocks.OAK_PRESSURE_PLATE_PRE_CLASSIC_RD_20090515.get());
        dropSelf(ModBlocks.OAK_BUTTON_PRE_CLASSIC_RD_20090515.get());

        dropSelf(ModBlocks.SPONGE_CLASSIC_0_0_19a.get());
        dropSelf(ModBlocks.WET_SPONGE_CLASSIC_0_0_19a.get());

        dropSelf(ModBlocks.OBSIDIAN_CLASSIC_0_28.get());

        dropSelf(ModBlocks.SANDSTONE_BETA_1_2.get());
        add(ModBlocks.SANDSTONE_SLAB_BETA_1_2.get(), createSlabItemTable(ModBlocks.SANDSTONE_SLAB_BETA_1_2.get()));
        dropSelf(ModBlocks.SANDSTONE_STAIRS_BETA_1_2.get());
        dropSelf(ModBlocks.SANDSTONE_WALL_BETA_1_2.get());


        dropSelf(ModBlocks.ANEYRA_SPONGE_DEMO.get());
        dropSelf(ModBlocks.ANEYRA_WET_SPONGE_DEMO.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}

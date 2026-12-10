package net.pokemaniac.texturemod.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.pokemaniac.texturemod.TextureArchive;
import net.pokemaniac.texturemod.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, TextureArchive.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.ANIMALS_SPAWNABLE_ON)
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS)
                .add(ModBlocks.BEDROCK_CLASSIC_0_0_12a.get());

        tag(BlockTags.CONVERTABLE_TO_MUD)
                .add(ModBlocks.DIRT_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.DIRT)
                .add(ModBlocks.DIRT_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.DRAGON_IMMUNE)
                .add(ModBlocks.BEDROCK_CLASSIC_0_0_12a.get())
                .add(ModBlocks.OBSIDIAN_CLASSIC_0_28.get());

        tag(BlockTags.FEATURES_CANNOT_REPLACE)
                .add(ModBlocks.BEDROCK_CLASSIC_0_0_12a.get());

        tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.OAK_FENCE_GATE_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.FOXES_SPAWNABLE_ON)
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.FROGS_SPAWNABLE_ON)
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.GEODE_INVALID_BLOCKS)
                .add(ModBlocks.BEDROCK_CLASSIC_0_0_12a.get());

        tag(BlockTags.GRASS_BLOCKS)
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.INFINIBURN_END)
                .add(ModBlocks.BEDROCK_CLASSIC_0_0_12a.get());

        tag(BlockTags.INFINIBURN_OVERWORLD)
                .add(ModBlocks.BEDROCK_CLASSIC_0_0_12a.get());

        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ModBlocks.SPONGE_CLASSIC_0_0_19a.get())
                .add(ModBlocks.WET_SPONGE_CLASSIC_0_0_19a.get());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.COBBLESTONE_STAIRS_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.COBBLESTONE_STAIRS_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.STONE_STAIRS_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.STONE_PRESSURE_PLATE_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.SANDSTONE_BETA_1_2.get())
                .add(ModBlocks.SANDSTONE_SLAB_BETA_1_2.get())
                .add(ModBlocks.SANDSTONE_STAIRS_BETA_1_2.get())
                .add(ModBlocks.OBSIDIAN_CLASSIC_0_28.get());

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.DIRT_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                .add(ModBlocks.SANDSTONE_BETA_1_2.get());

        tag(BlockTags.PARROTS_SPAWNABLE_ON)
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.PLANKS)
                .add(ModBlocks.OAK_PLANKS_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.RABBITS_SPAWNABLE_ON)
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.SCULK_REPLACEABLE)
                .add(ModBlocks.SANDSTONE_BETA_1_2.get());

        tag(BlockTags.SLABS)
                .add(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.STONE_SLAB_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.SANDSTONE_SLAB_BETA_1_2.get());

        tag(BlockTags.SNIFFER_DIGGABLE_BLOCK)
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.STAIRS)
                .add(ModBlocks.COBBLESTONE_STAIRS_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.COBBLESTONE_STAIRS_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.STONE_STAIRS_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.STONE_SLAB_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.STONE_BUTTONS)
                .add(ModBlocks.STONE_BUTTON_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.STONE_PRESSURE_PLATES)
                .add(ModBlocks.STONE_PRESSURE_PLATE_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.SUPPORTS_BIG_DRIPLEAF)
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.DIRT_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.VALID_SPAWN)
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.WALLS)
                .add(ModBlocks.COBBLESTONE_WALL_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.COBBLESTONE_WALL_PRE_CLASSIC_RD_20090515.get())
                .add(ModBlocks.SANDSTONE_WALL_BETA_1_2.get());

        tag(BlockTags.WITHER_IMMUNE)
                .add(ModBlocks.BEDROCK_CLASSIC_0_0_12a.get());

        tag(BlockTags.WOODEN_BUTTONS)
                .add(ModBlocks.OAK_BUTTON_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.WOODEN_FENCES)
                .add(ModBlocks.OAK_FENCE_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.WOODEN_PRESSURE_PLATES)
                .add(ModBlocks.OAK_PRESSURE_PLATE_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.WOODEN_SLABS)
                .add(ModBlocks.OAK_SLAB_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.WOODEN_STAIRS)
                .add(ModBlocks.OAK_STAIRS_PRE_CLASSIC_RD_20090515.get());

        tag(BlockTags.WOLVES_SPAWNABLE_ON)
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get())
                .add(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get());

    }
}

package net.pokemaniac.texturemod.datagen;

import com.google.common.collect.ImmutableMap;
import net.aneyra.datagen.AneyraBlockModelGenerators;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.pokemaniac.texturemod.TextureArchive;
import net.pokemaniac.texturemod.block.ModBlocks;
import net.pokemaniac.texturemod.item.ModItems;

import javax.annotation.Nullable;
import java.util.Map;

import static net.minecraft.client.data.models.BlockModelGenerators.createSimpleBlock;
import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, TextureArchive.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.WOODEN_CHISEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.STONE_CHISEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.GOLDEN_CHISEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.COPPER_CHISEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.IRON_CHISEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.DIAMOND_CHISEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.NETHERITE_CHISEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModels.generateFlatItem(
                ModItems.WATER_BUCKET_OLD.get(),
                ModelTemplates.FLAT_ITEM
        );

        itemModels.generateFlatItem(
                ModItems.LAVA_BUCKET_OLD.get(),
                ModelTemplates.FLAT_ITEM
        );




        blockModels.createTrivialCube(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655.get());

        blockModels.family(ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_131655.get())
                .stairs(ModBlocks.COBBLESTONE_STAIRS_PRE_CLASSIC_RD_131655.get())
                .slab(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_131655.get())
                .wall(ModBlocks.COBBLESTONE_WALL_PRE_CLASSIC_RD_131655.get());

        blockModels.createTrivialCube(ModBlocks.DIRT_PRE_CLASSIC_RD_20090515.get());

        blockModels.createTrivialBlock(
                ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515.get(),
                TexturedModel.createDefault(block -> new TextureMapping()
                                .put(TextureSlot.SIDE,
                                        TextureMapping.getBlockTexture(block, "_side"))
                                .put(TextureSlot.TOP,
                                        TextureMapping.getBlockTexture(block, "_top"))
                                .put(TextureSlot.BOTTOM,
                                        TextureMapping.getBlockTexture(ModBlocks.DIRT_PRE_CLASSIC_RD_20090515.get())),
                        ModelTemplates.CUBE_BOTTOM_TOP));

        blockModels.family(ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_20090515.get())
                .stairs(ModBlocks.COBBLESTONE_STAIRS_PRE_CLASSIC_RD_20090515.get())
                .slab(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_20090515.get())
                .wall(ModBlocks.COBBLESTONE_WALL_PRE_CLASSIC_RD_20090515.get());

        AneyraBlockModelGenerators.registerBlockStateGenerator(
                ModBlocks.STONE_PRE_CLASSIC_RD_20090515.get(),
                BlockModelGenerators::createMirroredCubeGenerator
        );

        blockModels.family(ModBlocks.STONE_PRE_CLASSIC_RD_20090515.get())
                .stairs(ModBlocks.STONE_STAIRS_PRE_CLASSIC_RD_20090515.get())
                .slab(ModBlocks.STONE_SLAB_PRE_CLASSIC_RD_20090515.get())
                .button(ModBlocks.STONE_BUTTON_PRE_CLASSIC_RD_20090515.get())
                .pressurePlate(ModBlocks.STONE_PRESSURE_PLATE_PRE_CLASSIC_RD_20090515.get());

        blockModels.family(ModBlocks.OAK_PLANKS_PRE_CLASSIC_RD_20090515.get())
                .stairs(ModBlocks.OAK_STAIRS_PRE_CLASSIC_RD_20090515.get())
                .slab(ModBlocks.OAK_SLAB_PRE_CLASSIC_RD_20090515.get())
                .fence(ModBlocks.OAK_FENCE_PRE_CLASSIC_RD_20090515.get())
                .fenceGate(ModBlocks.OAK_FENCE_GATE_PRE_CLASSIC_RD_20090515.get())
                .pressurePlate(ModBlocks.OAK_PRESSURE_PLATE_PRE_CLASSIC_RD_20090515.get())
                .button(ModBlocks.OAK_BUTTON_PRE_CLASSIC_RD_20090515.get());

        blockModels.createTrivialCube(ModBlocks.BEDROCK_CLASSIC_0_0_12a.get());

        blockModels.createTrivialCube(ModBlocks.SPONGE_CLASSIC_0_0_19a.get());
        blockModels.createTrivialCube(ModBlocks.WET_SPONGE_CLASSIC_0_0_19a.get());

        blockModels.createTrivialCube(ModBlocks.OBSIDIAN_CLASSIC_0_28.get());

        AneyraBlockModelGenerators.registerTexturedModel(
                ModBlocks.SANDSTONE_BETA_1_2.get(),
                TexturedModel.TOP_BOTTOM_WITH_WALL
        );

        blockModels.family(ModBlocks.SANDSTONE_BETA_1_2.get())
                .stairs(ModBlocks.SANDSTONE_STAIRS_BETA_1_2.get())
                .slab(ModBlocks.SANDSTONE_SLAB_BETA_1_2.get())
                .wall(ModBlocks.SANDSTONE_WALL_BETA_1_2.get());

        blockModels.createTrivialCube(ModBlocks.ANEYRA_SPONGE_DEMO.get());
        blockModels.createTrivialCube(ModBlocks.ANEYRA_WET_SPONGE_DEMO.get());

        blockModels.createParticleOnlyBlock(
                ModBlocks.WATER_CLASSIC_0_0_12a.get()
        );

        blockModels.createParticleOnlyBlock(
                ModBlocks.WATER_ANEYRA_DEMO.get(),
                ModBlocks.WATER_CLASSIC_0_0_12a.get()
        );

        blockModels.createParticleOnlyBlock(
                ModBlocks.LAVA_CLASSIC_0_0_12a.get()
        );

        blockModels.createParticleOnlyBlock(
                ModBlocks.LAVA_CLASSIC_0_0_13a.get()
        );

    }


}

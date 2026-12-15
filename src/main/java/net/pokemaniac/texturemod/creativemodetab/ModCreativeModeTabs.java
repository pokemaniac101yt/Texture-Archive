package net.pokemaniac.texturemod.creativemodetab;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.pokemaniac.texturemod.TextureArchive;
import net.pokemaniac.texturemod.block.ModBlocks;
import net.pokemaniac.texturemod.item.ModItems;

public class ModCreativeModeTabs {
    public static final CreativeModeTab PRE_CLASSIC_BLOCKS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "01_pre_classic_blocks"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_131655))
                    .title(Component.translatable("creativetab.texturemod.pre_classic_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_131655);

                        output.accept(ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_131655);
                        output.accept(ModBlocks.COBBLESTONE_STAIRS_PRE_CLASSIC_RD_131655);
                        output.accept(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_131655);
                        output.accept(ModBlocks.COBBLESTONE_WALL_PRE_CLASSIC_RD_131655);

                        output.accept(ModBlocks.GRASS_BLOCK_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.DIRT_PRE_CLASSIC_RD_20090515);

                        output.accept(ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.COBBLESTONE_STAIRS_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.COBBLESTONE_SLAB_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.COBBLESTONE_WALL_PRE_CLASSIC_RD_20090515);

                        output.accept(ModBlocks.STONE_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.STONE_STAIRS_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.STONE_SLAB_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.STONE_PRESSURE_PLATE_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.STONE_BUTTON_PRE_CLASSIC_RD_20090515);

                        output.accept(ModBlocks.OAK_PLANKS_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.OAK_STAIRS_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.OAK_SLAB_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.OAK_FENCE_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.OAK_FENCE_GATE_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.OAK_PRESSURE_PLATE_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.OAK_BUTTON_PRE_CLASSIC_RD_20090515);
                    }).build());

    public static final CreativeModeTab CLASSIC_BLOCKS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "02_classic_blocks"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.BEDROCK_CLASSIC_0_0_12a))
                    .title(Component.translatable("creativetab.texturemod.classic_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.BEDROCK_CLASSIC_0_0_12a);
                        output.accept(ModBlocks.END_STONE_CLASSIC_0_0_14a);
                        output.accept(ModBlocks.COAL_ORE_CLASSIC_0_0_14a);
                        output.accept(ModBlocks.SPONGE_CLASSIC_0_0_19a);
                        output.accept(ModBlocks.WET_SPONGE_CLASSIC_0_0_19a);
                        output.accept(ModBlocks.OBSIDIAN_CLASSIC_0_28);
                    }).build());

    public static final CreativeModeTab BETA_BLOCKS_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "04_beta_blocks"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.SANDSTONE_BETA_1_2))
                    .title(Component.translatable("creativetab.texturemod.beta_blocks"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModBlocks.SANDSTONE_BETA_1_2);
                        output.accept(ModBlocks.SANDSTONE_STAIRS_BETA_1_2);
                        output.accept(ModBlocks.SANDSTONE_SLAB_BETA_1_2);
                        output.accept(ModBlocks.SANDSTONE_WALL_BETA_1_2);

                    }).build());

    public static final CreativeModeTab ANEYRA_DEMO_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "05_aneyra_demo"),
            FabricCreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.ANEYRA_SPONGE_DEMO))
                    .title(Component.literal("Aneyra DEMO"))
                    .displayItems(((parameters, output) -> {
                        output.accept(Blocks.COMMAND_BLOCK);
                        output.accept(Items.DEBUG_STICK);

                        output.accept(Items.BUCKET);
                        output.accept(Items.WATER_BUCKET);
                        output.accept(ModItems.WATER_BUCKET_OLD);
                        output.accept(Items.LAVA_BUCKET);
                        output.accept(ModItems.LAVA_BUCKET_OLD);

                        output.accept(Blocks.DIORITE);
                        output.accept(Blocks.DIORITE_WALL);
                        output.accept(Items.BRUSH);

                        output.accept(ModBlocks.SANDSTONE_BETA_1_2);
                        output.accept(ModBlocks.SANDSTONE_STAIRS_BETA_1_2);
                        output.accept(ModBlocks.SANDSTONE_SLAB_BETA_1_2);
                        output.accept(ModBlocks.SANDSTONE_WALL_BETA_1_2);

                        output.accept(ModBlocks.SPONGE_CLASSIC_0_0_19a);
                        output.accept(ModBlocks.WET_SPONGE_CLASSIC_0_0_19a);
                        output.accept(ModBlocks.ANEYRA_SPONGE_DEMO);
                        output.accept(ModBlocks.ANEYRA_WET_SPONGE_DEMO);

                        output.accept(Blocks.COBBLESTONE);
                        output.accept(Blocks.STONE);
                        output.accept(Blocks.OBSIDIAN);
                        output.accept(ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.STONE_PRE_CLASSIC_RD_20090515);
                        output.accept(ModBlocks.OBSIDIAN_CLASSIC_0_28);
                    })).build());

    public static void registerModCreativeModeTabs() {
        TextureArchive.LOGGER.info("Registering Creative Mode Tabs for " + TextureArchive.MOD_ID);
    }
}

package net.pokemaniac.texturemod.creativemodetab;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.pokemaniac.texturemod.TextureArchive;
import net.pokemaniac.texturemod.block.ModBlocks;
import net.pokemaniac.texturemod.item.ModItems;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TextureArchive.MOD_ID);

    public static final Supplier<CreativeModeTab> PRE_CLASSIC_BLOCKS = CREATIVE_MODE_TABS.register("pre_classic_blocks_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_131655))
                    .title(Component.translatable("creativetab.texturemod.pre_classic_blocks"))
                    .withTabsAfter(Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "classic_blocks_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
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

    public static final Supplier<CreativeModeTab> CLASSIC_BLOCKS = CREATIVE_MODE_TABS.register("classic_blocks_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.BEDROCK_CLASSIC_0_0_12a))
                    .title(Component.translatable("creativetab.texturemod.classic_blocks"))
                    .withTabsAfter(Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "beta_blocks_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.BEDROCK_CLASSIC_0_0_12a);
                        output.accept(ModBlocks.SPONGE_CLASSIC_0_0_19a);
                        output.accept(ModBlocks.WET_SPONGE_CLASSIC_0_0_19a);
                        output.accept(ModBlocks.OBSIDIAN_CLASSIC_0_28);
                    }).build());

    public static final Supplier<CreativeModeTab> BETA_BLOCKS = CREATIVE_MODE_TABS.register("beta_blocks_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.SANDSTONE_BETA_1_2))
                    .title(Component.translatable("creativetab.texturemod.beta_blocks"))
                    .withTabsAfter(Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "aneyra_blocks_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.SANDSTONE_BETA_1_2);
                        output.accept(ModBlocks.SANDSTONE_SLAB_BETA_1_2);
                        output.accept(ModBlocks.SANDSTONE_STAIRS_BETA_1_2);
                        output.accept(ModBlocks.SANDSTONE_WALL_BETA_1_2);
                    }).build());

    public static final Supplier<CreativeModeTab> ANEYRA_DEMO = CREATIVE_MODE_TABS.register("aneyra_demo_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.ANEYRA_SPONGE_DEMO))
                    .title(Component.translatable("creativetab.texturemod.aneyra_demo"))
                    .displayItems((itemDisplayParameters, output) -> {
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
                    }).build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }

}

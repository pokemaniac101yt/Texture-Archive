package net.pokemaniac.texturemod.block;

import net.aneyra.block.AneyraBlockProperties;
import net.aneyra.block.AneyraSpongeBlock;
import net.aneyra.block.AneyraWetSpongeBlock;
import net.aneyra.fluid.AneyraLiquidBlock;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.pokemaniac.texturemod.TextureArchive;
import net.pokemaniac.texturemod.block.FlammableBlocks.*;
import net.pokemaniac.texturemod.fluid.ModFluids;
import net.pokemaniac.texturemod.item.ModItems;
import net.pokemaniac.texturemod.tooltip.ModTooltips;
import net.pokemaniac.texturemod.tooltip.TooltipItemProvider;

import java.util.function.Function;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(TextureArchive.MOD_ID);


    /*
    PRE-CLASSIC RD-131655
     */

    public static final DeferredBlock<Block> GRASS_BLOCK_PRE_CLASSIC_RD_131655 =
            registerBlock("grass_block_pre_classic_rd_131655",
                    properties -> new GrassBlock(
                            properties
                                    .mapColor(MapColor.GRASS)
                                    .randomTicks()
                                    .strength(0.6F)
                                    .sound(SoundType.GRASS)
                    ),
                    ModTooltips.CAVE_GAME_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_131655_TOOLTIP
            );

    public static final DeferredBlock<Block> COBBLESTONE_PRE_CLASSIC_RD_131655 =
            registerBlock("cobblestone_pre_classic_rd_131655",
                    properties -> new Block(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                    ),
                    ModTooltips.CAVE_GAME_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_131655_TOOLTIP
            );

    public static final DeferredBlock<Block> COBBLESTONE_STAIRS_PRE_CLASSIC_RD_131655 =
            registerBlock("cobblestone_stairs_pre_classic_rd_131655",
                    properties -> new StairBlock(
                            COBBLESTONE_PRE_CLASSIC_RD_131655.get().defaultBlockState(),
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                    ),
                    ModTooltips.CAVE_GAME_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_131655_TOOLTIP
            );

    public static final DeferredBlock<Block> COBBLESTONE_SLAB_PRE_CLASSIC_RD_131655 =
            registerBlock("cobblestone_slab_pre_classic_rd_131655",
                    properties -> new SlabBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                    ),
                    ModTooltips.CAVE_GAME_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_131655_TOOLTIP
            );

    public static final DeferredBlock<Block> COBBLESTONE_WALL_PRE_CLASSIC_RD_131655 =
            registerBlock("cobblestone_wall_pre_classic_rd_131655",
                    properties -> new WallBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                                    .forceSolidOn()
                    ),
                    ModTooltips.CAVE_GAME_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_131655_TOOLTIP
            );


    /*
    PRE-CLASSIC RD-20090515
    */

    public static final DeferredBlock<Block> GRASS_BLOCK_PRE_CLASSIC_RD_20090515 =
            registerBlock("grass_block_pre_classic_rd_20090515",
                    properties -> new GrassBlock(
                            properties
                                    .mapColor(MapColor.GRASS)
                                    .randomTicks()
                                    .strength(0.6F)
                                    .sound(SoundType.GRASS)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> DIRT_PRE_CLASSIC_RD_20090515 =
            registerBlock("dirt_pre_classic_rd_20090515",
                    properties -> new Block(
                            properties
                                    .mapColor(MapColor.DIRT)
                                    .strength(0.5F)
                                    .sound(SoundType.GRAVEL)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> COBBLESTONE_PRE_CLASSIC_RD_20090515 =
            registerBlock("cobblestone_pre_classic_rd_20090515",
                    properties -> new Block(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> COBBLESTONE_STAIRS_PRE_CLASSIC_RD_20090515 =
            registerBlock("cobblestone_stairs_pre_classic_rd_20090515",
                    properties -> new StairBlock(
                            COBBLESTONE_PRE_CLASSIC_RD_20090515.get().defaultBlockState(),
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> COBBLESTONE_SLAB_PRE_CLASSIC_RD_20090515 =
            registerBlock("cobblestone_slab_pre_classic_rd_20090515",
                    properties -> new SlabBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> COBBLESTONE_WALL_PRE_CLASSIC_RD_20090515 =
            registerBlock("cobblestone_wall_pre_classic_rd_20090515",
                    properties -> new WallBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                                    .forceSolidOn()
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> STONE_PRE_CLASSIC_RD_20090515 =
            registerBlock("stone_pre_classic_rd_20090515",
                    properties -> new Block(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> STONE_STAIRS_PRE_CLASSIC_RD_20090515 =
            registerBlock("stone_stairs_pre_classic_rd_20090515",
                    properties -> new StairBlock(
                            STONE_PRE_CLASSIC_RD_20090515.get().defaultBlockState(),
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
                    );

    public static final DeferredBlock<Block> STONE_SLAB_PRE_CLASSIC_RD_20090515 =
            registerBlock("stone_slab_pre_classic_rd_20090515",
                    properties -> new SlabBlock(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(1.5F, 6.0F)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
                    );

    public static final DeferredBlock<Block> STONE_PRESSURE_PLATE_PRE_CLASSIC_RD_20090515 =
            registerBlock("stone_pressure_plate_pre_classic_rd_20090515",
                    properties -> new PressurePlateBlock(
                            BlockSetType.STONE,
                            properties
                                    .mapColor(MapColor.STONE)
                                    .forceSolidOn()
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .noCollision()
                                    .strength(0.5F)
                                    .pushReaction(PushReaction.DESTROY)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> STONE_BUTTON_PRE_CLASSIC_RD_20090515 =
            registerBlock("stone_button_pre_classic_rd_20090515",
                    properties -> new ButtonBlock(
                            BlockSetType.STONE,
                            20,
                            properties
                                    .noCollision()
                                    .strength(0.5F)
                                    .pushReaction(PushReaction.DESTROY)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> OAK_PLANKS_PRE_CLASSIC_RD_20090515 =
            registerBlock("oak_planks_pre_classic_rd_20090515",
                    properties -> new FlammableBlock(
                            properties
                                    .mapColor(MapColor.WOOD)
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.0F, 3.0F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava(),
                            5,
                            20
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );


    public static final DeferredBlock<Block> OAK_STAIRS_PRE_CLASSIC_RD_20090515 =
            registerBlock("oak_stairs_pre_classic_rd_20090515",
                    properties -> new FlammableStairBlock(
                            OAK_PLANKS_PRE_CLASSIC_RD_20090515.get().defaultBlockState(),
                            properties
                                    .mapColor(MapColor.WOOD)
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.0F, 3.0F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava(),
                            5,
                            20
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> OAK_SLAB_PRE_CLASSIC_RD_20090515 =
            registerBlock("oak_slab_pre_classic_rd_20090515",
                    properties -> new FlammableSlabBlock(
                            properties
                                .mapColor(MapColor.WOOD)
                                .instrument(NoteBlockInstrument.BASS)
                                .strength(2.0F, 3.0F)
                                .sound(SoundType.WOOD)
                                .ignitedByLava(),
                            5,
                            20
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> OAK_FENCE_PRE_CLASSIC_RD_20090515 =
            registerBlock("oak_fence_pre_classic_rd_20090515",
                    properties -> new FlammableFenceBlock(
                            properties
                                    .mapColor(OAK_PLANKS_PRE_CLASSIC_RD_20090515.get().defaultMapColor())
                                    .forceSolidOn()
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.0F, 3.0F)
                                    .sound(SoundType.WOOD)
                                    .ignitedByLava(),
                            5,
                            20

                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> OAK_FENCE_GATE_PRE_CLASSIC_RD_20090515 =
            registerBlock("oak_fence_gate_pre_classic_rd_20090515",
                    properties -> new FlammableFenceGateBlock(
                            WoodType.OAK,
                            properties
                                    .mapColor(OAK_PLANKS_PRE_CLASSIC_RD_20090515.get().defaultMapColor())
                                    .forceSolidOn()
                                    .instrument(NoteBlockInstrument.BASS)
                                    .strength(2.0F, 3.0F)
                                    .ignitedByLava(),
                            5,
                            20
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> OAK_PRESSURE_PLATE_PRE_CLASSIC_RD_20090515 =
            registerBlock("oak_pressure_plate_pre_classic_rd_20090515",
                    properties -> new PressurePlateBlock(
                            BlockSetType.OAK,
                            properties
                                    .mapColor(OAK_PLANKS_PRE_CLASSIC_RD_20090515.get().defaultMapColor())
                                    .forceSolidOn()
                                    .instrument(NoteBlockInstrument.BASS)
                                    .noCollision()
                                    .strength(0.5F)
                                    .ignitedByLava()
                                    .pushReaction(PushReaction.DESTROY)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    public static final DeferredBlock<Block> OAK_BUTTON_PRE_CLASSIC_RD_20090515 =
            registerBlock("oak_button_pre_classic_rd_20090515",
                    properties -> new ButtonBlock(
                            BlockSetType.OAK,
                            30,
                            properties
                                    .noCollision()
                                    .strength(0.5F)
                                    .pushReaction(PushReaction.DESTROY)
                    ),
                    ModTooltips.ORDER_OF_THE_STONE_TOOLTIP,
                    ModTooltips.PRE_CLASSIC_RD_20090515_TOOLTIP
            );

    /*
    CLASSIC 0.0.12a
     */

    public static final DeferredBlock<Block> BEDROCK_CLASSIC_0_0_12a =
            registerBlock("bedrock_classic_0_0_12a",
                    properties -> new Block(
                            properties
                                    .mapColor(MapColor.STONE)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .strength(-1.0F, 3600000.0F)
                                    .noLootTable()
                                    .isValidSpawn(Blocks::never)
                    ),
                    ModTooltips.CLASSIC_0_0_12a_TOOLTIP
            );

    public static final DeferredBlock<Block> SPONGE_CLASSIC_0_0_19a =
            registerBlock("sponge_classic_0_0_19a",
                    properties -> new OriginalSpongeBlock(
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .strength(0.6F)
                                    .sound(SoundType.SPONGE),

                            AneyraBlockProperties.SpongeProperties.of()
                                    .wetSponge(ModBlocks.WET_SPONGE_CLASSIC_0_0_19a::get)
                    )
            );

    public static final DeferredBlock<Block> WET_SPONGE_CLASSIC_0_0_19a =
            registerBlock("wet_sponge_classic_0_0_19a",
                    properties -> new AneyraWetSpongeBlock(
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .strength(0.6F)
                                    .sound(SoundType.WET_SPONGE),

                            AneyraBlockProperties.WetSpongeProperties.of()
                                    .sponge(ModBlocks.SPONGE_CLASSIC_0_0_19a::get)
                    )
            );

    public static final DeferredBlock<Block> OBSIDIAN_CLASSIC_0_28 = registerBlock(
            "obsidian_classic_0_28",
            properties -> new Block(
                    properties
                            .mapColor(MapColor.COLOR_BLACK)
                            .instrument(NoteBlockInstrument.BASEDRUM)
                            .requiresCorrectToolForDrops()
                            .strength(50.0F, 1200.0F)
            ),
            ModTooltips.CLASSIC_0_28_TOOLTIP
    );

    public static final DeferredBlock<Block> SANDSTONE_BETA_1_2 =
            registerBlock("sandstone_beta_1_2",
                    properties -> new Block(
                            properties
                                    .mapColor(MapColor.SAND)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(0.8F)
                    ),
                    ModTooltips.BETA_1_2_TOOLTIP
            );

    public static final DeferredBlock<Block> SANDSTONE_SLAB_BETA_1_2 =
            registerBlock("sandstone_slab_beta_1_2",
                    properties -> new SlabBlock(
                            properties
                                    .mapColor(MapColor.SAND)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                    ),
                    ModTooltips.BETA_1_2_TOOLTIP
            );

    public static final DeferredBlock<Block> SANDSTONE_STAIRS_BETA_1_2 =
            registerBlock("sandstone_stairs_beta_1_2",
                    properties -> new StairBlock(
                            SANDSTONE_BETA_1_2.get().defaultBlockState(),
                            properties
                                    .mapColor(MapColor.SAND)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(2.0F, 6.0F)
                    ),
                    ModTooltips.BETA_1_2_TOOLTIP
            );

    public static final DeferredBlock<Block> SANDSTONE_WALL_BETA_1_2 =
            registerBlock("sandstone_wall_beta_1_2",
                    properties -> new WallBlock(
                            properties
                                    .mapColor(MapColor.SAND)
                                    .instrument(NoteBlockInstrument.BASEDRUM)
                                    .requiresCorrectToolForDrops()
                                    .strength(0.8F)
                                    .forceSolidOn()
                    ),
                    ModTooltips.BETA_1_2_TOOLTIP
            );




    public static final DeferredBlock<Block> ANEYRA_SPONGE_DEMO = registerBlock(
            "aneyra_sponge_demo",
            properties -> new AneyraSpongeBlock(
                    properties
                            .mapColor(MapColor.COLOR_YELLOW)
                            .strength(0.6F)
                            .sound(SoundType.SPONGE),
                    AneyraBlockProperties.SpongeProperties.of()
                            .fluid(FluidTags.LAVA)
                            .wetSponge(ModBlocks.ANEYRA_WET_SPONGE_DEMO::get)
            )
    );

    public static final DeferredBlock<Block> ANEYRA_WET_SPONGE_DEMO =
            registerBlock("aneyra_wet_sponge_demo",
                    properties -> new AneyraWetSpongeBlock(
                            properties
                                    .mapColor(MapColor.COLOR_YELLOW)
                                    .strength(0.6F)
                                    .sound(SoundType.WET_SPONGE),

                            AneyraBlockProperties.WetSpongeProperties.of()
                                    .sponge(ModBlocks.ANEYRA_SPONGE_DEMO::get)
                    )
            );




    public static final DeferredBlock<AneyraLiquidBlock>
            WATER_CLASSIC_0_0_12a = BLOCKS.registerBlock(
            "water_classic_0_0_12a",
            properties -> new AneyraLiquidBlock(
                    ModFluids.WATER_CLASSIC_0_0_12a.get(),
                    properties
                            .mapColor(MapColor.WATER)
                            .replaceable()
                            .noCollision()
                            .strength(100.0F)
                            .pushReaction(PushReaction.DESTROY)
                            .noLootTable()
                            .liquid()
                            .sound(SoundType.EMPTY)
            )
    );

    public static final DeferredBlock<AneyraLiquidBlock>
            WATER_ANEYRA_DEMO = BLOCKS.registerBlock(
            "water_aneyra_demo",
            properties -> new AneyraLiquidBlock(
                    ModFluids.WATER_ANEYRA_DEMO.get(),
                    properties
                            .mapColor(MapColor.WATER)
                            .replaceable()
                            .noCollision()
                            .strength(100.0F)
                            .pushReaction(PushReaction.DESTROY)
                            .noLootTable()
                            .liquid()
                            .sound(SoundType.EMPTY)
            )
    );

    public static final DeferredBlock<AneyraLiquidBlock>
            LAVA_CLASSIC_0_0_12a = BLOCKS.registerBlock(
            "lava_classic_0_0_12a",
            properties -> new AneyraLiquidBlock(
                    ModFluids.LAVA_CLASSIC_0_0_12a.get(),
                    properties
                            .mapColor(MapColor.FIRE)
                            .replaceable()
                            .noCollision()
                            .randomTicks()
                            .strength(100.0F)
                            .lightLevel(state -> 15)
                            .pushReaction(PushReaction.DESTROY)
                            .noLootTable()
                            .liquid()
                            .sound(SoundType.EMPTY),
                    OBSIDIAN_CLASSIC_0_28.get(),
                    COBBLESTONE_PRE_CLASSIC_RD_131655.get()
            )
    );

    public static final DeferredBlock<AneyraLiquidBlock>
            LAVA_CLASSIC_0_0_13a = BLOCKS.registerBlock(
            "lava_classic_0_0_13a",
            properties -> new AneyraLiquidBlock(
                    ModFluids.LAVA_CLASSIC_0_0_13a.get(),
                    properties
                            .mapColor(MapColor.FIRE)
                            .replaceable()
                            .noCollision()
                            .randomTicks()
                            .strength(100.0F)
                            .lightLevel(state -> 15)
                            .pushReaction(PushReaction.DESTROY)
                            .noLootTable()
                            .liquid()
                            .sound(SoundType.EMPTY),
                    OBSIDIAN_CLASSIC_0_28.get(),
                    COBBLESTONE_PRE_CLASSIC_RD_20090515.get()
            )
    );


     /*
    NOTE:
    CRAFTING TABLE REARRANGES TEXTURES IN INDEV 0.31 20100131-2156
     */

    
     /*
    NOTE:
    FURNACES ORIGINALLY HAD STONE TOP TEXTURE THEN LATER NO FACE
     */

    
     /*
    NOTE: ALPHA 1.2 METAL BLOCKS USE TOP TEXTURE ALL AROUND
     */

    /*
    NOTE: PRE BETA 1.7 SLABS DIDN'T USE THE BOTTOM HALF
    */

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function, String... tooltipKeys) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, toReturn, tooltipKeys);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block, String[] tooltipKeys) {
        ModItems.ITEMS.registerItem(name, properties -> new TooltipItemProvider.TooltipBlockItem(block.get(), properties.useBlockDescriptionPrefix(), tooltipKeys));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }


}

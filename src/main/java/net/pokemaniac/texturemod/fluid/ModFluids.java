package net.pokemaniac.texturemod.fluid;

import net.aneyra.fluid.AneyraFluidProperties;
import net.aneyra.fluid.AneyraLavaFluid;
import net.aneyra.fluid.AneyraLiquidBlock;
import net.aneyra.fluid.AneyraWaterFluid;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.*;
import net.pokemaniac.texturemod.TextureArchive;
import net.pokemaniac.texturemod.block.ModBlocks;
import net.pokemaniac.texturemod.item.ModItems;
import org.jspecify.annotations.Nullable;

import java.util.function.Function;

public class ModFluids {

    public record FluidFamily<T extends FlowingFluid>(
            T source,
            T flowing,
            Block block
    ) {}

    public static AneyraWaterFluid.Source WATER_CLASSIC_0_0_12a = new AneyraWaterFluid.Source();
    public static AneyraWaterFluid.Flowing FLOWING_WATER_CLASSIC_0_0_12a = new AneyraWaterFluid.Flowing();
    public static Block WATER_BLOCK_CLASSIC_0_0_12a;

    public static FluidFamily<AneyraLavaFluid> LAVA_CLASSIC_0_0_12a;
    public static FluidFamily<AneyraLavaFluid> LAVA_CLASSIC_0_0_13a;

    public static AneyraWaterFluid.Source WATER_ANEYRA_DEMO = new AneyraWaterFluid.Source();
    public static AneyraWaterFluid.Flowing FLOWING_WATER_ANEYRA_DEMO = new AneyraWaterFluid.Flowing();
    public static Block WATER_BLOCK_ANEYRA_DEMO;

    public static void register() {
        WATER_CLASSIC_0_0_12a.setFlowing(FLOWING_WATER_CLASSIC_0_0_12a);
        FLOWING_WATER_CLASSIC_0_0_12a.setSource(WATER_CLASSIC_0_0_12a);

        WATER_ANEYRA_DEMO.setFlowing(FLOWING_WATER_ANEYRA_DEMO);
        FLOWING_WATER_ANEYRA_DEMO.setSource(WATER_ANEYRA_DEMO);



        Registry.register(BuiltInRegistries.FLUID,
                Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "water_classic_0_0_12a"), WATER_CLASSIC_0_0_12a);

        Registry.register(BuiltInRegistries.FLUID,
                Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "flowing_water_classic_0_0_12a"), FLOWING_WATER_CLASSIC_0_0_12a);


        WATER_BLOCK_CLASSIC_0_0_12a = registerBlock(
                "water_block_classic_0_0_12a",
                properties -> new LiquidBlock(
                        WATER_CLASSIC_0_0_12a,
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

        LAVA_CLASSIC_0_0_12a = registerLava(
                "classic_0_0_12a",
                AneyraFluidProperties.LavaProperties.of()
                        .heightFactor(8.0f)
                        .stone(ModBlocks.STONE_PRE_CLASSIC_RD_20090515)
                        .bucket(() -> ModItems.LAVA_BUCKET_OLD),
                ModBlocks.OBSIDIAN_CLASSIC_0_28,
                ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_131655
        );

        LAVA_CLASSIC_0_0_13a = registerLava(
                "classic_0_0_13a",
                AneyraFluidProperties.LavaProperties.of()
                        .heightFactor(8.0f)
                        .stone(ModBlocks.STONE_PRE_CLASSIC_RD_20090515)
                        .bucket(() -> ModItems.LAVA_BUCKET_OLD),
                ModBlocks.OBSIDIAN_CLASSIC_0_28,
                ModBlocks.COBBLESTONE_PRE_CLASSIC_RD_20090515
        );


        Registry.register(BuiltInRegistries.FLUID,
                Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "water_aneyra_demo"), WATER_ANEYRA_DEMO);

        Registry.register(BuiltInRegistries.FLUID,
                Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "flowing_water_aneyra_demo"), FLOWING_WATER_ANEYRA_DEMO);


        WATER_BLOCK_ANEYRA_DEMO = registerBlock(
                "water_block_aneyra_demo",
                properties -> new LiquidBlock(
                        WATER_ANEYRA_DEMO,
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

        WATER_CLASSIC_0_0_12a.setBlock(WATER_BLOCK_CLASSIC_0_0_12a);
        FLOWING_WATER_CLASSIC_0_0_12a.setBlock(WATER_BLOCK_CLASSIC_0_0_12a);

        WATER_ANEYRA_DEMO.setBlock(WATER_BLOCK_ANEYRA_DEMO);
        FLOWING_WATER_ANEYRA_DEMO.setBlock(WATER_BLOCK_ANEYRA_DEMO);

    }

    public static void registerModFluids() {
        TextureArchive.LOGGER.info("Registering Mod Fluids for " + TextureArchive.MOD_ID);
    }


    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function, String... tooltipKeys) {
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, name), function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, name)))));
    }

    private static FluidFamily<AneyraLavaFluid> registerLava(
            String name,
            AneyraFluidProperties.LavaProperties fluidProperties,
            Block obsidian,
            Block cobblestone
    ) {
        class Family {
            AneyraLavaFluid.Source source;
            AneyraLavaFluid.Flowing flowing;
            Block block;
        }

        Family family = new Family();

        fluidProperties.block(() -> family.block);

        family.source = new AneyraLavaFluid.Source(
                fluidProperties,
                () -> family.flowing
        );

        family.flowing = new AneyraLavaFluid.Flowing(
                fluidProperties,
                () -> family.source
        );

        Registry.register(
                BuiltInRegistries.FLUID,
                Identifier.fromNamespaceAndPath(
                        TextureArchive.MOD_ID,
                        "lava_" + name
                ),
                family.source
        );

        Registry.register(
                BuiltInRegistries.FLUID,
                Identifier.fromNamespaceAndPath(
                        TextureArchive.MOD_ID,
                        "flowing_lava_" + name
                ),
                family.flowing
        );

        family.block = registerBlock(
                "lava_block_" + name,
                blockProperties -> new AneyraLiquidBlock(
                        family.source,
                        blockProperties
                                .mapColor(MapColor.FIRE)
                                .replaceable()
                                .noCollision()
                                .randomTicks()
                                .strength(100.0F)
                                .pushReaction(PushReaction.DESTROY)
                                .noLootTable()
                                .liquid()
                                .sound(SoundType.EMPTY),
                        obsidian,
                        cobblestone
                )
        );

        return new FluidFamily<>(
                family.source,
                family.flowing,
                family.block
        );
    }

    private static void registerFluidRendering(
            FluidFamily<?> fluid,
            String stillTexture,
            String flowingTexture,
            @Nullable Material overlayMaterial,
            @Nullable BlockTintSource tintSource
    ) {
        FluidRenderingRegistry.register(
                fluid.source(),
                fluid.flowing(),
                new FluidModel.Unbaked(
                        new Material(Identifier.fromNamespaceAndPath(
                                TextureArchive.MOD_ID, stillTexture)),
                        new Material(Identifier.fromNamespaceAndPath(
                                TextureArchive.MOD_ID, flowingTexture)),
                        overlayMaterial,
                        tintSource
                )
        );
    }

    public static void initializeClient() {
        FluidRenderingRegistry.register(
                WATER_CLASSIC_0_0_12a,
                FLOWING_WATER_CLASSIC_0_0_12a,
                new FluidModel.Unbaked(
                        new Material(Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "block/water_classic_0_0_12a")),
                        new Material(Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "block/water_classic_0_0_12a")),
                        null,
                        BlockTintSources.water()
                )
        );
        registerFluidRendering(
                LAVA_CLASSIC_0_0_12a,
                "block/lava_classic_0_0_12a",
                "block/lava_classic_0_0_12a",
                null,
                null
        );

        registerFluidRendering(
                LAVA_CLASSIC_0_0_13a,
                "block/lava_classic_0_0_13a",
                "block/lava_classic_0_0_13a",
                null,
                null
        );

        FluidRenderingRegistry.register(
                WATER_ANEYRA_DEMO,
                FLOWING_WATER_ANEYRA_DEMO,
                new FluidModel.Unbaked(
                        new Material(Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "block/water_classic_0_0_12a")),
                        new Material(Identifier.fromNamespaceAndPath(TextureArchive.MOD_ID, "block/water_classic_0_0_12a")),
                        null,
                        BlockTintSources.water()
                )
        );

        System.out.println("Registered fluid model: " + WATER_CLASSIC_0_0_12a);
        System.out.println("Registered fluid model: " + LAVA_CLASSIC_0_0_12a);
        System.out.println("Registered fluid model: " + LAVA_CLASSIC_0_0_13a);
    }
}

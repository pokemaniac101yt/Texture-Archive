package net.pokemaniac.texturemod.fluid;

import net.aneyra.fluid.AneyraFluidProperties;
import net.aneyra.fluid.AneyraLavaFluid;
import net.aneyra.fluid.AneyraWaterFluid;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.pokemaniac.texturemod.TextureArchive;
import net.pokemaniac.texturemod.block.ModBlocks;
import net.pokemaniac.texturemod.item.ModItems;

public class ModFluids {

    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, TextureArchive.MOD_ID);


    // FLUID PROPERTIES

    private static final AneyraFluidProperties.WaterProperties
            WATER_CLASSIC_0_0_12a_PROPERTIES =
            AneyraFluidProperties.WaterProperties.of()
                    .heightFactor(8.0f)
                    .bucket(() -> ModItems.WATER_BUCKET_OLD.get())
                    .block(() -> ModBlocks.WATER_CLASSIC_0_0_12a.get());

    private static final AneyraFluidProperties.WaterProperties
            WATER_ANEYRA_DEMO_PROPERTIES =
            AneyraFluidProperties.WaterProperties.of()
                    .dropOff(2)
                    .tickDelay(20)
                    .block(() -> ModBlocks.WATER_ANEYRA_DEMO.get());

    private static final AneyraFluidProperties.LavaProperties
            LAVA_CLASSIC_0_0_12a_PROPERTIES =
            AneyraFluidProperties.LavaProperties.of()
                    .heightFactor(8.0f)
                    .stone(() -> ModBlocks.STONE_PRE_CLASSIC_RD_20090515.get())
                    .bucket(() -> ModItems.LAVA_BUCKET_OLD.get())
                    .block(() -> ModBlocks.LAVA_CLASSIC_0_0_12a.get());

    private static final AneyraFluidProperties.LavaProperties
            LAVA_CLASSIC_0_0_13a_PROPERTIES =
            AneyraFluidProperties.LavaProperties.of()
                    .heightFactor(8.0f)
                    .stone(() -> ModBlocks.STONE_PRE_CLASSIC_RD_20090515.get())
                    .bucket(() -> ModItems.LAVA_BUCKET_OLD.get())
                    .block(() -> ModBlocks.LAVA_CLASSIC_0_0_13a.get());


    // CLASSIC WATER

    public static final DeferredHolder<Fluid, AneyraWaterFluid.Source>
            WATER_CLASSIC_0_0_12a =
            FLUIDS.register("water_classic_0_0_12a",
                    () -> new AneyraWaterFluid.Source(
                            WATER_CLASSIC_0_0_12a_PROPERTIES,
                            ModFluids.FLOWING_WATER_CLASSIC_0_0_12a::get
                    ));

    public static final DeferredHolder<Fluid, AneyraWaterFluid.Flowing>
            FLOWING_WATER_CLASSIC_0_0_12a =
            FLUIDS.register("flowing_water_classic_0_0_12a",
                    () -> new AneyraWaterFluid.Flowing(
                            WATER_CLASSIC_0_0_12a_PROPERTIES,
                            WATER_CLASSIC_0_0_12a::get
                    ));


    // ANEYRA DEMONSTRATION WATER

    public static final DeferredHolder<Fluid, AneyraWaterFluid.Source>
            WATER_ANEYRA_DEMO =
            FLUIDS.register("water_aneyra_demo",
                    () -> new AneyraWaterFluid.Source(
                            WATER_ANEYRA_DEMO_PROPERTIES,
                            ModFluids.FLOWING_WATER_ANEYRA_DEMO::get
                    ));

    public static final DeferredHolder<Fluid, AneyraWaterFluid.Flowing>
            FLOWING_WATER_ANEYRA_DEMO =
            FLUIDS.register("flowing_water_aneyra_demo",
                    () -> new AneyraWaterFluid.Flowing(
                            WATER_ANEYRA_DEMO_PROPERTIES,
                            WATER_ANEYRA_DEMO::get
                    ));


    // CLASSIC 0.0.12a LAVA

    public static final DeferredHolder<Fluid, AneyraLavaFluid.Source>
            LAVA_CLASSIC_0_0_12a =
            FLUIDS.register("lava_classic_0_0_12a",
                    () -> new AneyraLavaFluid.Source(
                            LAVA_CLASSIC_0_0_12a_PROPERTIES,
                            ModFluids.FLOWING_LAVA_CLASSIC_0_0_12a::get
                    ));

    public static final DeferredHolder<Fluid, AneyraLavaFluid.Flowing>
            FLOWING_LAVA_CLASSIC_0_0_12a =
            FLUIDS.register("flowing_lava_classic_0_0_12a",
                    () -> new AneyraLavaFluid.Flowing(
                            LAVA_CLASSIC_0_0_12a_PROPERTIES,
                            LAVA_CLASSIC_0_0_12a::get
                    ));


    // CLASSIC 0.0.13a LAVA

    public static final DeferredHolder<Fluid, AneyraLavaFluid.Source>
            LAVA_CLASSIC_0_0_13a =
            FLUIDS.register("lava_classic_0_0_13a",
                    () -> new AneyraLavaFluid.Source(
                            LAVA_CLASSIC_0_0_13a_PROPERTIES,
                            ModFluids.FLOWING_LAVA_CLASSIC_0_0_13a::get
                    ));

    public static final DeferredHolder<Fluid, AneyraLavaFluid.Flowing>
            FLOWING_LAVA_CLASSIC_0_0_13a =
            FLUIDS.register("flowing_lava_classic_0_0_13a",
                    () -> new AneyraLavaFluid.Flowing(
                            LAVA_CLASSIC_0_0_13a_PROPERTIES,
                            LAVA_CLASSIC_0_0_13a::get
                    ));


    public static void register(IEventBus bus) {
        FLUIDS.register(bus);
    }
}
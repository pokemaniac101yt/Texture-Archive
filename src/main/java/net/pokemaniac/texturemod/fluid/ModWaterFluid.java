package net.pokemaniac.texturemod.fluid;

import net.aneyra.fluid.AneyraFluidProperties;
import net.aneyra.fluid.AneyraWaterFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.fluids.FluidType;

import java.util.function.Supplier;

public class ModWaterFluid {

    public static class Source extends AneyraWaterFluid.Source {

        public Source(AneyraFluidProperties.WaterProperties properties,
                      Supplier<Fluid> flowing) {
            super(properties, flowing);
        }

        @Override
        public FluidType getFluidType() {
            return NeoForgeMod.WATER_TYPE.value();
        }
    }

    public static class Flowing extends AneyraWaterFluid.Flowing {

        public Flowing(AneyraFluidProperties.WaterProperties properties,
                       Supplier<Fluid> source) {
            super(properties, source);
        }

        @Override
        public FluidType getFluidType() {
            return NeoForgeMod.WATER_TYPE.value();
        }
    }
}
package net.pokemaniac.texturemod.fluid;

import net.aneyra.fluid.AneyraFluidProperties;
import net.aneyra.fluid.AneyraLavaFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.fluids.FluidType;

import java.util.function.Supplier;

public class ModLavaFluid {

    public static class Source extends AneyraLavaFluid.Source {

        public Source(AneyraFluidProperties.LavaProperties properties,
                      Supplier<Fluid> flowing) {
            super(properties, flowing);
        }

        @Override
        public FluidType getFluidType() {
            return NeoForgeMod.LAVA_TYPE.value();
        }
    }

    public static class Flowing extends AneyraLavaFluid.Flowing {

        public Flowing(AneyraFluidProperties.LavaProperties properties,
                       Supplier<Fluid> source) {
            super(properties, source);
        }

        @Override
        public FluidType getFluidType() {
            return NeoForgeMod.LAVA_TYPE.value();
        }
    }
}
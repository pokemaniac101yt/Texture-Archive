package net.pokemaniac.texturemod.fluid;

import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.pokemaniac.texturemod.TextureArchive;
import org.jspecify.annotations.Nullable;

import java.util.function.Supplier;

@EventBusSubscriber(
        modid = TextureArchive.MOD_ID,
        value = Dist.CLIENT
)
public class ModFluidModels {

    @SubscribeEvent
    public static void registerFluidModels(RegisterFluidModelsEvent event) {

        registerFluidRendering(
                event,
                ModFluids.WATER_CLASSIC_0_0_12a,
                ModFluids.FLOWING_WATER_CLASSIC_0_0_12a,
                "block/water_classic_0_0_12a",
                BlockTintSources.water()
        );

        registerFluidRendering(
                event,
                ModFluids.WATER_ANEYRA_DEMO,
                ModFluids.FLOWING_WATER_ANEYRA_DEMO,
                "block/water_classic_0_0_12a",
                BlockTintSources.water()
        );

        registerFluidRendering(
                event,
                ModFluids.LAVA_CLASSIC_0_0_12a,
                ModFluids.FLOWING_LAVA_CLASSIC_0_0_12a,
                "block/lava_classic_0_0_12a",
                null
        );

        registerFluidRendering(
                event,
                ModFluids.LAVA_CLASSIC_0_0_13a,
                ModFluids.FLOWING_LAVA_CLASSIC_0_0_13a,
                "block/lava_classic_0_0_13a",
                null
        );
    }

    private static void registerFluidRendering(
            RegisterFluidModelsEvent event,
            Supplier<? extends Fluid> source,
            Supplier<? extends Fluid> flowing,
            String texture,
            @Nullable BlockTintSource tintSource
    ) {
        Material material = new Material(
                Identifier.fromNamespaceAndPath(
                        TextureArchive.MOD_ID, texture
                )
        );

        event.register(
                new FluidModel.Unbaked(
                        material,
                        material,
                        null,
                        tintSource
                ),
                source,
                flowing
        );
    }
}
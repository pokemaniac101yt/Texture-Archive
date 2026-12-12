package net.pokemaniac.texturemod;

import net.aneyra.texture.AneyraSprites;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

import java.awt.Color;

@Mod(value = TextureArchive.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(
        modid = TextureArchive.MOD_ID,
        value = Dist.CLIENT
)
public class TextureArchiveClient {

    public TextureArchiveClient(ModContainer container) {
        container.registerExtensionPoint(
                IConfigScreenFactory.class,
                ConfigurationScreen::new
        );
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        TextureArchive.LOGGER.info("HELLO FROM CLIENT SETUP");
        TextureArchive.LOGGER.info(
                "MINECRAFT NAME >> {}",
                Minecraft.getInstance().getUser().getName()
        );
    }

    @SubscribeEvent
    static void onRightClickBlock(
            PlayerInteractEvent.RightClickBlock event
    ) {
        if (!event.getLevel().isClientSide()) {
            return;
        }

        if (!event.getItemStack().is(Items.BRUSH)) {
            return;
        }

        if (!event.getLevel().getBlockState(event.getPos())
                .is(Blocks.DIORITE)) {
            return;
        }

        AneyraSprites.update(
                Identifier.withDefaultNamespace("block/diorite"),
                image -> {
                    float hue = (float) Math.random();

                    for (int y = 0; y < image.getHeight(); y++) {
                        for (int x = 0; x < image.getWidth(); x++) {

                            int pixel = image.getPixel(x, y);

                            int alpha = (pixel >>> 24) & 0xFF;
                            int red = (pixel >>> 16) & 0xFF;
                            int green = (pixel >>> 8) & 0xFF;
                            int blue = pixel & 0xFF;

                            float brightness =
                                    Math.max(red,
                                            Math.max(green, blue))
                                            / 255.0f;

                            int color = Color.HSBtoRGB(
                                    hue,
                                    0.65f,
                                    brightness
                            );

                            image.setPixel(x, y,
                                    (alpha << 24)
                                            | (color & 0xFFFFFF));
                        }
                    }
                },
                true
        );

        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }
}
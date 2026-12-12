package net.pokemaniac.texturemod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.world.level.block.Block;
import net.pokemaniac.texturemod.block.ModBlocks;
import net.pokemaniac.texturemod.creativemodetab.ModCreativeModeTabs;
import net.pokemaniac.texturemod.fluid.ModFluids;
import net.pokemaniac.texturemod.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

import net.aneyra.texture.AneyraSprites;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.server.packs.resources.ReloadableResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;

public class TextureArchiveClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {

		ModFluids.initializeClient();

		ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
			ReloadableResourceManager manager =
					(ReloadableResourceManager)
							client.getResourceManager();

			manager.registerReloadListener(
					(ResourceManagerReloadListener) resourceManager ->
							AneyraSprites.restorePersistentSprites()
			);
		});

		UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {

			if (level.isClientSide()
					&& player.getItemInHand(hand).is(Items.BRUSH)
					&& level.getBlockState(hitResult.getBlockPos())
					.is(Blocks.DIORITE)) {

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
											Math.max(red, Math.max(green, blue)) / 255.0f;

									int color = Color.HSBtoRGB(
											hue,
											0.65f,
											brightness
									);

									image.setPixel(x, y,
											(alpha << 24) | (color & 0xFFFFFF));
								}
							}
						},
						true
				);

				return InteractionResult.SUCCESS;
			}

			return InteractionResult.PASS;
		});
	}


}
package net.aneyra.fabric;

import net.aneyra.AneyraLogger;
import net.aneyra.texture.AneyraSprites;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.reloader.ResourceReloaderKeys;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;

public class AneyraFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        Identifier listenerId = Identifier.fromNamespaceAndPath(
                "aneyra",
                "persistent_sprites"
        );

        ResourceLoader loader =
                ResourceLoader.get(PackType.CLIENT_RESOURCES);

        loader.registerReloadListener(
                listenerId,
                (ResourceManagerReloadListener) manager ->
                        AneyraSprites.restorePersistentSprites()
        );

        loader.addListenerOrdering(
                ResourceReloaderKeys.AFTER_VANILLA,
                listenerId
        );

        AneyraLogger.LOGGER.info(
                "[SPRITES] Registered resource reload listener"
        );
    }
}
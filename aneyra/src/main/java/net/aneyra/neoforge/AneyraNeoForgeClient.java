package net.aneyra.neoforge;

import net.aneyra.AneyraLogger;
import net.aneyra.texture.AneyraSprites;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.AddClientReloadListenersEvent;

@EventBusSubscriber(
        modid = "aneyra",
        value = Dist.CLIENT
)
public class AneyraNeoForgeClient {

    @SubscribeEvent
    static void onRegisterReloadListeners(
            AddClientReloadListenersEvent event
    ) {
        event.addListener(
                Identifier.fromNamespaceAndPath(
                        "aneyra", "persistent_sprites"
                ),
                (ResourceManagerReloadListener) manager ->
                        AneyraSprites.restorePersistentSprites()
        );

        AneyraLogger.LOGGER.info(
                "[SPRITES] Registered resource reload listener"
        );
    }
}
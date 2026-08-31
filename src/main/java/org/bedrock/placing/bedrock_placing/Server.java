/*
 * Licensed under the Apache License, Version 2.0
 * See https://www.apache.org/licenses/LICENSE-2.0
 */
package org.bedrock.placing.bedrock_placing;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.dedicated.DedicatedServer;

public class Server implements ModInitializer {
    @Override
    public void onInitialize() {
        PayloadTypeRegistry.clientboundPlay().register(
                Network.TYPE,
                Network.CODEC
        );

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
           if (!(server instanceof DedicatedServer)) {
                return;
           }
            ServerPlayNetworking.send(handler.getPlayer(), new Network());
        });
    }
}
/*
 * Licensed under the Apache License, Version 2.0
 * See https://www.apache.org/licenses/LICENSE-2.0
 */
package org.bedrock.placing.bedrock_placing.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.item.BlockItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.bedrock.placing.bedrock_placing.client.BedrockPlacingConfig;
import org.bedrock.placing.bedrock_placing.client.Bedrock_PlacingClient;
import org.spongepowered.asm.mixin.Unique;
@Mixin(Minecraft.class)
public abstract class PlacingMixin {
    @Shadow private int rightClickDelay;

    @Unique private static final int START_DELAY_TICKS = 10;
    @Unique private int bedrockPlacing$useHeldTicks = 0;

    @Inject(method = "tick", at = @At("TAIL"))
    private void onTick(CallbackInfo ci) {
        Minecraft client = (Minecraft)(Object)this;

        if (client.player == null || client.level == null || !client.options.keyUse.isDown()) {
            bedrockPlacing$useHeldTicks = 0;
            return;
        }
        if (bedrockPlacing$useHeldTicks < START_DELAY_TICKS) {
            bedrockPlacing$useHeldTicks++;
        }
        if (client.player.isUsingItem()) {
            return;
        }
        if (!BedrockPlacingConfig.modEnabled) {
            return;
        }
        if (BedrockPlacingConfig.creativeOnly && !client.player.isCreative()) {
            return;
        }
        if (Bedrock_PlacingClient.serverDisabled) {
            return;
        }
        if (bedrockPlacing$useHeldTicks < START_DELAY_TICKS) {
            return;
        }

        HitResult hit = client.hitResult;
        boolean aimingAtBlock = hit != null && hit.getType() == HitResult.Type.BLOCK;
        boolean holdingBlock = client.player.getMainHandItem().getItem() instanceof BlockItem ||
                client.player.getOffhandItem().getItem() instanceof BlockItem;

        if (aimingAtBlock && holdingBlock) {

            this.rightClickDelay = 0;
        }
    }
}
/*
 * Licensed under the Apache License, Version 2.0
 * See https://www.apache.org/licenses/LICENSE-2.0
 */
package org.bedrock.placing.bedrock_placing.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.chat.Component;
import org.bedrock.placing.bedrock_placing.client.BedrockPlacingConfig;

@Environment(EnvType.CLIENT)
public class ModMenuIntegration implements ModMenuApi {


    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen(parent)
                    .setTitle(Component.literal("Bedrock Placing"));

            ConfigEntryBuilder entryBuilder = builder.entryBuilder();
            ConfigCategory general = builder.getOrCreateCategory(Component.literal("General"));

            general.addEntry(entryBuilder
                    .startBooleanToggle(Component.literal("Mod Enabled"), BedrockPlacingConfig.modEnabled)
                    .setDefaultValue(true)
                    .setTooltip(Component.literal("Enable or disable Bedrock Placing"))
                    .setSaveConsumer(val -> BedrockPlacingConfig.modEnabled = val)
                    .build());
            general.addEntry(entryBuilder
                    .startBooleanToggle(Component.literal("Creative Mode Only"), BedrockPlacingConfig.creativeOnly)
                    .setDefaultValue(false)
                    .setTooltip(Component.literal("Only activate in creative mode"))
                    .setSaveConsumer(val -> BedrockPlacingConfig.creativeOnly = val)
                    .build());
            builder.setSavingRunnable(BedrockPlacingConfig::save);
            return builder.build();
        };
    }
}
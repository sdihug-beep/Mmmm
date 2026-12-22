package com.example.cinecam;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CineCamClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("cinecam");

    @Override
    public void onInitializeClient() {
        LOGGER.info("Cinematic Replay Camera loaded");
    }
}

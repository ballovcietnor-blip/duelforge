package com.duelforge;

import com.duelforge.bot.DuelForgeRegistry;
import com.duelforge.command.DuelForgeCommand;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;

public class DuelForgeMod implements ModInitializer {
    public static final String MOD_ID = "duelforge";

    @Override
    public void onInitialize() {
        DuelForgeRegistry.register();
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            DuelForgeCommand.register(dispatcher)
        );
    }
}

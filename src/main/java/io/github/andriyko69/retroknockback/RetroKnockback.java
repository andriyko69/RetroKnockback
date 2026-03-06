package io.github.andriyko69.retroknockback;

import io.github.andriyko69.retroknockback.command.RetroKnockbackCommands;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(RetroKnockback.MOD_ID)
public final class RetroKnockback {
    public static final String MOD_ID = "retroknockback";

    public RetroKnockback(IEventBus ignoredModBus, ModContainer modContainer) {
        RetroKnockbackConfig.register(modContainer);
        NeoForge.EVENT_BUS.addListener(RetroKnockbackCommands::register);
    }
}
package io.github.andriyko69.retroknockback;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

public final class RetroKnockbackConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.DoubleValue FORWARD;
    public static final ModConfigSpec.DoubleValue UPWARD;
    public static final ModConfigSpec.BooleanValue BETA_SIMULATE;
    public static final ModConfigSpec.DoubleValue SIN_MULTIPLIER;
    public static final ModConfigSpec.BooleanValue DEBUG_COMMANDS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push("knockback");

        FORWARD = builder
                .comment("Extra forward knockback added to the horizontal impulse.")
                .defineInRange("forward", 0.0D, -10.0D, 10.0D);

        UPWARD = builder
                .comment("Extra upward knockback added to the vertical impulse.")
                .defineInRange("upward", 0.3D, -10.0D, 10.0D);

        BETA_SIMULATE = builder
                .comment("Enables beta-style vertical knockback simulation.")
                .define("beta_simulate", true);

        SIN_MULTIPLIER = builder
                .comment("Used by beta simulation for the follow-up Y motion: sin(y * sin_multiplier).")
                .defineInRange("sin_multiplier", 0.5D, 0.0D, 100.0D);

        DEBUG_COMMANDS = builder
                .comment("Enables /retroknockback debug commands.")
                .define("debug_commands", true);

        builder.pop();

        SPEC = builder.build();
    }

    private RetroKnockbackConfig() {
    }

    public static void register(ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, SPEC);
    }

    public static double forward() {
        return FORWARD.get();
    }

    public static double upward() {
        return UPWARD.get();
    }

    public static boolean betaSimulate() {
        return BETA_SIMULATE.get();
    }

    public static double sinMultiplier() {
        return SIN_MULTIPLIER.get();
    }

    public static boolean debugCommands() {
        return DEBUG_COMMANDS.get();
    }
}
package io.github.andriyko69.retroknockback.command;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import io.github.andriyko69.retroknockback.RetroKnockbackConfig;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public final class RetroKnockbackCommands {
    private RetroKnockbackCommands() {
    }

    public static void register(RegisterCommandsEvent event) {
        if (!RetroKnockbackConfig.debugCommands()) {
            return;
        }

        var dispatcher = event.getDispatcher();

        var root = Commands.literal("retroknockback")
                .requires(source -> source.hasPermission(2))

                .then(Commands.literal("show")
                        .executes(ctx -> {
                            ctx.getSource().sendSuccess(() -> Component.literal(
                                    "forward=" + RetroKnockbackConfig.forward()
                                            + ", upward=" + RetroKnockbackConfig.upward()
                                            + ", beta_simulate=" + RetroKnockbackConfig.betaSimulate()
                                            + ", sin_multiplier=" + RetroKnockbackConfig.sinMultiplier()
                                            + ", debug_commands=" + RetroKnockbackConfig.debugCommands()
                            ), false);
                            return 1;
                        }))

                .then(Commands.literal("set")

                        .then(Commands.literal("forward")
                                .then(Commands.argument("value", DoubleArgumentType.doubleArg(-10.0D, 10.0D))
                                        .executes(ctx -> {
                                            double value = DoubleArgumentType.getDouble(ctx, "value");
                                            RetroKnockbackConfig.FORWARD.set(value);

                                            ctx.getSource().sendSuccess(
                                                    () -> Component.literal("forward set to " + value),
                                                    true
                                            );
                                            return 1;
                                        })))

                        .then(Commands.literal("upward")
                                .then(Commands.argument("value", DoubleArgumentType.doubleArg(-10.0D, 10.0D))
                                        .executes(ctx -> {
                                            double value = DoubleArgumentType.getDouble(ctx, "value");
                                            RetroKnockbackConfig.UPWARD.set(value);

                                            ctx.getSource().sendSuccess(
                                                    () -> Component.literal("upward set to " + value),
                                                    true
                                            );
                                            return 1;
                                        })))

                        .then(Commands.literal("sin_multiplier")
                                .then(Commands.argument("value", DoubleArgumentType.doubleArg(0.0D, 100.0D))
                                        .executes(ctx -> {
                                            if (!RetroKnockbackConfig.betaSimulate()) {
                                                ctx.getSource().sendFailure(Component.literal(
                                                        "beta_simulate is disabled, sin_multiplier cannot be changed"
                                                ));
                                                return 0;
                                            }

                                            double value = DoubleArgumentType.getDouble(ctx, "value");
                                            RetroKnockbackConfig.SIN_MULTIPLIER.set(value);

                                            ctx.getSource().sendSuccess(
                                                    () -> Component.literal("sin_multiplier set to " + value),
                                                    true
                                            );
                                            return 1;
                                        })))

                        .then(Commands.literal("beta_simulate")
                                .then(Commands.argument("value", BoolArgumentType.bool())
                                        .executes(ctx -> {
                                            boolean value = BoolArgumentType.getBool(ctx, "value");
                                            RetroKnockbackConfig.BETA_SIMULATE.set(value);

                                            ctx.getSource().sendSuccess(
                                                    () -> Component.literal("beta_simulate set to " + value),
                                                    true
                                            );
                                            return 1;
                                        }))));

        dispatcher.register(root);

        dispatcher.register(
                Commands.literal("rk")
                        .requires(source -> source.hasPermission(2))
                        .redirect(dispatcher.getRoot().getChild("retroknockback"))
        );
    }
}
package com.ultiverse.command;

import com.ultiverse.core.CelestialBody;
import com.ultiverse.core.GalaxyGenerator;
import com.ultiverse.core.StarSystem;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.commands.Commands;

public final class UniverseCommands {
    private UniverseCommands() { }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(Commands.literal("universe")
                .executes(context -> {
                    context.getSource().sendSuccess(() -> Component.literal(
                        "§b✦ THE ULTIMATE UNIVERSE §7| §fUse /universe scan <seed> to generate a star system."), false);
                    return 1;
                })
                .then(Commands.literal("scan")
                    .then(Commands.argument("seed", com.mojang.brigadier.arguments.LongArgumentType.longArg())
                        .executes(context -> {
                            long seed = com.mojang.brigadier.arguments.LongArgumentType.getLong(context, "seed");
                            StarSystem system = GalaxyGenerator.generate(seed);
                            context.getSource().sendSuccess(() -> Component.literal(
                                "§d✦ " + system.name() + " §7| §fSeed: " + system.seed()
                                + " | Primary star: " + system.primaryStar()
                                + " | Stars: " + system.starCount()
                                + " | Worlds/belts: " + system.bodies().size()), false);
                            for (CelestialBody body : system.bodies()) {
                                context.getSource().sendSuccess(() -> Component.literal(
                                    "§b• " + body.name() + " §7(" + body.type() + ") §f| radius "
                                    + body.radiusEarths() + " Earths | gravity " + body.gravityEarths()
                                    + "g | " + body.temperatureCelsius() + "°C"
                                    + (body.hasAtmosphere() ? " | atmosphere" : " | airless")
                                    + (body.hasRings() ? " | rings" : "")), false);
                            }
                            return 1;
                        }))
                )));
    }
}

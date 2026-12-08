package me.noramibu.lightup.command;

import me.noramibu.lightup.config.Config;
import me.noramibu.lightup.task.TaskManager;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.Commands;

public final class LightUpCommand {
    private LightUpCommand() {
    }

    public static void register(TaskManager manager, Config config) {
        CommandRegistrationCallback.EVENT.register((dispatcher, _, _) ->
                LightUpCommandCommon.register(
                        dispatcher,
                        manager,
                        config,
                        Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS)
                ));
    }
}

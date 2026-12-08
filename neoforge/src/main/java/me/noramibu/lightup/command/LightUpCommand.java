package me.noramibu.lightup.command;

import com.mojang.brigadier.CommandDispatcher;
import me.noramibu.lightup.config.Config;
import me.noramibu.lightup.task.TaskManager;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public final class LightUpCommand {
    public static void register(
            CommandDispatcher<CommandSourceStack> dispatcher, TaskManager manager, Config config) {
        LightUpCommandCommon.register(
                dispatcher,
                manager,
                config,
                Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS)
        );
    }
}



package me.noramibu.lightup.command;

import me.lucko.fabric.api.permissions.v0.Permissions;
import me.noramibu.lightup.config.Config;
import me.noramibu.lightup.task.TaskManager;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.permission.v1.PermissionContext;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.PermissionLevel;

public final class LightUpCommand {
    private static final String COMMAND_PERMISSION = "lightup.command";

    private LightUpCommand() {
    }

    public static void register(TaskManager manager, Config config) {
        CommandRegistrationCallback.EVENT.register((dispatcher, _, _) ->
                LightUpCommandCommon.register(
                        dispatcher,
                        manager,
                        config,
                        PermissionPredicates.custom(LightUpCommand::hasCommandPermission, false)
                ));
    }

    private static boolean hasCommandPermission(PermissionContext context) {
        Object source = context.get(PermissionContext.COMMAND_SOURCE_STACK);
        if (source instanceof CommandSourceStack commandSource) {
            return Permissions.check(commandSource, COMMAND_PERMISSION, PermissionLevel.GAMEMASTERS);
        }
        return context.get(PermissionContext.ENTITY) instanceof ServerPlayer player
                && Permissions.check(player, COMMAND_PERMISSION, PermissionLevel.GAMEMASTERS);
    }
}

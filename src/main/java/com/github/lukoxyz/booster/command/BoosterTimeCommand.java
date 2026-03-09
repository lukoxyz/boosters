package com.github.lukoxyz.booster.command;

import com.github.lukoxyz.booster.controller.UserController;
import com.github.lukoxyz.booster.model.User;
import com.google.common.collect.Lists;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

public class BoosterTimeCommand extends Command {

    private final UserController userController;

    public BoosterTimeCommand(UserController userController) {

        super("boostertime");
        this.userController = userController;

        setAliases(Lists.newArrayList("tempobooster", "booster"));

    }

    @Override
    public boolean execute(CommandSender commandSender, String s, String[] arguments) {

        if (arguments.length == 0) {

            User user = userController.get(commandSender.getName());

            if (user == null) {

                commandSender.sendMessage("§cSuas informações não foram carregadas corretamente, relogue e tente novamente.");
                return false;

            }

            if (user.getBoosters().isEmpty()) {

                commandSender.sendMessage("§cVocê não possui nenhum booster ativo.");
                return false;

            }

            StringBuilder stringBuilder = new StringBuilder(" \n§aBoosters Ativos:\n \n ");

            user.getBoosters().values().forEach(booster -> stringBuilder.append("§7").append(booster.getType().getName())
                    .append(": §f").append(formatDuration(booster.getRemainingSeconds())).append(String.format(" §8(%.1f)", booster.getMultiplier())).append("\n "));
            commandSender.sendMessage(stringBuilder.toString());

            return true;

        }

        User user = userController.get(arguments[0]);

        if (user == null) {

            commandSender.sendMessage("§cEste usuário não está online.");
            return false;

        }

        if (user.getBoosters().isEmpty()) {

            commandSender.sendMessage(String.format("§c%s não possui nenhum booster ativo.", user.getName()));
            return false;

        }

        StringBuilder stringBuilder = new StringBuilder(" \n§aBoosters Ativos:\n \n ");

        user.getBoosters().values().forEach(booster -> stringBuilder.append("§7").append(booster.getType().getName()).append(": §f").append(formatDuration(booster.getRemainingSeconds())).append("\n "));
        commandSender.sendMessage(stringBuilder.toString());

        return true;

    }

    private String formatDuration(int totalSeconds) {

        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        StringBuilder sb = new StringBuilder();
        if (hours > 0) sb.append(hours).append("h ");
        if (minutes > 0) sb.append(minutes).append("m ");
        if (seconds > 0 || sb.length() == 0) sb.append(seconds).append("s");

        return sb.toString().trim();

    }


}

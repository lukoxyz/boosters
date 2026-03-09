package com.github.lukoxyz.booster.command;

import com.github.lukoxyz.booster.builder.BoosterBuilder;
import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Ints;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class GiveBoosterCommand extends Command {

    public GiveBoosterCommand() {

        super("givebooster");
        setAliases(Lists.newArrayList("gb"));

    }

    @Override
    public boolean execute(CommandSender commandSender, String s, String[] arguments) {

        if (!commandSender.hasPermission("akabooster.admin")) {

            commandSender.sendMessage("§cVocê não possui permissão para executar este comando.");
            return false;

        }

        if (arguments.length != 3) {

            commandSender.sendMessage("§cUtilize /givebooster <usuário> <duração em segundos> <multiplicador>.");
            return false;

        }

        Player player = Bukkit.getPlayerExact(arguments[0]);

        if (player == null || !player.isOnline()) {

            commandSender.sendMessage("§cEste usuário não está online.");
            return false;

        }

        Integer durationSeconds = Ints.tryParse(arguments[1]);

        if (durationSeconds == null) {

            commandSender.sendMessage("§cVocê inseriu uma duração inválida.");
            return false;

        }

        Double multiplier = Doubles.tryParse(arguments[2]);

        if (multiplier == null) {

            commandSender.sendMessage("§cVocê inseriu um multipliador inválido.");
            return false;

        }

        ItemStack boosterItem = BoosterBuilder.build(multiplier, durationSeconds);

        player.getInventory().addItem(boosterItem)
                .values().forEach(itemStack -> player.getWorld().dropItem(player.getLocation(), itemStack));

        commandSender.sendMessage(String.format("§aVocê enviou um booster de experiência para %s.", player.getName()));
        return true;

    }

}

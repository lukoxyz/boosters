package com.github.lukoxyz.booster.runnable;

import com.github.lukoxyz.booster.controller.UserController;
import com.gmail.nossr50.datatypes.skills.SkillType;
import com.google.common.collect.Lists;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.List;

public class BoosterTickRunnable implements Runnable {

    private final UserController userController;

    public BoosterTickRunnable(UserController userController) { this.userController = userController; }

    @Override
    public void run() {

        userController.values().forEach(user -> {

            if (user.getBoosters().isEmpty()) return;

            List<SkillType> typesToRemove = Lists.newArrayList();

            user.getBoosters().values().forEach(booster -> {

                int newRemainingTime = booster.getRemainingSeconds() - 5;

                if (newRemainingTime <= 0) {

                    typesToRemove.add(booster.getType());
                    return;

                }

                booster.setRemainingSeconds(newRemainingTime);

            });

            Player player = Bukkit.getPlayerExact(user.getName());

            typesToRemove.forEach(skillType -> {

                user.getBoosters().remove(skillType);

                if (player != null)
                    player.sendMessage(String.format(" \n§cSeu booster na habilidade %s expirou!\n ", skillType.getName()));

            });

            if (!typesToRemove.isEmpty())
                userController.getRepository().insert(user);

        });

    }

}

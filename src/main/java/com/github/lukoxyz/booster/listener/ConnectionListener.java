package com.github.lukoxyz.booster.listener;

import com.github.lukoxyz.booster.controller.UserController;
import com.github.lukoxyz.booster.model.User;
import com.github.lukoxyz.booster.model.impl.UserImpl;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class ConnectionListener implements Listener {

    private final UserController userController;

    public ConnectionListener(UserController userController) { this.userController = userController; }

    @EventHandler
    void on(PlayerJoinEvent event) {

        Player player = event.getPlayer();
        User user = userController.get(player.getName());

        if (user != null) return;

        userController.getRepository().find(player.getName()).whenComplete((repositoryUser, throwable) -> {

            if (throwable != null)
                throwable.printStackTrace();

            if (repositoryUser == null)
                repositoryUser = UserImpl.of(player.getName());

            userController.put(repositoryUser);

        });

    }

    @EventHandler
    void on(PlayerQuitEvent event) {

        Player player = event.getPlayer();
        User user = userController.get(player.getName());

        if (user == null) return;

        userController.invalidate(player.getName());
        userController.getRepository().insert(user);

    }

}

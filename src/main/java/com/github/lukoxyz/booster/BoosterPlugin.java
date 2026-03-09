package com.github.lukoxyz.booster;

import com.github.lukoxyz.booster.command.BoosterTimeCommand;
import com.github.lukoxyz.booster.command.GiveBoosterCommand;
import com.github.lukoxyz.booster.connection.Connection;
import com.github.lukoxyz.booster.controller.UserController;
import com.github.lukoxyz.booster.inventory.BoosterInventory;
import com.github.lukoxyz.booster.listener.BoosterInteractListener;
import com.github.lukoxyz.booster.listener.BoosterListener;
import com.github.lukoxyz.booster.listener.ConnectionListener;
import com.github.lukoxyz.booster.loader.ConfigLoader;
import com.github.lukoxyz.booster.misc.CommandRegister;
import com.github.lukoxyz.booster.model.impl.UserImpl;
import com.github.lukoxyz.booster.repository.impl.UserRepository;
import com.github.lukoxyz.booster.runnable.BoosterTickRunnable;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

@Getter
public class BoosterPlugin extends JavaPlugin {

    @Getter private static BoosterPlugin instance;

    private ConfigLoader configLoader;
    private Connection connection;

    private UserController userController;
    private BoosterInventory boosterInventory;

    @Override
    public void onEnable() {

        instance = this;

        saveDefaultConfig();

        configLoader = new ConfigLoader(getConfig());
        connection = configLoader.setupConnection();

        connection.init();

        userController = new UserController(new UserRepository(connection));
        boosterInventory = new BoosterInventory(this);

        CommandRegister.register(new GiveBoosterCommand());
        CommandRegister.register(new BoosterTimeCommand(userController));

        Bukkit.getPluginManager().registerEvents(new ConnectionListener(userController), this);

        Bukkit.getPluginManager().registerEvents(new BoosterListener(userController), this);
        Bukkit.getPluginManager().registerEvents(new BoosterInteractListener(this), this);

        Bukkit.getScheduler().runTaskTimerAsynchronously(this, new BoosterTickRunnable(userController), 20L * 5, 20L * 5);

        Bukkit.getOnlinePlayers().forEach(player -> userController.getRepository().find(player.getName()).whenComplete((repositoryUser, ignored) -> {

            if (repositoryUser == null)
                repositoryUser = UserImpl.of(player.getName());

            userController.put(repositoryUser);

        }));

    }

    @Override
    public void onDisable() {

        if (connection != null) connection.shutdown();

        Bukkit.getScheduler().cancelTasks(this);
        HandlerList.unregisterAll(this);

    }

}

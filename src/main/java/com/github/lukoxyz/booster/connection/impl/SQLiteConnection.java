package com.github.lukoxyz.booster.connection.impl;

import com.github.lukoxyz.booster.BoosterPlugin;
import com.github.lukoxyz.booster.connection.Connection;
import com.github.lukoxyz.booster.connection.ConnectionType;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.DriverManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class SQLiteConnection implements Connection {

    private java.sql.Connection connection;
    private ExecutorService executorService;

    @Override
    public ConnectionType getType() { return ConnectionType.SQLITE; }

    @Override
    public void init() {

        try {

            Path folderPath = BoosterPlugin.getInstance().getDataFolder().toPath().resolve("storage");

            if (!Files.exists(folderPath))
                Files.createDirectories(folderPath);

            Path storagePath = folderPath.resolve("database.sql");

            if (!Files.exists(storagePath))
                Files.createFile(storagePath);

            Class.forName("org.sqlite.JDBC");

            connection = DriverManager.getConnection("jdbc:sqlite:" + storagePath);
            executorService = Executors.newSingleThreadExecutor();

        }

        catch (Exception exception) { exception.printStackTrace(); }

    }

    @Override
    public void shutdown() {

        try {

            if (connection == null || connection.isClosed()) return;

            connection.close();

        }

        catch (Exception exception) { exception.printStackTrace(); }

    }

    @Override
    public void consumeConnection(Consumer<java.sql.Connection> consumer) { executorService.execute(() -> consumer.accept(connection)); }

}

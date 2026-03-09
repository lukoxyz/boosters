package com.github.lukoxyz.booster.connection.impl;

import com.github.lukoxyz.booster.connection.Connection;
import com.github.lukoxyz.booster.connection.ConnectionType;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.SQLException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class HikariConnection implements Connection {

    private final String url, username, password;

    private HikariDataSource dataSource;
    private ExecutorService executorService;

    public HikariConnection(String url, String username, String password) {

        this.url = url;

        this.username = username;
        this.password = password;

    }

    @Override
    public ConnectionType getType() { return ConnectionType.HIKARI_CP; }

    @Override
    public void init() {

        try { Class.forName("com.mysql.jdbc.Driver"); }

        catch (Exception exception) { exception.printStackTrace(); }

        HikariConfig hikariConfig = new HikariConfig();

        hikariConfig.setJdbcUrl(url);

        hikariConfig.setUsername(username);
        hikariConfig.setPassword(password);

        hikariConfig.addDataSourceProperty("cachePrepStmts", "true");
        hikariConfig.addDataSourceProperty("prepStmtCacheSize", "250");
        hikariConfig.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        hikariConfig.addDataSourceProperty("useServerPrepStmts", "true");

        hikariConfig.setPoolName("Boosters | Hikari Connection");

        dataSource = new HikariDataSource(hikariConfig);
        executorService = Executors.newFixedThreadPool(hikariConfig.getMaximumPoolSize());

    }

    @Override
    public void shutdown() {

        if (dataSource != null && !dataSource.isClosed())
            dataSource.close();

        if (executorService != null && !executorService.isShutdown())
            executorService.shutdown();

    }

    @Override
    public void consumeConnection(Consumer<java.sql.Connection> consumer) {

        executorService.execute(() -> {

            try (java.sql.Connection connection = dataSource.getConnection()) {

                consumer.accept(connection);

            }

            catch (SQLException exception) { exception.printStackTrace(); }

        });

    }

}

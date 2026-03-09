package com.github.lukoxyz.booster.connection;

import java.util.function.Consumer;

public interface Connection {

    ConnectionType getType();

    void init();

    void shutdown();

    void consumeConnection(Consumer<java.sql.Connection> consumer);

}

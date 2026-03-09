package com.github.lukoxyz.booster.connection;

import java.util.Arrays;

public enum ConnectionType {

    HIKARI_CP,
    SQLITE;

    public static ConnectionType find(String name) { return Arrays.stream(ConnectionType.values())
            .filter(connectionType -> connectionType.name().equalsIgnoreCase(name)).findFirst().orElse(SQLITE); }

}

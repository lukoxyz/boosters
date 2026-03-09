package com.github.lukoxyz.booster.loader;

import com.github.lukoxyz.booster.connection.Connection;
import com.github.lukoxyz.booster.connection.ConnectionType;
import com.github.lukoxyz.booster.connection.impl.HikariConnection;
import com.github.lukoxyz.booster.connection.impl.SQLiteConnection;
import lombok.Getter;
import org.bukkit.configuration.file.FileConfiguration;

@Getter
public class ConfigLoader {

    private final ConnectionType connectionType;

    private final String url, username, password;

    public ConfigLoader(FileConfiguration configuration) {

        this.connectionType = ConnectionType.find(configuration.getString("storage.type"));

        this.url = configuration.getString("storage.url");
        this.username = configuration.getString("storage.username");
        this.password = configuration.getString("storage.password");

    }

    public Connection setupConnection() {

        if (connectionType == ConnectionType.HIKARI_CP)
            return new HikariConnection(url, username, password);

        return new SQLiteConnection();

    }

}

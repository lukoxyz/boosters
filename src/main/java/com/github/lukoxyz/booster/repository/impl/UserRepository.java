package com.github.lukoxyz.booster.repository.impl;

import com.github.lukoxyz.booster.BoosterConstants;
import com.github.lukoxyz.booster.adapter.Adapter;
import com.github.lukoxyz.booster.adapter.impl.BoosterAdapterImpl;
import com.github.lukoxyz.booster.adapter.impl.BoosterMapAdapterImpl;
import com.github.lukoxyz.booster.connection.Connection;
import com.github.lukoxyz.booster.connection.ConnectionType;
import com.github.lukoxyz.booster.model.Booster;
import com.github.lukoxyz.booster.model.User;
import com.github.lukoxyz.booster.model.impl.UserImpl;
import com.github.lukoxyz.booster.repository.Repository;
import com.gmail.nossr50.datatypes.skills.SkillType;
import org.json.simple.JSONObject;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class UserRepository implements Repository<User> {

    private final Connection connection;
    private final Adapter<Map<SkillType, Booster>> boosterMapAdapter = new BoosterMapAdapterImpl(new BoosterAdapterImpl());

    public UserRepository(Connection connection) { this.connection = connection; }

    @Override
    public void createTable() {

        connection.consumeConnection(current -> {

            try (PreparedStatement preparedStatement = current.prepareStatement(
                    String.format("create table if not exists %s (username varchar(16) primary key, boosters text)", BoosterConstants.USER_TABLE))) {

                preparedStatement.execute();

            }

            catch (SQLException exception) { exception.printStackTrace(); }

        });

    }

    @Override
    public CompletableFuture<User> find(String username) {

        CompletableFuture<User> completableFuture = new CompletableFuture<>();

        connection.consumeConnection(current -> {

            try (PreparedStatement preparedStatement = current.prepareStatement(
                    String.format("select boosters from %s where username=?", BoosterConstants.USER_TABLE))) {

                preparedStatement.setString(1, username);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {

                    if (!resultSet.next()) {

                        completableFuture.complete(null);
                        return;

                    }

                    String boostersJson = resultSet.getString("boosters");

                    JSONObject json = (JSONObject) BoosterConstants.JSON_PARSER.parse(boostersJson);
                    Map<SkillType, Booster> boosters = boosterMapAdapter.fromJson(json);

                    User user = UserImpl.of(username);

                    boosters.forEach(((skillType, booster) -> user.getBoosters().put(skillType, booster)));

                    completableFuture.complete(user);

                }

            }

            catch (Exception exception) { exception.printStackTrace(); }

        });

        return completableFuture;

    }

    @Override
    public void insert(User user) {

        connection.consumeConnection(current -> {

            try (PreparedStatement preparedStatement = current.prepareStatement(String.format(connection.getType() == ConnectionType.HIKARI_CP ?
                    "insert into %s (username, boosters) values (?,?) on duplicate key update boosters=values(boosters)"
                    :
                    "insert or replace into %s values (?,?)", BoosterConstants.USER_TABLE))) {

                preparedStatement.setString(1, user.getName());
                preparedStatement.setString(2, boosterMapAdapter.toJson(user.getBoosters()).toString());

                preparedStatement.executeUpdate();

            }

            catch (Exception exception) { exception.printStackTrace(); }

        });

    }

}

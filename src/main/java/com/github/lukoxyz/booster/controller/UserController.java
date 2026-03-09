package com.github.lukoxyz.booster.controller;

import com.github.lukoxyz.booster.model.User;
import com.github.lukoxyz.booster.repository.Repository;
import com.google.common.collect.Maps;
import lombok.Getter;

import java.util.Collection;
import java.util.Map;

@Getter
public class UserController {

    private final Repository<User> repository;
    private final Map<String, User> cache = Maps.newHashMap();

    public UserController(Repository<User> repository) {

        this.repository = repository;
        repository.createTable();

    }

    public User get(String username) { return cache.get(username); }

    public void put(User user) { cache.put(user.getName(), user); }

    public void invalidate(String username) { cache.remove(username); }

    public Collection<User> values() { return cache.values(); }

}

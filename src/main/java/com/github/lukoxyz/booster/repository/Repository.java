package com.github.lukoxyz.booster.repository;

import java.util.concurrent.CompletableFuture;

public interface Repository<T> {

    void createTable();

    CompletableFuture<T> find(String username);

    void insert(T obect);

}

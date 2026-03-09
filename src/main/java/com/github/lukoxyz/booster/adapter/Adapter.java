package com.github.lukoxyz.booster.adapter;

import org.json.simple.JSONObject;

public interface Adapter<T> {

    JSONObject toJson(T object);

    T fromJson(JSONObject json);

}

package com.github.lukoxyz.booster.adapter.impl;

import com.github.lukoxyz.booster.adapter.Adapter;
import com.github.lukoxyz.booster.model.Booster;
import com.gmail.nossr50.datatypes.skills.SkillType;
import com.google.common.collect.Maps;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.util.Map;

public class BoosterMapAdapterImpl implements Adapter<Map<SkillType, Booster>> {

    private final Adapter<Booster> boosterAdapter;

    public BoosterMapAdapterImpl(Adapter<Booster> boosterAdapter) { this.boosterAdapter = boosterAdapter; }

    @Override
    public JSONObject toJson(Map<SkillType, Booster> boosters) {

        JSONArray array = new JSONArray();

        boosters.values().forEach(booster -> array.add(boosterAdapter.toJson(booster)));

        JSONObject json = new JSONObject();
        json.put("boosters", array);

        return json;
    }

    @Override
    public Map<SkillType, Booster> fromJson(JSONObject json) {

        JSONArray boostersArray = (JSONArray) json.get("boosters");
        Map<SkillType, Booster> boosterMap = Maps.newHashMap();

        boostersArray.forEach(serializedBooster -> {

            Booster booster = boosterAdapter.fromJson((JSONObject) serializedBooster);
            boosterMap.put(booster.getType(), booster);

        });

        return boosterMap;

    }

}

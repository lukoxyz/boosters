package com.github.lukoxyz.booster.adapter.impl;

import com.github.lukoxyz.booster.adapter.Adapter;
import com.github.lukoxyz.booster.model.Booster;
import com.github.lukoxyz.booster.model.impl.BoosterImpl;
import com.gmail.nossr50.datatypes.skills.SkillType;
import org.json.simple.JSONObject;

public class BoosterAdapterImpl implements Adapter<Booster> {

    @Override
    public JSONObject toJson(Booster booster) {

        JSONObject json = new JSONObject();

        json.put("type", String.valueOf(booster.getType().ordinal()));
        json.put("remainingTime", String.valueOf(booster.getRemainingSeconds()));

        json.put("multiplier", String.valueOf(booster.getMultiplier()));

        return json;

    }

    @Override
    public Booster fromJson(JSONObject json) {

        int ordinal = Integer.parseInt(json.get("type").toString());
        int remainingTime = Integer.parseInt(json.get("remainingTime").toString());

        double multiplier = Double.parseDouble(json.get("multiplier").toString());

        return BoosterImpl.of(SkillType.values()[ordinal], multiplier, remainingTime);

    }

}

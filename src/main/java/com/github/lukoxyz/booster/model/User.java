package com.github.lukoxyz.booster.model;

import com.gmail.nossr50.datatypes.skills.SkillType;

import java.util.Map;

public interface User {

    String getName();

    Map<SkillType, Booster> getBoosters();

}

package com.github.lukoxyz.booster.model;

import com.gmail.nossr50.datatypes.skills.SkillType;

public interface Booster {

    SkillType getType();

    void setType(SkillType type);

    double getMultiplier();

    int getRemainingSeconds();

    void setRemainingSeconds(int remainingSeconds);

}

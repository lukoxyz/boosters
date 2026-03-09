package com.github.lukoxyz.booster.model.impl;

import com.github.lukoxyz.booster.model.Booster;
import com.gmail.nossr50.datatypes.skills.SkillType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor(staticName = "of")

@Getter
@Setter

public class BoosterImpl implements Booster {

    private SkillType type;
    private final double multiplier;

    private int remainingSeconds;

}

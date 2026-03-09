package com.github.lukoxyz.booster.model.impl;

import com.github.lukoxyz.booster.model.Booster;
import com.github.lukoxyz.booster.model.User;
import com.gmail.nossr50.datatypes.skills.SkillType;
import com.google.common.collect.Maps;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@AllArgsConstructor(staticName = "of")

@Getter
@Setter

public class UserImpl implements User {

    private final String name;
    private final Map<SkillType, Booster> boosters = Maps.newEnumMap(SkillType.class);

}

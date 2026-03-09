package com.github.lukoxyz.booster.listener;

import com.github.lukoxyz.booster.controller.UserController;
import com.github.lukoxyz.booster.model.User;
import com.gmail.nossr50.datatypes.skills.SkillType;
import com.gmail.nossr50.events.experience.McMMOPlayerXpGainEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public class BoosterListener implements Listener {

    private final UserController userController;

    public BoosterListener(UserController userController) { this.userController = userController; }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    void on(McMMOPlayerXpGainEvent event) {

        Player player = event.getPlayer();
        User user = userController.get(player.getName());

        SkillType skillType = event.getSkill();

        if (user == null || !user.getBoosters().containsKey(skillType)) return;

        event.setRawXpGained((float) (event.getRawXpGained() * user.getBoosters().get(skillType).getMultiplier()));

    }

}

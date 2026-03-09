package com.github.lukoxyz.booster.listener;

import com.github.lukoxyz.booster.BoosterPlugin;
import com.github.lukoxyz.booster.builder.BoosterBuilder;
import com.github.lukoxyz.booster.model.impl.BoosterImpl;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class BoosterInteractListener implements Listener {

    private final BoosterPlugin plugin;

    public BoosterInteractListener(BoosterPlugin plugin) { this.plugin = plugin; }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    void on(PlayerInteractEvent event) {

        Player player = event.getPlayer();
        ItemStack itemStack = player.getItemInHand();

        if (itemStack == null || itemStack.getType() == Material.AIR) return;

        net.minecraft.server.v1_8_R3.ItemStack nmsItemStack = CraftItemStack.asNMSCopy(itemStack);
        NBTTagCompound nbtTagCompound = nmsItemStack.getTag();

        double multiplier = BoosterBuilder.getMultiplier(nbtTagCompound);

        if (multiplier == 0.) return;

        int duration = BoosterBuilder.getDuration(nbtTagCompound);

        if(duration == 0) return;

        event.setCancelled(true);

        event.setUseInteractedBlock(Event.Result.DENY);
        event.setUseItemInHand(Event.Result.DENY);

        plugin.getBoosterInventory().open(player, BoosterImpl.of(null, multiplier, duration));

    }

}

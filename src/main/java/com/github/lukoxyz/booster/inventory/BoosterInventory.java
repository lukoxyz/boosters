package com.github.lukoxyz.booster.inventory;

import com.github.lukoxyz.booster.BoosterPlugin;
import com.github.lukoxyz.booster.builder.BoosterBuilder;
import com.github.lukoxyz.booster.controller.UserController;
import com.github.lukoxyz.booster.misc.CustomItem;
import com.github.lukoxyz.booster.model.Booster;
import com.github.lukoxyz.booster.model.User;
import com.gmail.nossr50.datatypes.skills.SkillType;
import com.google.common.collect.Maps;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Map;

public class BoosterInventory implements Listener {

    private final Map<String, Booster> boosterContexts = Maps.newHashMap();
    private final UserController userController;

    public BoosterInventory(BoosterPlugin plugin) {

        this.userController = plugin.getUserController();
        Bukkit.getPluginManager().registerEvents(this, plugin);

    }

    public void open(Player player, Booster booster) {

        Inventory inventory = Bukkit.createInventory(null, 9 * 4, "Selecione uma Habilidade");

        inventory.setItem(11, new CustomItem(Material.DIAMOND_SWORD).name("§eEspadas").hideAttributes().make());
        inventory.setItem(12, new CustomItem(Material.DIAMOND_PICKAXE).name("§eMineração").hideAttributes().make());
        inventory.setItem(13, new CustomItem(Material.DIAMOND_SPADE).name("§eEscavação").hideAttributes().make());
        inventory.setItem(14, new CustomItem(Material.DIAMOND_BOOTS).name("§eAcrobacia").hideAttributes().make());
        inventory.setItem(15, new CustomItem(Material.DIAMOND_AXE).name("§eMachados").hideAttributes().make());
        inventory.setItem(22, new CustomItem(Material.SEEDS).name("§eHerbalismo").hideAttributes().make());

        player.openInventory(inventory);
        boosterContexts.put(player.getName(), booster);

    }

    @EventHandler
    void on(InventoryCloseEvent event) { boosterContexts.remove(event.getPlayer().getName()); }

    @EventHandler
    void on(InventoryClickEvent event) {

        Player player = (Player) event.getWhoClicked();

        if (!boosterContexts.containsKey(player.getName())) return;

        event.setCancelled(true);

        ItemStack itemStack = event.getCurrentItem();

        if (itemStack == null || itemStack.getType() == Material.AIR) return;

        SkillType skillType = null;

        switch (event.getRawSlot()) {

            case 11: skillType = SkillType.SWORDS; break;
            case 12: skillType = SkillType.MINING; break;
            case 13: skillType = SkillType.EXCAVATION; break;
            case 14: skillType = SkillType.ACROBATICS; break;
            case 15: skillType = SkillType.AXES; break;
            case 22: skillType = SkillType.HERBALISM; break;

        }

        if (skillType == null) return;

        User user = userController.get(player.getName());

        if (user == null) return;

        Booster booster = boosterContexts.get(player.getName());

        if (booster == null) return;

        if (user.getBoosters().containsKey(skillType)) {

            player.sendMessage("§cVocê já possui um booster ativo nesta habilidade.");
            return;

        }

        boolean removed = false;

        for (ItemStack currentStack : player.getInventory()) {

            if (currentStack == null) return;

            net.minecraft.server.v1_8_R3.ItemStack nmsCurrentStack = CraftItemStack.asNMSCopy(currentStack);
            NBTTagCompound nbtTagCompound = nmsCurrentStack.getTag();

            double multiplier = BoosterBuilder.getMultiplier(nbtTagCompound);

            if (multiplier == 0.) continue;

            if (currentStack.getAmount() > 1) currentStack.setAmount(currentStack.getAmount() - 1);

            else {

                currentStack.setDurability((short) 1);
                player.getInventory().remove(currentStack);

            }

            removed = true;
            break;

        }

        player.closeInventory();

        if (!removed) return;

        booster.setType(skillType);

        user.getBoosters().put(skillType, booster);
        userController.getRepository().insert(user);

        player.sendMessage(String.format("§eVocê ativou um booster de x%s por %s minutos!", booster.getMultiplier(), booster.getRemainingSeconds() / 60));

    }

}

package com.github.lukoxyz.booster.builder;

import com.github.lukoxyz.booster.misc.CustomItem;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.minecraft.server.v1_8_R3.NBTTagList;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class BoosterBuilder {

    public static ItemStack build(double boosterMultiplier, int boosterDurationSeconds) {

        return new CustomItem(Material.BLAZE_POWDER).name("§aBooster de Experiência").lore(

                "§7Multiplica seus ganhos em uma habilidade",
                String.format("§7à sua escolha em §fx%s §7por §f%d minutos.", boosterMultiplier, boosterDurationSeconds / 60)
        
        ).nbt("ench", new NBTTagList()).nbt("boosterDuration", boosterDurationSeconds).nbt("boosterMultiplier", boosterMultiplier).make();

    }
    
    public static int getDuration(NBTTagCompound nbtTagCompound) {

        if (nbtTagCompound == null || !nbtTagCompound.hasKey("boosterDuration")) return 0;
        
        return nbtTagCompound.getInt("boosterDuration");
        
    }

    public static double getMultiplier(NBTTagCompound nbtTagCompound) {

        if (nbtTagCompound == null || !nbtTagCompound.hasKey("boosterMultiplier")) return 0.;

        return nbtTagCompound.getInt("boosterMultiplier");

    }

}

package com.github.lukoxyz.booster.misc;

import net.minecraft.server.v1_8_R3.NBTTagCompound;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;

public class CustomItem {

    private ItemStack itemStack;

    public CustomItem(Material material) { itemStack = new ItemStack(material); }

    public CustomItem(ItemStack itemStack) { this.itemStack = itemStack; }

    public CustomItem name(String name) {

        ItemMeta itemMeta = itemStack.getItemMeta();

        itemMeta.setDisplayName(name);
        itemStack.setItemMeta(itemMeta);

        return this;

    }

    public CustomItem lore(String... lore) {

        ItemMeta itemMeta = itemStack.getItemMeta();

        itemMeta.setLore(Arrays.asList(lore));
        itemStack.setItemMeta(itemMeta);

        return this;

    }

    public CustomItem hideAttributes() {

        ItemMeta itemMeta = itemStack.getItemMeta();

        itemMeta.addItemFlags(ItemFlag.values());
        itemStack.setItemMeta(itemMeta);

        return this;

    }

    public CustomItem data(int data) {

        itemStack.setDurability((short) data);
        return this;

    }

    public CustomItem amount(int amount) {

        itemStack.setAmount(amount);
        return this;

    }

    public CustomItem nbt(String key, Object object) {

        net.minecraft.server.v1_8_R3.ItemStack nmsItemStack = CraftItemStack.asNMSCopy(itemStack);
        NBTTagCompound nbtTagCompound = nmsItemStack.getTag();

        if (nbtTagCompound == null) nbtTagCompound = new NBTTagCompound();

        if (object instanceof String)
            nbtTagCompound.setString(key, (String) object);

        else if (object instanceof Byte)
            nbtTagCompound.setByte(key, (Byte) object);

        else if (object instanceof Short)
            nbtTagCompound.setShort(key, (Short) object);

        else if (object instanceof Long)
            nbtTagCompound.setLong(key, (Long) object);

        else if (object instanceof Float)
            nbtTagCompound.setFloat(key, (Float) object);

        else if (object instanceof Integer)
            nbtTagCompound.setInt(key, (Integer) object);

        else if (object instanceof Double)
            nbtTagCompound.setDouble(key, (Double) object);

        else if (object instanceof Boolean)
            nbtTagCompound.setBoolean(key, (Boolean) object);

        nmsItemStack.setTag(nbtTagCompound);

        itemStack = CraftItemStack.asBukkitCopy(nmsItemStack);
        return this;

    }

    public ItemStack make() { return itemStack; }

}

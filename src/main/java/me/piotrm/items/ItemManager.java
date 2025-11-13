package me.piotrm.items;

import me.piotrm.MCBattlePlugin;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class ItemManager {

    public static ItemStack snowballBattleMode;
    public static ItemStack experienceBottleBattleMode;

    public static void init(MCBattlePlugin pluginInstance) {
        createSnowballBattleMode(pluginInstance);
        createExperienceBottleBattleMode(pluginInstance);
    }

    private static void createSnowballBattleMode(MCBattlePlugin pluginInstance) {
        ItemStack item = new ItemStack(Material.SNOWBALL);
        ItemMeta meta = item.getItemMeta();
        NamespacedKey key = new NamespacedKey(
                pluginInstance,
                Objects.requireNonNull(pluginInstance.getConfig().getString("battle-mode.items.snowball.key"))
        );
        if (!Objects.isNull(meta)) {
            meta.setDisplayName(
                    Objects.requireNonNull(pluginInstance.getConfig().getString("battle-mode.items.snowball.name")));
            List<String> lore = Objects.requireNonNull(pluginInstance.getConfig().getStringList("battle-mode.items.snowball.description"));
            meta.setLore(lore);
            meta.getPersistentDataContainer().set(key, PersistentDataType.DOUBLE, 11.11);
        }
        item.setItemMeta(meta);
        snowballBattleMode = item;
    }

    private static void createExperienceBottleBattleMode(MCBattlePlugin pluginInstance) {
        ItemStack item = new ItemStack(Material.EXPERIENCE_BOTTLE);
        ItemMeta meta = item.getItemMeta();
        NamespacedKey key = new NamespacedKey(
                pluginInstance,
                Objects.requireNonNull(pluginInstance.getConfig().getString("battle-mode.items.experience-bottle.key"))
        );
        if (!Objects.isNull(meta)) {
            meta.setDisplayName(
                    Objects.requireNonNull(pluginInstance.getConfig().getString("battle-mode.items.experience-bottle.name")));
            List<String> lore = Objects.requireNonNull(pluginInstance.getConfig().getStringList("battle-mode.items.experience-bottle.description"));
            meta.setLore(lore);
            meta.getPersistentDataContainer().set(key, PersistentDataType.DOUBLE, 22.22);
        }
        item.setItemMeta(meta);
        experienceBottleBattleMode = item;
    }
}

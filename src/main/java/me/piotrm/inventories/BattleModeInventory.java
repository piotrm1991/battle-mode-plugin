package me.piotrm.inventories;

import me.piotrm.BattleModeMain;
import me.piotrm.MCBattlePlugin;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class BattleModeInventory implements InventoryHolder {

    private final Inventory menu;
    private final BattleModeMain battleModeMain;
    private final MCBattlePlugin pluginInstance;
    private ItemStack acceptON;
    private ItemStack acceptOFF;
    private ItemStack tileON;
    private ItemStack tileOFF;
    private ItemStack decline;

    public BattleModeInventory(BattleModeMain battleModeMain, MCBattlePlugin pluginInstance) {
        this.battleModeMain = battleModeMain;
        this.menu = Bukkit.createInventory(this, 9, ChatColor.RED + battleModeMain.getConfig().getString("battle-mode.gui.title"));
        this.pluginInstance = pluginInstance;
        createItems();
        init();
    }

    private void createItems() {
        acceptON = createItem(
                Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.accept.name")),
                Material.DIAMOND_SWORD,
                Collections.singletonList(Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.accept.description-on"))),
                Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.accept.key"))
                );
        acceptOFF = createItem(
                Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.accept.name")),
                Material.DIAMOND_SWORD,
                Collections.singletonList(Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.accept.description-off"))),
                Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.accept.key"))
        );
        tileON = createItem(
                Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.tile.name-on")),
                Material.LIME_STAINED_GLASS_PANE,
                Objects.requireNonNull(battleModeMain.getConfig().getStringList("battle-mode.gui.items.tile.description-on")),
                ""
        );
        tileOFF = createItem(
                Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.tile.name-off")),
                Material.RED_STAINED_GLASS_PANE,
                Objects.requireNonNull(battleModeMain.getConfig().getStringList("battle-mode.gui.items.tile.description-off")),
                ""
        );
        decline = createItem(
                Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.decline.name")),
                Material.BARRIER,
                Collections.singletonList(Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.decline.description"))),
                Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.decline.key"))
        );
    }

    public Inventory getInventory() {

        return menu;
    }

    private void init() {
        menu.setItem(0, (battleModeMain.getBattleModeFlag() ? acceptOFF : acceptON));
        for (int i = 1; i < 8; i++) {
            menu.setItem(i, (battleModeMain.getBattleModeFlag() ? tileON : tileOFF));
        }
        menu.setItem(8, decline);
    }

    private ItemStack createItem(String name, Material material, List<String> lore, String key) {
        ItemStack item = new ItemStack(material, 1);
        ItemMeta meta = item.getItemMeta();
        if (!Objects.isNull(meta)) {
            meta.setDisplayName(name);
            meta.setLore(lore);
            if (!key.isBlank()) {
                NamespacedKey namespacedKey = new NamespacedKey(
                        pluginInstance,
                        key);
                meta.getPersistentDataContainer().set(namespacedKey, PersistentDataType.DOUBLE, 33.33);
            }
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        }
        item.setItemMeta(meta);

        return item;
    }
}

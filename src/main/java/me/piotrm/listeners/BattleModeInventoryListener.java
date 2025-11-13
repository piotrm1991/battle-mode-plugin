package me.piotrm.listeners;

import me.piotrm.BattleModeMain;
import me.piotrm.MCBattlePlugin;
import me.piotrm.inventories.BattleModeInventory;
import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.Objects;

public class BattleModeInventoryListener implements Listener {

    private final BattleModeMain battleModeMain;
    private final MCBattlePlugin pluginInstance;

    public BattleModeInventoryListener(BattleModeMain battleModeMain, MCBattlePlugin pluginInstance) {
        this.battleModeMain = battleModeMain;
        this.pluginInstance = pluginInstance;
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (e.getClickedInventory() == null) { return; }
        if (e.getClickedInventory().getHolder() instanceof BattleModeInventory) {
            e.setCancelled(true);
            Player player = (Player) e.getWhoClicked();
            if (e.getCurrentItem() == null) return;
            NamespacedKey namespacedKeyAccept = new NamespacedKey(
                    pluginInstance,
                    Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.accept.key")));
            NamespacedKey namespacedKeyDecline = new NamespacedKey(
                    pluginInstance,
                    Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.gui.items.decline.key")));
            if (Objects.requireNonNull(e.getCurrentItem().getItemMeta()).getPersistentDataContainer().has(namespacedKeyAccept) &&
               !battleModeMain.getBattleModeFlag()) {
                player.sendMessage(
                        ChatColor.GREEN +
                                Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.message.start-battle")));
                battleModeMain.startBattleMode();
                player.closeInventory();
            } else if (Objects.requireNonNull(e.getCurrentItem().getItemMeta()).getPersistentDataContainer().has(namespacedKeyAccept) &&
                    battleModeMain.getBattleModeFlag()) {
                player.sendMessage(
                        ChatColor.RED +
                                Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.message.stop-battle")));
                battleModeMain.stopBattleMode();
                player.closeInventory();
            } else if (Objects.requireNonNull(e.getCurrentItem().getItemMeta()).getPersistentDataContainer().has(namespacedKeyDecline)) {
                player.closeInventory();
            }
        }
        e.setCancelled(true);
    }
}

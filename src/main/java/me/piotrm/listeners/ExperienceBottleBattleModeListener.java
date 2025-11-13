package me.piotrm.listeners;

import me.piotrm.BattleModeMain;
import me.piotrm.MCBattlePlugin;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ExpBottleEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import java.util.Objects;

public class ExperienceBottleBattleModeListener implements Listener {

    private final MCBattlePlugin pluginInstance;
    private final BattleModeMain battleModeMain;

    public ExperienceBottleBattleModeListener(MCBattlePlugin pluginInstance, BattleModeMain battleModeMain) {
        this.pluginInstance = pluginInstance;
        this.battleModeMain = battleModeMain;
    }

    @EventHandler
    public void onBottleHit(ExpBottleEvent e){
        PersistentDataContainer container = Objects.requireNonNull(e.getEntity().getItem().getItemMeta()).getPersistentDataContainer();
        NamespacedKey namespacedKey = new NamespacedKey(
                pluginInstance,
                Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.items.experience-bottle.key")));
        if (container.has(namespacedKey, PersistentDataType.DOUBLE) && battleModeMain.getBattleModeFlag()) {
            e.setShowEffect(false);
            e.setExperience(0);
            if (!Objects.isNull(e.getHitBlock())) {
                Block block = e.getHitBlock();
                block.getRelative(BlockFace.NORTH).breakNaturally();
                block.getRelative(BlockFace.SOUTH).breakNaturally();
                block.getRelative(BlockFace.EAST).breakNaturally();
                block.getRelative(BlockFace.WEST).breakNaturally();
                block.breakNaturally();
            } else {
                e.setCancelled(true);
            }
        }
    }
}

package me.piotrm.listeners;

import me.piotrm.BattleModeMain;
import me.piotrm.MCBattlePlugin;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import java.util.Objects;

public class SnowBallBattleModeListener implements Listener {

    private final MCBattlePlugin pluginInstance;
    private final BattleModeMain battleModeMain;

    public SnowBallBattleModeListener(MCBattlePlugin pluginInstance, BattleModeMain battleModeMain) {
        this.pluginInstance = pluginInstance;
        this.battleModeMain = battleModeMain;
    }

    @EventHandler
    public void onSnowBallHit(ProjectileHitEvent e){
        if (e.getEntity().getShooter() instanceof Player) {
            if (e.getEntityType().equals(EntityType.SNOWBALL)) {
                Snowball snowball = (Snowball) e.getEntity();
                PersistentDataContainer container = Objects.requireNonNull(snowball.getItem().getItemMeta()).getPersistentDataContainer();
                NamespacedKey namespacedKey = new NamespacedKey(
                        pluginInstance,
                        Objects.requireNonNull(battleModeMain.getConfig().getString("battle-mode.items.snowball.key")));
                if (container.has(namespacedKey, PersistentDataType.DOUBLE) && battleModeMain.getBattleModeFlag()) {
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
    }
}

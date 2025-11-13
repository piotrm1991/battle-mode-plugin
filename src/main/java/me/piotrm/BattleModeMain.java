package me.piotrm;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

import static me.piotrm.items.ItemManager.experienceBottleBattleMode;
import static me.piotrm.items.ItemManager.snowballBattleMode;

public class BattleModeMain {

    private boolean battleModeFlag;
    private final FileConfiguration config;

    public BattleModeMain(MCBattlePlugin pluginInstance) {
        battleModeFlag = false;
        this.config = pluginInstance.getConfig();
    }

    public void startBattleMode() {
        battleModeFlag = true;
        Collection<? extends Player> onlinePlayers = Bukkit.getServer().getOnlinePlayers();
        for (Player p : onlinePlayers) {
            ItemStack snowball = snowballBattleMode;
            snowball.setAmount(config.getInt("battle-mode.items.snowball.number"));
            p.getInventory().addItem(snowball);
            ItemStack bottle = experienceBottleBattleMode;
            bottle.setAmount(config.getInt("battle-mode.items.experience-bottle.number"));
            p.getInventory().addItem(bottle);
        }
    }

    public void stopBattleMode() {
        battleModeFlag = false;
        Collection<? extends Player> onlinePlayers = Bukkit.getServer().getOnlinePlayers();
        for (Player p : onlinePlayers) {
            Arrays.stream(p.getInventory().getContents())
                    .filter(i -> !Objects.isNull(i))
                    .filter(i -> i.isSimilar(snowballBattleMode) || i.isSimilar(experienceBottleBattleMode))
                    .forEach(i -> p.getInventory().removeItem(i));
        }
    }

    public boolean getBattleModeFlag() {

        return battleModeFlag;
    }

    public FileConfiguration getConfig() {

        return config;
    }
}

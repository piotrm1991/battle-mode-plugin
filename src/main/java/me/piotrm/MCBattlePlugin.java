package me.piotrm;

import me.piotrm.commands.BattleModeCommand;
import me.piotrm.items.ItemManager;
import me.piotrm.listeners.BattleModeInventoryListener;
import me.piotrm.listeners.ExperienceBottleBattleModeListener;
import me.piotrm.listeners.SnowBallBattleModeListener;
import org.bukkit.plugin.java.JavaPlugin;

public class MCBattlePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        BattleModeMain battleModeMain = new BattleModeMain(this);
        saveDefaultConfig();
        ItemManager.init(this);
        getCommand("battle").setExecutor(new BattleModeCommand(battleModeMain, this));
        getServer().getPluginManager().registerEvents(new BattleModeInventoryListener(battleModeMain, this), this);
        getServer().getPluginManager().registerEvents(new SnowBallBattleModeListener(this, battleModeMain), this);
        getServer().getPluginManager().registerEvents(new ExperienceBottleBattleModeListener(this, battleModeMain), this);
    }
}

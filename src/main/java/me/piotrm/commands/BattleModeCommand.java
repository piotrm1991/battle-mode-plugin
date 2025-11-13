package me.piotrm.commands;

import me.piotrm.BattleModeMain;
import me.piotrm.MCBattlePlugin;
import me.piotrm.inventories.BattleModeInventory;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

import java.util.Objects;


public class BattleModeCommand implements CommandExecutor {

    private final BattleModeMain battleModeMain;
    private final MCBattlePlugin pluginInstance;

    public BattleModeCommand(BattleModeMain battleModeMain, MCBattlePlugin pluginInstance) {
        this.battleModeMain = battleModeMain;
        this.pluginInstance = pluginInstance;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] strings) {

        if (command.getName().equalsIgnoreCase("battle")) {
            if (sender instanceof Player player) {
                if (player.hasPermission("battle.admin")) {
                    BattleModeInventory inv = new BattleModeInventory(battleModeMain, pluginInstance);
                    player.openInventory(inv.getInventory());
                } else {
                    player.sendMessage(Objects.requireNonNull(battleModeMain.getConfig()
                            .getString("battle-mode.message.no-permission")));
                }
            } else {
                sender.sendMessage(Objects.requireNonNull(battleModeMain.getConfig()
                        .getString("battle-mode.message.can-not-use-command")));
            }
        }

        return true;
    }
}

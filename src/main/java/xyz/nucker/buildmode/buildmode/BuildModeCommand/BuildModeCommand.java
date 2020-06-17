package xyz.nucker.buildmode.buildmode.BuildModeCommand;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.buildmode.BuildMode;
import xyz.nucker.buildmode.buildmode.ModeManager;

import static xyz.nucker.buildmode.buildmode.BuildMode.msg;

public class BuildModeCommand implements CommandExecutor {

    Plugin plugin = BuildMode.getPlugin(BuildMode.class);



    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player) sender;
            if (p.hasPermission("buildmode.command")) {
                if (!ModeManager.buildModePlayers.contains(p.getUniqueId().toString())) {
                    ModeManager.buildModePlayers.remove(p.getUniqueId().toString());
                    p.sendMessage(msg(plugin.getConfig().getString("buildmode-enabled")));
                } else {
                    ModeManager.buildModePlayers.add(p.getUniqueId().toString());
                    p.sendMessage(msg(plugin.getConfig().getString("buildmode-disabled")));
                }
            }
        }
        return true;
    }
}

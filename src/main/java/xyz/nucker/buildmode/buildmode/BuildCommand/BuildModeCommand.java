package xyz.nucker.buildmode.buildmode.BuildCommand;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.buildmode.BuildMode;
import xyz.nucker.buildmode.buildmode.Data.Arraylists;

public class BuildModeCommand implements CommandExecutor {


    private Plugin plugin = BuildMode.getPlugin(BuildMode.class);

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        plugin.getConfig();
        plugin.saveDefaultConfig();

        Player n = (Player) sender;
        if (sender instanceof Player) {
            if (n.hasPermission("buildmode.use")) {
                if (args.length == 0) {
                    if (Arraylists.BuildModePlayers.contains(n)) {
                        Arraylists.BuildModePlayers.remove(n);
                        n.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("buildmode-off")));
                    } else {
                        n.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("buildmode-on")));
                        Arraylists.BuildModePlayers.add(n);
                    }

                } else {
                    Player t = Bukkit.getPlayerExact(args[0]);
                    if(Arraylists.BuildModePlayers.contains(t)) {
                        Arraylists.BuildModePlayers.remove(t);
                        t.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("buildmode-disabled-by-other") + " " + n.getDisplayName()));
                        n.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("buildmode-disabled-for-other") + " " + t.getDisplayName()));
                    }else{
                        Arraylists.BuildModePlayers.add(t);
                        t.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("buildmode-enabled-by-other" + " " + n.getDisplayName())));
                        n.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("buildmode-enabled-for-other") +" " + t.getDisplayName()));
                    }



                }
            }else{
                n.sendMessage(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("no-perm-message")));
            }

        }
        return true;
    }
}

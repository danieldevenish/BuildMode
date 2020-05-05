package xyz.nucker.buildmode.buildmode.OtherCommands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.buildmode.BuildMode;

public class CoreCommand implements CommandExecutor {
    private Plugin plugin = BuildMode.getPlugin(BuildMode.class);
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (sender instanceof Player) {
            Player n = (Player) sender;
            if (args.length > 0) {
                args[0].equalsIgnoreCase("reload");
                plugin.reloadConfig();
                n.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aPlugin has been reloaded has been reloaded."));

            } else if (args.length > 0) {
                args[0].equalsIgnoreCase("rl");
                plugin.reloadConfig();
                n.sendMessage(ChatColor.translateAlternateColorCodes('&', "&aPlugin has been reloaded has been reloaded."));
            }else{
                n.sendMessage(ChatColor.translateAlternateColorCodes('&', "&a-----------------------------------------------------"));
                n.sendMessage(ChatColor.translateAlternateColorCodes('&', "&fBuildMode developed by Nucker"));
                n.sendMessage(ChatColor.translateAlternateColorCodes('&', "&fSpigotMC: "));
                n.sendMessage(ChatColor.translateAlternateColorCodes('&', "&fMC-Market: "));
                n.sendMessage(ChatColor.translateAlternateColorCodes('&', "&fGitHub: github.com/NuckerTheDev/BuildMode"));
                n.sendMessage(ChatColor.translateAlternateColorCodes('&', "Version: 1.0"));
                n.sendMessage(ChatColor.translateAlternateColorCodes('&', "&a-----------------------------------------------------"));
            }
        }
        return true;
    }
}

package xyz.nucker.buildmode.buildmode.BuildModeCommand;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.buildmode.BuildMode;
import xyz.nucker.buildmode.buildmode.ModeManager;

import static xyz.nucker.buildmode.buildmode.BuildMode.log;
import static xyz.nucker.buildmode.buildmode.BuildMode.msg;

public class BuildModeCommand implements CommandExecutor {

    Plugin plugin = BuildMode.getPlugin(BuildMode.class);


    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player) sender;
                    if (args.length == 0) {
                        if (p.hasPermission("buildmode.command")) {
                        if (ModeManager.buildModePlayers.contains(p.getUniqueId().toString())) {
                            ModeManager.buildModePlayers.remove(p.getUniqueId().toString());
                            p.sendMessage(msg(plugin.getConfig().getString("buildmode-enabled")));
                        } else {
                            ModeManager.buildModePlayers.add(p.getUniqueId().toString());
                            p.sendMessage(msg(plugin.getConfig().getString("buildmode-disabled")));
                        }
                    } else if (args.length == 1)    {
                        if(args[1] != null) {
                            Player t = Bukkit.getPlayerExact(args[1]);
                        if (p.hasPermission("buildmode.other")) {
                            if (!ModeManager.buildModePlayers.contains(t.getUniqueId().toString())) {
                                ModeManager.buildModePlayers.remove(t.getUniqueId().toString());
                                p.sendMessage(msg(plugin.getConfig().getString("buildmode-on-for-target")
                                        .replace("<target>", t.getDisplayName())
                                        .replace("<player>", t.getDisplayName())
                                ));
                                t.sendMessage(msg(plugin.getConfig().getString("buildmode-on-from-player")
                                        .replace("<target>", t.getDisplayName())
                                        .replace("<player>", p.getDisplayName())
                                ));
                            } else {
                                ModeManager.buildModePlayers.add(t.getUniqueId().toString());
                                p.sendMessage(msg(plugin.getConfig().getString("buildmode-off-for-target")
                                        .replace("<target>", t.getDisplayName())
                                        .replace("<player>", t.getDisplayName())
                                ));
                                t.sendMessage(msg(plugin.getConfig().getString("buildmode-off-from-player")
                                        .replace("<target>", t.getDisplayName())
                                        .replace("<player>", p.getDisplayName())
                                ));
                            }
                        }
                    } else {
                        p.sendMessage(command.getUsage());
                    }
                    }
                }
            }
        return true;
        }
    }

package xyz.nucker.buildmode.BuildModeCommand;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.BuildMode;
import xyz.nucker.buildmode.ModeManager;

public class BuildModeCommand implements CommandExecutor {

    Plugin plugin = BuildMode.getPlugin(BuildMode.class);


    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if(sender instanceof Player) {
            Player p = (Player) sender;
            if(args.length == 0){
                if(p.hasPermission("buildmode.command")) {
                    if(ModeManager.buildModePlayers.contains(p.getUniqueId().toString())) {
                        ModeManager.buildModePlayers.remove(p.getUniqueId().toString());
                        p.sendMessage(BuildMode.msg(plugin.getConfig().getString("buildmode-enabled")
                                .replace("<player>", p.getDisplayName())
                        ));
                    }else {
                        ModeManager.buildModePlayers.add(p.getUniqueId().toString());
                        p.sendMessage(BuildMode.msg(plugin.getConfig().getString("buildmode-disabled")
                                .replace("<player>", p.getDisplayName())
                        ));
                    }
                }else {
                    p.sendMessage(BuildMode.msg(plugin.getConfig().getString("permission-message")));
                }
            }else if (args.length == 1) {
                Player target = Bukkit.getPlayerExact(args[0]);
                if (target != null) {
                    if (p.hasPermission(BuildMode.msg(plugin.getConfig().getString("permission-message")))) {
                        if (ModeManager.buildModePlayers.contains(target.getUniqueId().toString())) {
                            ModeManager.buildModePlayers.remove(target.getUniqueId().toString());
                            target.sendMessage(BuildMode.msg(plugin.getConfig().getString("buildmode-on-from-player")
                                    .replace("<target>", target.getDisplayName())
                                    .replace("<player>", p.getDisplayName())
                            ));
                            p.sendMessage(BuildMode.msg(plugin.getConfig().getString("buildmode-on-for-target")
                                    .replace("<target>", target.getDisplayName())
                                    .replace("<player>", p.getDisplayName())
                            ));
                        } else {
                            ModeManager.buildModePlayers.add(p.getUniqueId().toString());
                            target.sendMessage(BuildMode.msg(plugin.getConfig().getString("buildmode-off-from-player")
                                    .replace("<target>", target.getDisplayName())
                                    .replace("<player>", p.getDisplayName())
                            ));
                            p.sendMessage(BuildMode.msg(plugin.getConfig().getString("buildmode-off-for-target")
                                    .replace("<target>", target.getDisplayName())
                                    .replace("<player>", p.getDisplayName())
                            ));
                        }
                    } else {
                        p.sendMessage(BuildMode.msg(plugin.getConfig().getString("permission-message")));
                    }
                } else if (args[0].equalsIgnoreCase("reload")) {
                    plugin.reloadConfig();
                    p.sendMessage(BuildMode.msg(plugin.getConfig().getString("reload-message")));
                } else {
                    p.sendMessage(BuildMode.msg(plugin.getConfig().getString("not-online-message")
                            .replace("<target>", target.getDisplayName())
                            .replace("<player>", p.getDisplayName())));
                }
            }
        }else {
            BuildMode.log("&cYou must be in-game to execute this command");
        }
        return true;
    }
}

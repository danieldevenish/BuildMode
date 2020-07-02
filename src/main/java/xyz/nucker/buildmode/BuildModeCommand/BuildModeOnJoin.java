package xyz.nucker.buildmode.BuildModeCommand;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.BuildMode;
import xyz.nucker.buildmode.ModeManager;

public class BuildModeOnJoin implements Listener {

    Plugin plugin = BuildMode.getPlugin(BuildMode.class);

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        if(p.hasPermission("buildmode.on-join")) {
        if(plugin.getConfig().getString("buildmode-on-join-setting").equalsIgnoreCase("ENABLED")) {
            if(ModeManager.buildModePlayers.contains(p.getUniqueId().toString())) {
                ModeManager.buildModePlayers.remove(p.getUniqueId().toString());
            }
            p.sendMessage(BuildMode.msg(plugin.getConfig().getString("buildmode-on-join-message")
            .replace("<player>", p.getDisplayName())));
        }else if(plugin.getConfig().getString("buildmode-on-join-setting").equalsIgnoreCase("DISABLED")) {
        if(!ModeManager.buildModePlayers.contains(p.getUniqueId().toString())) {
            ModeManager.buildModePlayers.add(p.getUniqueId().toString());
        }
        p.sendMessage(BuildMode.msg(plugin.getConfig().getString("no-buildmode-on-join-message")
        .replace("<player>", p.getDisplayName())));
        }else if(plugin.getConfig().getString("buildmode-on-join-setting").equalsIgnoreCase("NONE")) {
            if (ModeManager.buildModePlayers.contains(p.getUniqueId().toString())) {
                p.sendMessage(BuildMode.msg(plugin.getConfig().getString("buildmode-on-join-message")
                        .replace("<player>", p.getDisplayName())));
            } else {
                p.sendMessage(BuildMode.msg(plugin.getConfig().getString("no-buildmode-on-join-message")
                        .replace("<player>", p.getDisplayName())));
            }
        }
        }
    }
}

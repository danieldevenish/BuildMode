package xyz.nucker.buildmode.buildmode.BuildModeCommand;

import com.sun.org.apache.xpath.internal.operations.Mod;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.buildmode.BuildMode;
import xyz.nucker.buildmode.buildmode.ModeManager;

import static xyz.nucker.buildmode.buildmode.BuildMode.log;
import static xyz.nucker.buildmode.buildmode.BuildMode.msg;

public class BuildModeOnJoin implements Listener {

    Plugin plugin = BuildMode.getPlugin(BuildMode.class);

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        if(plugin.getConfig().getBoolean("buildmode-on-join", true)) {
            if(e.getPlayer().hasPermission("buildmode-on-join")) {
                e.getPlayer().sendMessage(msg(plugin.getConfig().getString("buildmode-on-join-message")));
                ModeManager.buildModePlayers.remove(e.getPlayer().getUniqueId());
            }
        }else {
            if (e.getPlayer().hasPermission("buildmode-on-join")) {
                ModeManager.buildModePlayers.add(e.getPlayer().getUniqueId());
                e.getPlayer().sendMessage(msg(plugin.getConfig().getString("no-buildmode-on-join-message")));
            }
        }
    }
}

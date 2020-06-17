package xyz.nucker.buildmode.buildmode.OfflinePlayerProfiles;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.buildmode.BuildMode;
import xyz.nucker.buildmode.buildmode.ModeManager;

import static xyz.nucker.buildmode.buildmode.BuildMode.log;
import static xyz.nucker.buildmode.buildmode.BuildMode.msg;

public class JoinEvent implements Listener {

    Plugin plugin = BuildMode.getPlugin(BuildMode.class);

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        if(plugin.getConfig().getBoolean("buildmode-on-join", true)) {
            e.getPlayer().sendMessage(msg("buildmode-on-join-message"));
            log("thingy");
        }else {
            ModeManager.buildModePlayers.remove(e.getPlayer().getUniqueId().toString());
            e.getPlayer().sendMessage(msg(plugin.getConfig().getString("no-buildmode-on-join-message")));
        }
    }
}

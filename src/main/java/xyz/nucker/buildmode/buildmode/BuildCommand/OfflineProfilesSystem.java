package xyz.nucker.buildmode.buildmode.BuildCommand;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.buildmode.BuildMode;
import xyz.nucker.buildmode.buildmode.Data.Arraylists;

public class OfflineProfilesSystem implements Listener {
private Plugin plugin = BuildMode.getPlugin(BuildMode.class);


    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent e) {
        Player n = e.getPlayer();
        if (plugin.getConfig().getBoolean("buildmode-on-join", false) && (plugin.getConfig().getBoolean("disable-build-on-join", false))) {
            if (Arraylists.BuildModePlayers.contains(n)) {
                Arraylists.offlinePlayers.add(n);
            } else {

            }
        }else{

        }

    }

}

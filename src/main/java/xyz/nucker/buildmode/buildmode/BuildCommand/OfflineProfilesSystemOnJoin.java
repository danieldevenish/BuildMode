package xyz.nucker.buildmode.buildmode.BuildCommand;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import xyz.nucker.buildmode.buildmode.Data.Arraylists;

public class OfflineProfilesSystemOnJoin implements Listener {


    @EventHandler

    public void onPlayerJoin(PlayerJoinEvent e) {
        Player n = e.getPlayer();

        if(Arraylists.offlinePlayers.contains(n)) {
            Arraylists.BuildModePlayers.add(n);
            Arraylists.offlinePlayers.remove(n);
        }else{

        }
    }



}

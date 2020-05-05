package xyz.nucker.buildmode.buildmode.LicenseSystem;

import org.bukkit.ChatColor;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class DeveloperJoinSystem implements Listener {


    public void onPlayerJoin(PlayerJoinEvent e) {
        if(e.getPlayer().equals("Nucker_")) {
            e.getPlayer().sendMessage(ChatColor.BOLD+"This server uses BuildMode");
        }
    }


}

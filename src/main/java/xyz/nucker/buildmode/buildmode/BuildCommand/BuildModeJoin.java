package xyz.nucker.buildmode.buildmode.BuildCommand;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.buildmode.BuildMode;
import xyz.nucker.buildmode.buildmode.Data.Arraylists;

public class BuildModeJoin implements Listener {

    private final Plugin plugin = BuildMode.getPlugin(BuildMode.class);

    @EventHandler
    public void onJoin(final PlayerJoinEvent e) {

        this.plugin.getConfig();
        this.plugin.saveDefaultConfig();

        final Player n = e.getPlayer();

        if (this.plugin.getConfig().getBoolean("buildmode-on-join", true)) {
            Arraylists.BuildModePlayers.remove(n);
            n.sendMessage(ChatColor.translateAlternateColorCodes('&', this.plugin.getConfig().getString("buildmode-on-join-message")));
        } else {
            Arraylists.BuildModePlayers.add(n);
        }
    }
}

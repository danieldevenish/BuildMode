package xyz.nucker.buildmode.BuildModeCommand;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.BuildMode;
import xyz.nucker.buildmode.ModeManager;

import static xyz.nucker.buildmode.BuildMode.msg;

public class BuildModePlace implements Listener {

    Plugin plugin = BuildMode.getPlugin(BuildMode.class);

    @EventHandler
    public void onPlace(BlockPlaceEvent e){
        Player p = (Player) e.getPlayer();
        if(ModeManager.buildModePlayers.contains(p.getUniqueId().toString())) {
            if (p.hasPermission("buildmode.use")) {
                e.setCancelled(true);
                p.sendMessage(msg(plugin.getConfig().getString("buildmode-message")));
            }
        }
    }
}

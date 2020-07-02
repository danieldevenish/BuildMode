package xyz.nucker.buildmode.BuildModeCommand;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.BuildMode;
import xyz.nucker.buildmode.ModeManager;

public class BuildModeBreak implements Listener {

    Plugin plugin = BuildMode.getPlugin(BuildMode.class);

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        Player p = (Player) e.getPlayer();
        if(ModeManager.buildModePlayers.contains(p.getUniqueId().toString())) {
            if (p.hasPermission("buildmode.use")) {
                e.setCancelled(true);
                p.sendMessage(BuildMode.msg(plugin.getConfig().getString("buildmode-message")));
            }
        }
    }
}

package xyz.nucker.buildmode.buildmode.BuildModeCommand;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.buildmode.BuildMode;
import xyz.nucker.buildmode.buildmode.ModeManager;

import static xyz.nucker.buildmode.buildmode.BuildMode.msg;

public class BuildModeBreak implements Listener {

    Plugin plugin = BuildMode.getPlugin(BuildMode.class);

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        Player p = (Player) e.getPlayer();
        if(ModeManager.buildModePlayers.contains(p.getUniqueId().toString())) {
            e.setCancelled(true);
            p.sendMessage(msg(plugin.getConfig().getString("buildmode-message")));
        }
    }

}

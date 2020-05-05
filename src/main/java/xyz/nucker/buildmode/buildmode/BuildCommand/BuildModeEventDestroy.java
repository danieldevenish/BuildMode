package xyz.nucker.buildmode.buildmode.BuildCommand;


import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.buildmode.BuildMode;
import xyz.nucker.buildmode.buildmode.Data.Arraylists;

public class BuildModeEventDestroy implements Listener {
    private Plugin plugin = BuildMode.getPlugin(BuildMode.class);

    @EventHandler
    public void onDestroyBlock(BlockBreakEvent e) {

        plugin.getConfig();
        plugin.saveDefaultConfig();


        Player n = e.getPlayer();
        if(Arraylists.BuildModePlayers.contains(n)) {
            e.setCancelled(true);
            n.sendMessage(ChatColor.translateAlternateColorCodes('&', "&cBuild Mode is not on."));
        }else{
            e.setCancelled(false);

        }




    }


}

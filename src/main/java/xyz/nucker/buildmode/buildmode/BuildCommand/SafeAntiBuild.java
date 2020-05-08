package xyz.nucker.buildmode.buildmode.BuildCommand;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.plugin.Plugin;
import xyz.nucker.buildmode.buildmode.BuildMode;

public class SafeAntiBuild implements Listener {

    private final Plugin plugin = BuildMode.getPlugin(BuildMode.class);

    @EventHandler
    public void onPlaceBlock(final BlockPlaceEvent e) {
        final Player n = e.getPlayer();
        n.teleport(n.getLocation());
        //}


    }


}

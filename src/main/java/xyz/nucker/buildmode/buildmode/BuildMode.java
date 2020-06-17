package xyz.nucker.buildmode.buildmode;

import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;
import xyz.nucker.buildmode.buildmode.BuildModeCommand.BuildModeBreak;
import xyz.nucker.buildmode.buildmode.BuildModeCommand.BuildModeCommand;
import xyz.nucker.buildmode.buildmode.BuildModeCommand.BuildModePlace;

public final class BuildMode extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        getConfig().options().copyDefaults(true);
        saveDefaultConfig();
        getCommand("build").setExecutor(new BuildModeCommand());
        getServer().getPluginManager().registerEvents(new BuildModePlace(), this);
        getServer().getPluginManager().registerEvents(new BuildModeBreak(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
    public static String msg (String string){
        return ChatColor.translateAlternateColorCodes('&', string);
    }
}

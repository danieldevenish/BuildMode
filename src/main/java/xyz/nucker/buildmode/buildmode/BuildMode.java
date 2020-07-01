package xyz.nucker.buildmode.buildmode;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;
import xyz.nucker.buildmode.buildmode.BuildModeCommand.BuildModeBreak;
import xyz.nucker.buildmode.buildmode.BuildModeCommand.BuildModeCommand;
import xyz.nucker.buildmode.buildmode.BuildModeCommand.BuildModePlace;
import xyz.nucker.buildmode.buildmode.OfflinePlayerProfiles.JoinEvent;

import java.util.logging.Logger;

public final class BuildMode extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        getConfig().options().copyDefaults(true);
        saveDefaultConfig();
        getCommand("build").setExecutor(new BuildModeCommand());
        getServer().getPluginManager().registerEvents(new BuildModePlace(), this);
        getServer().getPluginManager().registerEvents(new BuildModeBreak(), this);
        getServer().getPluginManager().registerEvents(new JoinEvent(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
    public static String msg (String string){
        return ChatColor.translateAlternateColorCodes('&', string);
    }
    public static void log(String string) {
        Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('7', string));
    }
}

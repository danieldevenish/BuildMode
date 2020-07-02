package xyz.nucker.buildmode;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;
import xyz.nucker.buildmode.BuildModeCommand.BuildModePlace;
import xyz.nucker.buildmode.BuildModeCommand.BuildModeBreak;
import xyz.nucker.buildmode.BuildModeCommand.BuildModeCommand;
import xyz.nucker.buildmode.BuildModeCommand.BuildModeOnJoin;

public final class BuildMode extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        log("&aPlugin enabling");
        getConfig().options().copyDefaults(true);
        saveDefaultConfig();
        log("&aGenerated config");
        getCommand("build").setExecutor(new BuildModeCommand());
        log("&aRegistered commands");
        getServer().getPluginManager().registerEvents(new BuildModePlace(), this);
        getServer().getPluginManager().registerEvents(new BuildModeBreak(), this);
        getServer().getPluginManager().registerEvents(new BuildModeOnJoin(), this);
        log("&aRegistered events");
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        log("&cPlugin disabling");
    }
    public static String msg (String string){
        return ChatColor.translateAlternateColorCodes('&', string);
    }
    public static void log(String string) {
        Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes('&', string));
    }
}

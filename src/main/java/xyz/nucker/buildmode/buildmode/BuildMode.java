package xyz.nucker.buildmode.buildmode;

import org.bukkit.plugin.java.JavaPlugin;
import xyz.nucker.buildmode.buildmode.BuildCommand.BuildModeCommand;
import xyz.nucker.buildmode.buildmode.BuildCommand.BuildModeEvent;
import xyz.nucker.buildmode.buildmode.BuildCommand.BuildModeEventDestroy;
import xyz.nucker.buildmode.buildmode.BuildCommand.BuildModeJoin;

public final class BuildMode extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        getConfig().options().copyDefaults(true);
        saveDefaultConfig();
        getCommand("build").setExecutor(new BuildModeCommand());
        getServer().getPluginManager().registerEvents(new BuildModeEvent(), this);
        getServer().getPluginManager().registerEvents(new BuildModeJoin(), this);
        getServer().getPluginManager().registerEvents(new BuildModeEventDestroy(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

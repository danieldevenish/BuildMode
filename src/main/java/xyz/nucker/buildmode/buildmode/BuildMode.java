package xyz.nucker.buildmode.buildmode;

import org.bukkit.plugin.java.JavaPlugin;
import xyz.nucker.buildmode.buildmode.BuildCommand.BuildModeCommand;
import xyz.nucker.buildmode.buildmode.BuildCommand.BuildModeEvent;
import xyz.nucker.buildmode.buildmode.BuildCommand.BuildModeEventDestroy;
import xyz.nucker.buildmode.buildmode.BuildCommand.BuildModeJoin;
import xyz.nucker.buildmode.buildmode.LicenseSystem.DeveloperJoinSystem;
import xyz.nucker.buildmode.buildmode.OtherCommands.CoreCommand;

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
        getServer().getPluginManager().registerEvents(new DeveloperJoinSystem(), this);
        getCommand("buildmodeplugin").setExecutor(new CoreCommand());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

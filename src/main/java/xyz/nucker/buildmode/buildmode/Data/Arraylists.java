package xyz.nucker.buildmode.buildmode.Data;

import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.ArrayList;

public class Arraylists implements CommandExecutor {
    public static ArrayList<Player> BuildModePlayers = new ArrayList<>();
    public static ArrayList<OfflinePlayer> offlinePlayers = new ArrayList<>();

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {


        return true;
    }
}

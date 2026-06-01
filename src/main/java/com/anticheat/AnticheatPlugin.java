package com.anticheat;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.Bukkit;

public class AnticheatPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("========================================");
        getLogger().info("Anticheat Plugin enabled!");
        getLogger().info("Version: " + getDescription().getVersion());
        getLogger().info("API Version: " + getDescription().getAPIVersion());
        getLogger().info("Features: Anti-ESP, Movement Detection");
        getLogger().info("========================================");
        
        // Register commands
        getCommand("anticheat").setExecutor(new AnticheatCommand(this));
        
        // Register event listeners
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        getServer().getPluginManager().registerEvents(new AntiESPListener(this), this);
        
        getLogger().info("All anticheat systems loaded!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Anticheat Plugin disabled!");
    }
}
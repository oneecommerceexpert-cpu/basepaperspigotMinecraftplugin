package com.example.myplugin;

import org.bukkit.plugin.java.JavaPlugin;

public class MyPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        // This tells the server to watch our event listener class
        getServer().getPluginManager().registerEvents(new BlockBreakListener(), this);
        
        getLogger().info("MyFirstPlugin has been successfully enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("MyFirstPlugin has been disabled.");
    }
}
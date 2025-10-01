package com.example.nobreaking;

import org.bukkit.plugin.java.JavaPlugin;

public class ToolGuardPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("NoBreakingUntilMaking enabled!");
        getServer().getPluginManager().registerEvents(new ToolGuardListener(), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("NoBreakingUntilMaking disabled!");
    }
}
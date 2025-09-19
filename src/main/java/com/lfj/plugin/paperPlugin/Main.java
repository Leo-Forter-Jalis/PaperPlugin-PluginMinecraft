package com.lfj.plugin.paperPlugin;

import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.PluginManager;

import com.lfj.plugin.paperPlugin.event.DeathMessage;

public final class Main extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        PluginManager pluginManager = Bukkit.getPluginManager();
        pluginManager.registerEvents((Listener) new DeathMessage(), (Plugin) this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

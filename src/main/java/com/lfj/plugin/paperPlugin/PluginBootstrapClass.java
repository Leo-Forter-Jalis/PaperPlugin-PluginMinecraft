package com.lfj.plugin.paperPlugin;

import io.papermc.paper.plugin.bootstrap.PluginProviderContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import org.bukkit.plugin.java.JavaPlugin;

public class PluginBootstrapClass implements PluginBootstrap {
    @Override
    public void bootstrap(BootstrapContext context){

    }
    @Override
    public JavaPlugin createPlugin(PluginProviderContext context){
        return new Main();
    }
}

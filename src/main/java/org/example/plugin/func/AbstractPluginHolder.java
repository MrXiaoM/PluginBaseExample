package org.example.plugin.func;

import org.example.plugin.ExamplePlugin;

public class AbstractPluginHolder extends top.mrxiaom.pluginbase.func.AbstractPluginHolder<ExamplePlugin> {
    public AbstractPluginHolder(ExamplePlugin plugin) {
        super(plugin);
    }
    public AbstractPluginHolder(ExamplePlugin plugin, boolean register) {
        super(plugin, register);
    }
}

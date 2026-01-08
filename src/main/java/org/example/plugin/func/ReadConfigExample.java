package org.example.plugin.func;

import org.bukkit.configuration.MemoryConfiguration;
import org.example.plugin.ExamplePlugin;
import top.mrxiaom.pluginbase.func.AutoRegister;

/**
 * 读取插件通用本地配置文件 config.yml 的示例
 */
@AutoRegister
public class ReadConfigExample extends AbstractModule {
    String foo;
    public ReadConfigExample(ExamplePlugin plugin) {
        super(plugin);
    }

    /**
     * 任何模块都可以重载 reloadConfig 方法，在插件重载时读取本地的配置文件 config.yml
     */
    @Override
    public void reloadConfig(MemoryConfiguration config) {
        // 从 config.yml 中读取 foo 的值，如果目标值无效或不存在，则使用默认值 "bar"
        this.foo = config.getString("foo", "bar");
        // 关于完整的 Bukkit 配置接口使用示例，详见 ReadOtherConfigExample
    }

    /**
     * 在一般情况下，AbstractModule 的实现在被实例化后，将会被注册到生命周期中，可以使用 instanceOf(类) 获取生命周期中的实例。
     * <p>
     * 当前类存在 AutoRegister 注解，插件启用时会自动扫描主类包下的所有类，有这个注解就会自动进行实例化。
     */
    public static ReadConfigExample inst() {
        return instanceOf(ReadConfigExample.class);
    }
}

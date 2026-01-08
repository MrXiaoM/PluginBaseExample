package org.example.plugin.func;

import org.example.plugin.ExamplePlugin;
import top.mrxiaom.pluginbase.func.AutoRegister;

/**
 * 与日志打印相关的示例
 */
@AutoRegister
public class LogExample extends AbstractModule {
    public LogExample(ExamplePlugin plugin) {
        super(plugin);

        info("快捷打印信息 (白色)");
        warn("快捷打印警告 (黄色)");
        plugin.info("打印信息 (白色)");
        plugin.warn("打印警告 (黄色)");
        plugin.error("打印错误 (红色)");

        warn("打印警告，并带有异常信息", new Exception());
        // 仅打印异常
        warn(new Exception());
        // plugin.error() 也可以带上异常，但不能仅打印异常
        plugin.error("打印错误，并带有异常信息", new Exception());
    }
}

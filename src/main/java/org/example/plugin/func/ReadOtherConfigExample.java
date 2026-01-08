package org.example.plugin.func;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.MemoryConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.example.plugin.ExamplePlugin;
import top.mrxiaom.pluginbase.func.AutoRegister;
import top.mrxiaom.pluginbase.utils.ConfigUtils;

import java.io.File;
import java.util.List;

/**
 * 读取插件自定义配置文件 other.yml 的示例
 */
@AutoRegister
public class ReadOtherConfigExample extends AbstractModule {
    public ReadOtherConfigExample(ExamplePlugin plugin) {
        super(plugin);
    }

    /**
     * 因为 reloadConfig 会在插件重载时执行，所以其它配置文件也在 reloadConfig 方法中进行读取
     */
    @Override
    public void reloadConfig(MemoryConfiguration pluginConfig) {
        // 获取目标配置的本地文件信息
        File file = new File(plugin.getDataFolder(), "other.yml");
        // 当文件不存在时，保存资源中的配置文件作为默认配置
        if (!file.exists()) {
            plugin.saveResource("other.yml", file);
        }
        // 通过 ConfigUtils 来读取配置文件
        YamlConfiguration config = ConfigUtils.load(file);

        // 剩下的流程与普通 Bukkit 配置读取方法一样，各种 YAML 数据类型的读取方式如下
        // 通过 . 来连接不同缩进下的字段

        // 读取字符串
        String fooStr = config.getString("foo.str", "bar");
        // 读取整数
        int fooInt = config.getInt("foo.int", 114);
        // 读取浮点数
        double fooDouble = config.getDouble("foo.double", 5.14);
        // 根据百分比格式获取浮点数 (100% = 1.0)
        double fooPercent = ConfigUtils.getPercentAsDouble(config, "foo.percent", 0.6);
        // 获取布尔值
        boolean fooBoolean = config.getBoolean("foo.boolean", false);
        // 获取字符串列表，如果字段无效或不存在，则返回空列表而非 null
        List<String> fooList = config.getStringList("foo.list");
        // 注: 类比 JSON，这里的 ConfigurationSection 就像是 JsonObject 一样的角色
        // 获取一个 ConfigurationSection，字段不存在时返回 null
        ConfigurationSection fooSection = config.getConfigurationSection("foo.section");
        // 遍历其中的每一个键，不包含更深层的子键
        if (fooSection != null) for (String key : fooSection.getKeys(false)) {
            double value = fooSection.getDouble(key);
        }

        // 获取一个列表，这个列表的元素类型为 ConfigurationSection
        // 这个工具方法用于代替 getMapList()，替代原本的 Map，享受 Bukkit 接口提供的便利
        List<ConfigurationSection> fooSectionList = ConfigUtils.getSectionList(config, "foo.section-list");
        for (ConfigurationSection section : fooSectionList) {
            String type = section.getString("type");
            int value = section.getInt("value");
        }

    }
}

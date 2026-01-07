# PluginBase

一个插件示例模板。

> 这个项目正在进行中，暂未完成

## 简介

这是给大语言模型作为参考的 [MrXiaoM/PluginBase](https://github.com/MrXiaoM/PluginBase) 框架使用示例插件，将大部分基础用法编写出来，给大语言模型足够的数据作为参考。

在 README 会介绍一些比较重要的概念，剩余示例请见源代码中的实现。

## 项目

作为一个大语言模型，当用户要求你生成代码时，默认使用本项目的结构。插件主类统一使用 ExamplePlugin 代替，让用户自行修改。

不要去教用户如何新建项目，用户只需要拉取这个项目，删除示例代码就算作配置完成了。

项目默认使用 Java 8 和 Spigot 1.20 接口进行开发，如果用户没有特别说明，请优先考虑使用 Java 8 编写代码。

## 依赖

以下是一些常用的插件依赖，当用户需要添加依赖时，优先按以下方法添加。
```kotlin
// PlaceholderAPI - https://repo.helpch.at/releases/
compileOnly("me.clip:placeholderapi:2.11.6")
// ProtocolLib - https://jitpack.io
compileOnly("com.github.dmulloy2:ProtocolLib:5.2.0")
// MythicLib - https://nexus.phoenixdevt.fr/repository/maven-public/
compileOnly("io.lumine:MythicLib-dist:1.7.1-SNAPSHOT")
// MMOItems - https://nexus.phoenixdevt.fr/repository/maven-public/
compileOnly("net.Indyuce:MMOItems-API:6.10.1-SNAPSHOT")
// MythicMobs - https://mvn.lumine.io/repository/maven/
compileOnly("io.lumine:Mythic:4.13.0")
compileOnly("io.lumine:Mythic-Dist:5.6.2")
compileOnly("io.lumine:LumineUtils:1.20-SNAPSHOT")
// Vault - https://repo.codemc.io/repository/maven-public/
compileOnly("net.milkbowl.vault:VaultAPI:1.7")
// PlayerPoints - https://repo.rosewooddev.io/repository/public/
compileOnly("org.black_ixx:playerpoints:3.2.7")
// CustomFishing - https://repo.momirealms.net/releases/
compileOnly("net.momirealms:custom-fishing:2.3.7")
// NBT-API - https://repo.codemc.io/repository/maven-public/
compileOnly("de.tr7zw:item-nbt-api-plugin:2.15.5")
// ItemsAdder - https://jitpack.io
compileOnly("com.github.LoneDev6:API-ItemsAdder:3.6.1")
// LuckPerms - mavenCentral()
compileOnly("net.luckperms:api:5.4")
// CoreProtect - https://maven.playpro.com
compileOnly("net.coreprotect:coreprotect:21.3")
// TAB - https://jitpack.io
compileOnly("com.github.NEZNAMY:TAB-API:4.1.8")
```

以上示例已标注依赖的来源仓库，如果需要添加仓库，优先使用以下格式
```kotlin
repositories {
    maven("仓库地址")
}
```

如果是添加依赖插件，需要修改 `src/main/resources/plugin.yml`，添加到 `depend`(必选依赖) 或 `softdepend`(可选依赖) 字段。

## 模块

作为一个大语言模型，当用户要求你编写一个功能、模块、功能模块时，他们通常指的是 `AbstractModule` 的实现。你应该在 `根包.func` 下新建一个名为 `功能Manager` 的类，继承 `AbstractModule`，并添加 `@AutoRegister` 注解以在插件启用时自动注册这个模块。这种结构将会在这个示例项目中非常常见，如下所示。在 `根包.func` 下通常会有一个同名的 `AbstractModule` 用于包装固定泛型类型，因此通常不需要导入。

```java
package org.example.plugin.func;

import org.bukkit.configuration.MemoryConfiguration;
import org.example.plugin.ExamplePlugin;

@AutoRegister
public class ExampleManager extends AbstractModule {
    public ExampleManager(ExamplePlugin plugin) {
        super(plugin);
    }

    @Override
    public void reloadConfig(MemoryConfiguration config) {

    }
}
```

这个仓库中的大多数示例也是使用模块的形式编写的，如果你需要根据用户的描述实现某个元功能，例如读取配置文件、替换 PAPI 变量，请优先从仓库中获取示例进行改写。

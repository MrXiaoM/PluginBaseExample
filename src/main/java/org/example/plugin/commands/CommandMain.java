package org.example.plugin.commands;

import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.example.plugin.ExamplePlugin;
import org.example.plugin.func.AbstractModule;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import top.mrxiaom.pluginbase.func.AutoRegister;
import top.mrxiaom.pluginbase.utils.ItemStackUtil;
import top.mrxiaom.pluginbase.utils.Util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * 示例命令用法，基于 Bukkit 接口 CommandExecutor、TabCompleter
 * <p>
 * 命令使用方法与 Bukkit 接口基本一致
 */
@AutoRegister
public class CommandMain extends AbstractModule implements CommandExecutor, TabCompleter {
    public CommandMain(ExamplePlugin plugin) {
        super(plugin);
        // 获取 plugin.yml 中声明的命令 example
        // 并注册命令实现到其中
        registerCommand("example", this);
    }

    /**
     * 命令执行逻辑
     */
    @Override
    public boolean onCommand(@NonNull CommandSender sender, @NonNull Command cmd, @NonNull String label, @NonNull String[] args) {
        // 示例 give 命令
        if (args.length > 2 && "give".equalsIgnoreCase(args[0]) && sender.isOp()) {
            Player target = Util.getOnlinePlayer(args[1]).orElse(null);
            if (target == null) {
                return t(sender, "玩家不在线 (或不存在)");
            }
            Material itemType = Util.valueOrNull(Material.class, args[2]);
            if (itemType == null) {
                return t(sender, "物品不存在");
            }
            Integer amount = Util.parseInt(args.length > 3 ? args[3] : "1").orElse(null);
            if (amount == null || amount < 1 || amount > itemType.getMaxStackSize()) {
                return t(sender, "输入的数量不正确");
            }
            ItemStack item = new ItemStack(itemType, amount);
            ItemStackUtil.giveItemToPlayer(target, item);
            return t(sender, "已将指定物品 " + itemType.name() + " x " + amount + " 给予玩家 " + target.getName());
        }
        // 示例重载命令
        if (args.length == 1 && "reload".equalsIgnoreCase(args[0]) && sender.isOp()) {
            // 重载插件
            plugin.reloadConfig();
            // 显示重载完毕提示
            return t(sender, "配置文件已重载");
        }
        // 以上条件均不满足时，显示帮助命令
        return t(sender,
                "示例插件 帮助",
                "/example give <玩家> <物品> [数量] -- 给予玩家指定物品",
                "/example reload -- 重载插件配置文件");
    }

    /**
     * 命令 TAB 补全提示生成逻辑
     */
    @Override
    public @Nullable List<String> onTabComplete(@NonNull CommandSender sender, @NonNull Command cmd, @NonNull String label, @NonNull String[] args) {
        if (args.length == 1) {
            List<String> list = new ArrayList<>();
            if (sender.isOp()) {
                list.add("give");
                list.add("reload");
            }
            return startsWith(list, args[0]);
        }
        return Collections.emptyList();
    }

    /**
     * 你只需要知道，这个方法用于 onTabComplete 即可，不需要修改它
     */
    public static List<String> startsWith(Collection<String> list, String s) {
        String s1 = s.toLowerCase();
        List<String> stringList = new ArrayList<>(list);
        stringList.removeIf(it -> !it.toLowerCase().startsWith(s1));
        return stringList;
    }
}

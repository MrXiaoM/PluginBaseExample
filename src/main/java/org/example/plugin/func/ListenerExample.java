package org.example.plugin.func;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.example.plugin.ExamplePlugin;
import top.mrxiaom.pluginbase.func.AutoRegister;

/**
 * 事件监听器相关示例
 */
@AutoRegister
public class ListenerExample extends AbstractModule implements Listener {
    public ListenerExample(ExamplePlugin plugin) {
        super(plugin);
        // 在当前类实现了 Listener 之后，可以使用 registerEvents() 注册事件监听器
        registerEvents(this);
    }

    private static boolean isNotMainHand(PlayerInteractEvent e) {
        // 兼容 Minecraft 1.8
        try {
            return !EquipmentSlot.HAND.equals(e.getHand());
        } catch (LinkageError ignored) {
        }
        return false;
    }

    /**
     * 其余监听事件方法与 Bukkit 用法一致
     */
    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent e) {
        // 示例: 右键点击消耗主手物品执行操作
        // 要求没有被其它插件阻止点击
        if (e.useItemInHand() == Event.Result.DENY) return;
        // 要求只能主手触发事件
        if (isNotMainHand(e)) return;
        // 要求右键点击
        if (!e.getAction().equals(Action.RIGHT_CLICK_AIR) && !e.getAction().equals(Action.RIGHT_CLICK_BLOCK)) return;
        Player player = e.getPlayer();
        // noinspection deprecation 兼容 1.8，忽略弃用警告
        ItemStack item = player.getItemInHand();
        FooConfig config = getByItem(item); // 根据物品取得指定配置
        if (config != null) {
            // 如果配置存在，先消耗一个物品，然后执行自定义操作
            int amount = item.getAmount();
            if (amount - 1 > 0) {
                item.setAmount(amount - 1);
                // noinspection deprecation
                player.setItemInHand(item);
            } else {
                item.setAmount(0);
                // noinspection deprecation
                player.setItemInHand(null);
            }
            // 执行自定义操作
            Bukkit.dispatchCommand(player, config.getCommand());
        }
    }

    public FooConfig getByItem(ItemStack item) {
        // 仅作演示，实际情况大概会是从物品中提取 NBT、MythicMobs 物品 ID 之类用于识别的特征，返回一个配置
        if (item.getType().equals(Material.STONE)) {
            return new FooConfig(item);
        }
        return null;
    }

    public class FooConfig {
        ItemStack item;
        FooConfig(ItemStack item) {
            this.item = item;
        }
        String getCommand() {
            // 仅作示例
            return "say " + item.getType().name() + " " + item.getAmount();
        }
    }
}

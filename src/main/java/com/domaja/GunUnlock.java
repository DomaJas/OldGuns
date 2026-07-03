package com.domaja;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.inventory.ItemStack;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class GunUnlock implements Listener {

    private final oldguns plugin;
    private final Set<UUID> unlockedPlayers = new HashSet<>();
    private final Set<UUID> unlockedPlayers2 = new HashSet<>();

    public GunUnlock(oldguns plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onItemHeld(PlayerItemHeldEvent event) {
        Player player = event.getPlayer();
        ItemStack newItem = player.getInventory().getItem(event.getNewSlot());
        checkAndUnlock(player, newItem);
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) return;
        Player player = (Player) event.getWhoClicked();
        checkAndUnlock(player, event.getCurrentItem());
    }

    private void checkAndUnlock(Player player, ItemStack item) {
        if (item == null || !item.hasItemMeta()) return;

        if (item.getType() == Material.IRON_HORSE_ARMOR && item.hasItemMeta() && item.getItemMeta().hasItemModel() && item.getItemMeta().getCustomModelData() == 52525252) {
            if (!unlockedPlayers.contains(player.getUniqueId())) {
                unlockedPlayers.add(player.getUniqueId());
                player.discoverRecipe(new NamespacedKey(plugin, "old_gun"));
                player.sendMessage(ChatColor.GREEN + "Вы разблокировали рецепт пистолета!");
            }
        }

        if (item.getType() == Material.IRON_HORSE_ARMOR && item.hasItemMeta() && item.getItemMeta().hasItemModel() && item.getItemMeta().getCustomModelData() == 1421124) {
            if (!unlockedPlayers2.contains(player.getUniqueId())) {
                unlockedPlayers2.add(player.getUniqueId());
                player.discoverRecipe(new NamespacedKey(plugin, "old_gun_fast"));
                player.sendMessage(ChatColor.GREEN + "Вы разблокировали рецепт быстрого пистолета!");
            }
        }
    }
}


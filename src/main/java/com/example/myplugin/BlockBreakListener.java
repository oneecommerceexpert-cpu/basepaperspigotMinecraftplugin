package com.example.myplugin;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;

public class BlockBreakListener implements Listener {

    // Event 1: When a player joins the server
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        
        // Send a colored greeting message (§a makes it green)
        player.sendMessage("§aWelcome to the server, " + player.getName() + "! Here is a starter tool.");
        
        // Give them a Stone Pickaxe
        player.getInventory().addItem(new ItemStack(Material.STONE_PICKAXE, 1));
    }

    // Event 2: When a player breaks a block
    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        
        // Check if they broke Diamond Ore or Deepslate Diamond Ore
        if (event.getBlock().getType() == Material.DIAMOND_ORE || event.getBlock().getType() == Material.DEEPSLATE_DIAMOND_ORE) {
            
            // Send a golden notification (§6 is gold, §l is bold, §e is yellow)
            player.sendMessage("§6§lLUCKY! §eYou mined diamond ore! Have a bonus Golden Apple.");
            
            // Put a golden apple straight into their inventory
            player.getInventory().addItem(new ItemStack(Material.GOLDEN_APPLE, 1));
        }
    }
}
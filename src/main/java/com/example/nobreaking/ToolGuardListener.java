package com.example.nobreaking;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemStack;

public class ToolGuardListener implements Listener {

    private static boolean isTool(ItemStack stack) {
        if (stack == null)
            return false;
        Material m = stack.getType();
        if (m.isAir())
            return false;
        String n = m.name();
        // Covers all wood/stone/iron/diamond/netherite, modded variants still match
        // suffix
        return n.endsWith("_PICKAXE") ||
                n.endsWith("_SHOVEL") ||
                n.endsWith("_AXE") ||
                n.endsWith("_HOE") ||
                n.endsWith("_SWORD") || // optional: counts swords as tools (good for cobweb/bamboo)
                m == Material.SHEARS;
    }

    @EventHandler(ignoreCancelled = true)
    public void onBreak(BlockBreakEvent e) {
        Player p = e.getPlayer();

        if (p.getGameMode() == org.bukkit.GameMode.CREATIVE)
            return;
        if (p.hasPermission("nobreaking.bypass"))
            return;

        ItemStack hand = p.getInventory().getItemInMainHand();
        boolean holdsRealTool = isTool(hand);

        // If holding a real tool, let vanilla handle it (speed, drops, etc.)
        if (holdsRealTool)
            return;

        // Otherwise treat like bare hand: block if "hard" (>= grass/sand hardness)
        float h = e.getBlock().getType().getHardness();
        float threshold = Math.min(Material.GRASS_BLOCK.getHardness(), Material.SAND.getHardness());

        if (h >= threshold) {
            e.setCancelled(true);
            p.sendActionBar("§cUse a tool to break harder blocks.");
        }
    }
}
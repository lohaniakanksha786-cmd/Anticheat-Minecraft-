package com.anticheat;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public class AntiESPListener implements Listener {

    private final AnticheatPlugin plugin;
    private static final double VISIBILITY_RANGE = 50.0; // Players can see up to 50 blocks away

    public AntiESPListener(AnticheatPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        
        // Check if player has bypass permission
        if (player.hasPermission("anticheat.bypass")) {
            return;
        }

        // Check for ESP attempts (seeing players through walls)
        checkForESP(player);
    }

    /**
     * Checks if a player is attempting to see other players through walls (ESP)
     */
    private void checkForESP(Player player) {
        Location playerLocation = player.getLocation();
        
        // Get all nearby players
        for (Player target : player.getWorld().getPlayers()) {
            if (target.equals(player) || target.isInvisible()) {
                continue;
            }

            Location targetLocation = target.getLocation();
            double distance = playerLocation.distance(targetLocation);

            // Check if target is beyond visibility range
            if (distance > VISIBILITY_RANGE) {
                continue;
            }

            // Check if player has line of sight to target
            if (!hasLineOfSight(player, target)) {
                // Player cannot see target (blocked by walls)
                // Check if player is looking at target anyway (potential ESP)
                if (isPlayerLookingAtTarget(player, target)) {
                    flagESPViolation(player, target, distance);
                }
            }
        }
    }

    /**
     * Checks if a player has a direct line of sight to another player
     */
    private boolean hasLineOfSight(Player player, Player target) {
        return player.hasLineOfSight(target);
    }

    /**
     * Checks if a player is looking at another player (within crosshair range)
     */
    private boolean isPlayerLookingAtTarget(Player player, Player target) {
        Location playerEyes = player.getEyeLocation();
        Location targetLocation = target.getLocation();
        
        org.bukkit.util.Vector direction = playerEyes.getDirection();
        org.bukkit.util.Vector toTarget = targetLocation.toVector().subtract(playerEyes.toVector());
        
        // Normalize vectors
        direction.normalize();
        toTarget.normalize();
        
        // Check if player is looking within 30 degrees of target
        double angle = direction.angle(toTarget);
        return Math.toDegrees(angle) < 30.0;
    }

    /**
     * Flags an ESP violation and logs it
     */
    private void flagESPViolation(Player player, Player target, double distance) {
        plugin.getLogger().warning("[AntiESP] " + player.getName() + 
                " may be using ESP - looking at " + target.getName() + 
                " through walls (Distance: " + String.format("%.2f", distance) + " blocks)");
        
        // Optional: Teleport player to spawn or kick them
        // player.kickPlayer("§cESP hacking detected!");
        
        // Or just log it for now (can be expanded with commands to ban)
    }
}
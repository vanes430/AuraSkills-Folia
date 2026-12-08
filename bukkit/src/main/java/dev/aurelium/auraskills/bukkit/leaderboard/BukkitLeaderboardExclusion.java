package dev.aurelium.auraskills.bukkit.leaderboard;

import org.bukkit.plugin.Plugin;

import org.bukkit.Bukkit;

import dev.aurelium.auraskills.common.AuraSkillsPlugin;
import dev.aurelium.auraskills.common.leaderboard.LeaderboardExclusion;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.util.concurrent.TimeUnit;

public class BukkitLeaderboardExclusion extends LeaderboardExclusion implements Listener {

    public static final String PERMISSION = "auraskills.leaderboard.exclude";

    public BukkitLeaderboardExclusion(AuraSkillsPlugin plugin) {
        super(plugin);
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Bukkit.getGlobalRegionScheduler().runDelayed((Plugin) plugin, scheduledTask -> ((Runnable) (() -> {
            Player player = event.getPlayer();
            if (player.hasPermission(PERMISSION)) {
                addExcludedPlayer(player.getUniqueId());
            } else {
                removeExcludedPlayer(player.getUniqueId());
            }
        })).run(), Math.max(1L, (TimeUnit.SECONDS).toMillis(1) / 50L));
    }

}

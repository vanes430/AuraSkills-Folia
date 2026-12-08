package dev.aurelium.auraskills.bukkit.hooks;

import org.bukkit.Bukkit;

import dev.aurelium.auraskills.bukkit.AuraSkills;
import dev.aurelium.auraskills.common.hooks.Hook;
import me.filoghost.holographicdisplays.api.HolographicDisplaysAPI;
import me.filoghost.holographicdisplays.api.hologram.Hologram;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.spongepowered.configurate.ConfigurationNode;

import java.util.concurrent.TimeUnit;

public class HolographicDisplaysHook extends HologramsHook {

    private final AuraSkills plugin;

    public HolographicDisplaysHook(AuraSkills plugin, ConfigurationNode config) {
        super(plugin, config);
        this.plugin = plugin;
    }

    @Override
    public void createHologram(Location location, String text, Player player) {
        HolographicDisplaysAPI api = HolographicDisplaysAPI.get(plugin);
        Hologram hologram = api.createHologram(location);
        hologram.getLines().appendText(text);
        deleteHologram(hologram);
    }

    public void deleteHologram(Hologram hd) {
        Bukkit.getRegionScheduler().runDelayed(plugin, hd.getPosition().toLocation(), scheduledTask -> ((Runnable) (hd::delete)).run(), Math.max(1L, (TimeUnit.MILLISECONDS).toMillis(30L * 50L) / 50L));
    }

    @Override
    public Class<? extends Hook> getTypeClass() {
        return HologramsHook.class;
    }

}

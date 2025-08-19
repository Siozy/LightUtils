package siozy.start.lightutils.handlers;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.potion.PotionEffectType;
import siozy.start.lightutils.config.Config;

public class JoinHandler implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();

        if (!player.hasPlayedBefore()) {
            Config.sendMessage(player, "firstJoinMessage", "player-%-" + player);
            player.addPotionEffect(PotionEffectType.NIGHT_VISION.createEffect(1000000, 1));
        } else {
            Config.sendMessage(player, "joinMessage", "player-%-" + player);
            player.addPotionEffect(PotionEffectType.NIGHT_VISION.createEffect(1000000, 1));
        }

    }
}

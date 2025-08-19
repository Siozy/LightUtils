package siozy.start.lightutils.handlers;

import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.novasparkle.lunaspring.API.util.service.managers.ColorManager;
import siozy.start.lightutils.config.Config;

public class InteractHandler implements Listener {

    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        Player player = e.getPlayer();
        Block block = e.getClickedBlock();

        assert block != null;
        ConfigurationSection blocksSection = Config.getSection("interactEvents");
        for (String id : blocksSection.getKeys(false)) {
            ConfigurationSection section = blocksSection.getConfigurationSection(id);
            if (section == null) continue;

            int x = section.getInt("x");
            int y = section.getInt("y");
            int z = section.getInt("z");

            Location location = new Location(block.getLocation().getWorld(), x, y, z);

            if (block.getLocation().equals(location)) {
                for (String action : section.getStringList("actions")) {
                    if (action.startsWith("[msg]")) {
                        player.sendMessage(ColorManager.color(action.replace("[msg] ", "")));
                    }
                    if (action.startsWith("[cmd]")) {
                        Bukkit.dispatchCommand(
                                Bukkit.getConsoleSender(),
                                action.replace("[cmd] ", "").replace("[player]", player.getName())
                        );
                    }
                    if (action.startsWith("[broadcast]")) {
                        for (Player target : Bukkit.getOnlinePlayers()) {
                            target.sendMessage(ColorManager.color(action.replace("[broadcast] ", "")));
                        }
                    }
                    if (action.startsWith("[jsonMessage]")) {
                        String[] parts = action.replace("[jsonMessage] ", "").split(" -> ");
                        if (parts.length == 2) {
                            String text = parts[0];
                            String url = parts[1];

                            TextComponent msg = new TextComponent(text);
                            msg.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, url));
                            msg.setHoverEvent(new HoverEvent(
                                    HoverEvent.Action.SHOW_TEXT,
                                    new ComponentBuilder(ColorManager.color("&aНу жее..")).create()
                            ));
                            player.spigot().sendMessage(msg);
                        }
                    }
                }
            }
        }
    }
}

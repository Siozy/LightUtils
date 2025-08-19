package siozy.start.lightutils.config;

import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.novasparkle.lunaspring.API.configuration.IConfig;
import siozy.start.lightutils.LightUtils;

import java.util.List;

public class Config {
    private static IConfig config;

    public static void init() {
        LightUtils.getInstance().saveDefaultConfig();
        config = new IConfig(LightUtils.getInstance());
    }

    public static void reload() {
        config.reload(LightUtils.getInstance());
    }

    public static void sendMessage(CommandSender sender, String id, String...replacements) {
        config.sendMessage(sender, id, replacements);
    }

    public static ConfigurationSection getSection(String path) {
        return config.getSection(path);
    }

    public static List<String> getStringList(String path) {
        return config.getStringList(path);
    }

    public static String getString(String path) {
        return config.getString(path);
    }

    public static Integer getInt(String path) {
        return config.getInt(path);
    }
}

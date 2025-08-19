package siozy.start.lightutils.commands;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffectType;
import org.novasparkle.lunaspring.API.commands.Invocation;
import org.novasparkle.lunaspring.API.commands.ZeroArgCommand;
import org.novasparkle.lunaspring.API.commands.annotations.Check;
import org.novasparkle.lunaspring.API.commands.annotations.ZeroArgSubCommand;
import siozy.start.lightutils.config.Config;

@ZeroArgSubCommand(appliedCommand = "vision")
@Check(permissions = {}, flags = {ZeroArgCommand.AccessFlag.PLAYER_ONLY})
public class VisionCommand implements Invocation {
    // /vision
    @Override
    public void invoke(CommandSender commandSender, String[] strings) {
        Player player = (Player) commandSender;

        if (player.hasPotionEffect(PotionEffectType.NIGHT_VISION)) {
            Config.sendMessage(commandSender, "alreadyHasVision");
            return;
        }
        player.addPotionEffect(PotionEffectType.NIGHT_VISION.createEffect(1000000, 1));
        Config.sendMessage(commandSender, "onGetVision");
    }
}

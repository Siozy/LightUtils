package siozy.start.lightutils.commands;

import org.bukkit.command.CommandSender;
import org.novasparkle.lunaspring.API.commands.Invocation;
import org.novasparkle.lunaspring.API.commands.ZeroArgCommand;
import org.novasparkle.lunaspring.API.commands.annotations.Check;
import org.novasparkle.lunaspring.API.commands.annotations.ZeroArgSubCommand;
import siozy.start.lightutils.config.Config;

@ZeroArgSubCommand(appliedCommand = "info")
@Check(permissions = {}, flags = {ZeroArgCommand.AccessFlag.PLAYER_ONLY})
public class InfoCommand implements Invocation {
    // /vision
    @Override
    public void invoke(CommandSender commandSender, String[] strings) {
        Config.sendMessage(commandSender, "infoMessage");
    }
}

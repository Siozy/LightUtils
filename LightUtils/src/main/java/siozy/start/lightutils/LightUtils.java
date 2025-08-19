package siozy.start.lightutils;

import org.novasparkle.lunaspring.API.commands.LunaExecutor;
import org.novasparkle.lunaspring.LunaPlugin;
import siozy.start.lightutils.config.Config;
import siozy.start.lightutils.handlers.InteractHandler;
import siozy.start.lightutils.handlers.JoinHandler;

public final class LightUtils extends LunaPlugin {
    private static LightUtils instance;

    @Override
    public void onEnable() {
        instance = this;

        super.onEnable();

        Config.init();
        registerListeners(new InteractHandler(), new JoinHandler());
        LunaExecutor.initialize(this);

    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    public static LightUtils getInstance() {
        return instance;
    }
}

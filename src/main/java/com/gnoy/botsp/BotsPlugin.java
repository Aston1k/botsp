package com.gnoy.botsp;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class BotsPlugin extends JavaPlugin {
    private static BotsPlugin instance;
    private BotManager botManager;

    @Override
    public void onEnable() {
        instance = this;
        botManager = new BotManager();
        getCommand("botsp").setExecutor(new BotsCommand(botManager));

        // Таймер для обновления TAB (переписывание имён)
        Bukkit.getScheduler().runTaskTimer(this, botManager::shuffleNames, 100L, 100L);

        getLogger().info("BotsPlugin включен.");
    }

    @Override
    public void onDisable() {
        botManager.removeAll();
    }

    public static BotsPlugin getInstance() {
        return instance;
    }
}

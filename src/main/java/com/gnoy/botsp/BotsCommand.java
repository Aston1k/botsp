package com.gnoy.botsp;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class BotsCommand implements CommandExecutor {
    private final BotManager botManager;

    public BotsCommand(BotManager botManager) {
        this.botManager = botManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (args.length == 1) {
            try {
                int amount = Integer.parseInt(args[0]);
                botManager.spawnBots(amount);
                sender.sendMessage("§aСпавнено " + amount + " ботов.");
            } catch (NumberFormatException e) {
                sender.sendMessage("§cУкажите число!");
            }
            return true;
        } else if (args.length == 2 && args[0].equalsIgnoreCase("rem")) {
            try {
                int amount = Integer.parseInt(args[1]);
                botManager.removeBots(amount);
                sender.sendMessage("§cУдалено " + amount + " ботов.");
            } catch (NumberFormatException e) {
                sender.sendMessage("§cУкажите число!");
            }
            return true;
        }
        sender.sendMessage("§eИспользование: /botsp <число> | /botsp rem <число>");
        return true;
    }
}

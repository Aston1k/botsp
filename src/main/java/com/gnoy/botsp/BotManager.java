package com.gnoy.botsp;

import com.mojang.authlib.GameProfile;
import net.minecraft.server.v1_16_R3.*;
import org.bukkit.Bukkit;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;

import java.util.*;

public class BotManager {
    private final List<GameProfile> bots = new ArrayList<>();

    public void spawnBots(int amount) {
        for (int i = 0; i < amount; i++) {
            String name = "Bot_" + (bots.size() + 1);
            GameProfile profile = new GameProfile(UUID.randomUUID(), name);

            bots.add(profile);
            sendPacketAll(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER,
                    new EntityPlayer(MinecraftServer.getServer(),
                            MinecraftServer.getServer().getWorldServer(World.OVERWORLD),
                            profile,
                            new PlayerInteractManager(MinecraftServer.getServer().getWorldServer(World.OVERWORLD)))));
        }
    }

    public void removeBots(int amount) {
        for (int i = 0; i < amount && !bots.isEmpty(); i++) {
            GameProfile profile = bots.remove(bots.size() - 1);
            sendPacketAll(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER,
                    new EntityPlayer(MinecraftServer.getServer(),
                            MinecraftServer.getServer().getWorldServer(World.OVERWORLD),
                            profile,
                            new PlayerInteractManager(MinecraftServer.getServer().getWorldServer(World.OVERWORLD)))));
        }
    }

    public void removeAll() {
        removeBots(bots.size());
    }

    private void sendPacketAll(Packet<?> packet) {
        for (Player p : Bukkit.getOnlinePlayers()) {
            ((CraftPlayer) p).getHandle().playerConnection.sendPacket(packet);
        }
    }

    /** Переписывание имён в TAB */
    public void shuffleNames() {
        Collections.shuffle(bots);
        for (GameProfile profile : bots) {
            EntityPlayer ep = new EntityPlayer(MinecraftServer.getServer(),
                    MinecraftServer.getServer().getWorldServer(World.OVERWORLD),
                    profile,
                    new PlayerInteractManager(MinecraftServer.getServer().getWorldServer(World.OVERWORLD)));
            sendPacketAll(new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.UPDATE_DISPLAY_NAME, ep));
        }
    }
}

package org.kasun.website.Utils;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

public class PlaceholderAPIIntegration {

    public static String getPlaceholderValue(String id) {
        // Tymczasowa implementacja bez zewnętrznego PlaceholderAPI
        // Obsługuje podstawowe placeholdery serwera
        switch (id.toLowerCase()) {
            case "server_online":
            case "player_online":
                return String.valueOf(Bukkit.getOnlinePlayers().size());
            case "server_max_players":
            case "server_max":
                return String.valueOf(Bukkit.getMaxPlayers());
            case "server_motd":
                return "\"" + Bukkit.getMotd().replace("\"", "\\\"") + "\"";
            case "server_version":
                return "\"" + Bukkit.getVersion().replace("\"", "\\\"") + "\"";
            case "server_name":
                return "\"" + Bukkit.getName().replace("\"", "\\\"") + "\"";
            case "server_ip":
                return "\"" + Bukkit.getIp() + "\"";
            case "server_port":
                return String.valueOf(Bukkit.getPort());
            default:
                // Dla nieznanych placeholderów zwróć domyślną wartość
                return "\"" + id + "_placeholder\"";
        }
    }
}

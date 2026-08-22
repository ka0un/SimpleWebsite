package org.kasun.website.Config;


import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.kasun.website.SimpleWebsite;

import java.io.File;

public class MainConfig {
    private final FileConfiguration config;
    public String indexFile,
            keystorePassword,
            domain;
    public int port;
    public boolean useSSL,
   whitelistPlaceholders,
    apiOnly,
           readOnly,
           disableCompression;
   public String[] placeholderWhitelist;
   public String[] allowedIps;


    public MainConfig(SimpleWebsite plugin) {
        plugin.getConfig().options().copyDefaults();
        plugin.saveDefaultConfig();
        File configFile = new File(plugin.getDataFolder(), "config.yml");
        config = YamlConfiguration.loadConfiguration(configFile);

        loadWebServer();
        loadSSL();
        loadapi();
        loadSecurity();
    }

    private void loadWebServer() {
        ConfigurationSection webserver = config.getConfigurationSection("webserver");
        indexFile = webserver.getString("indexFile");
        port = webserver.getInt("port");
        domain = webserver.getString("domain");
    }

    private void loadSSL() {
        ConfigurationSection ssl = config.getConfigurationSection("ssl");
        useSSL = ssl.getBoolean("useSSL");
        keystorePassword = ssl.getString("keystorePassword");
    }

    private void loadapi() {
        ConfigurationSection api = config.getConfigurationSection("api");
        whitelistPlaceholders = api.getBoolean("whitelistPlaceholders");
        placeholderWhitelist = api.getStringList("placeholder-whitelist").toArray(new String[0]);
        apiOnly = api.getBoolean("apiOnly");
    }

    private void loadSecurity() {
        readOnly = config.getBoolean("security.readOnly", true);
        disableCompression = config.getBoolean("security.disableCompression", true);
        allowedIps = config.getStringList("security.allowedIps").toArray(new String[0]);
    }

}

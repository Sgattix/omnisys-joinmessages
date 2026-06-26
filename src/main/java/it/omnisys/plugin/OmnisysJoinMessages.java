package it.omnisys.plugin;

import org.bukkit.Bukkit;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;

public final class OmnisysJoinMessages extends JavaPlugin {

    public static OmnisysJoinMessages plugin;

    private File messageConfigFile;
    private FileConfiguration messageConfig;

    @Override
    public void onEnable() {
        createMessageConfig();

        getServer().getConsoleSender().sendMessage(ColorUtils.color("\n" +
                "   &b________   &r\n" +
                "   &b\\_____  \\  &b&nOmnisys&8 JoinMessages&r\n" +
                "   &b /   |   \\   &8Running Version &b2.1.6&r\n" +
                "   &b/    |    \\&r\n" +
                "   &b\\_______  /&r\n" +
                "   &b        \\/ &r\n" ));
       Bukkit.getPluginManager().registerEvents(new JoinLeaveListener(), this);

       plugin = this;
    }

    @Override
    public void onDisable() {
        getServer().getConsoleSender().sendMessage(ColorUtils.color("\n" +
            "   &b________   &r\n" +
            "   &b\\_____  \\  &b&nOmnisys&8 JoinMessages&r\n" +
            "   &b /   |   \\   &cDisabled [v2.1.6]&r\n" +
            "   &b/    |    \\&r\n" +
            "   &b\\_______  /&r\n" +
            "   &b        \\/ &r\n" ));
}
    public FileConfiguration getMessageConfig() {
        return this.messageConfig;
    }

    private void createMessageConfig() {
        messageConfigFile = new File(getDataFolder(), "messages.yml");
        if (!messageConfigFile.exists()) {
            messageConfigFile.getParentFile().mkdirs();
            saveResource("messages.yml", false);
        }

        messageConfig = new YamlConfiguration();
        try {
            messageConfig.load(messageConfigFile);
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }
}

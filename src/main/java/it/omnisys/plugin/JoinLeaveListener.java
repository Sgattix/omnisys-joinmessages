package it.omnisys.plugin;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.util.HashMap;
import java.util.Map;

import static it.omnisys.plugin.ColorUtils.color;

public class JoinLeaveListener implements Listener {
    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e){
        Player p = e.getPlayer();

        String JoinMessageRaw = OmnisysJoinMessages.plugin.getMessageConfig().getString("join-message");

        String JoinMessageFormatted = JoinMessageRaw.replaceAll("%playerName", p.getDisplayName());

        e.setJoinMessage(color(JoinMessageFormatted));
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent e){
        Player p = e.getPlayer();

        String LeaveMessageRaw = OmnisysJoinMessages.plugin.getMessageConfig().getString("leave-message");
        String LeaveMessageFormatted = LeaveMessageRaw.replaceAll("%playerName", p.getDisplayName());

        e.setQuitMessage(color(LeaveMessageFormatted));
    }
}

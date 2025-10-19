package dev.sogur.sChat;

import io.papermc.paper.chat.ChatRenderer;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class ChatListener implements Listener, ChatRenderer {

    @EventHandler
    public void onChat(AsyncChatEvent event) {
        final Player sender = event.getPlayer();

        final String raw = PlainTextComponentSerializer.plainText().serialize(event.message());

    }
    @Override
    public Component render(Player player, Component component, Component component1, Audience audience) {
        return null;
    }
}

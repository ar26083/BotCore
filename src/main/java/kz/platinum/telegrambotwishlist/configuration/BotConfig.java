package kz.g0ld.telegrambotwishlist.configuration;

import kz.g0ld.telegrambotwishlist.chat.ChatSessionManager;
import kz.g0ld.telegrambotwishlist.chat.GoldBot;
import kz.g0ld.telegrambotwishlist.message.MessageService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
public class BotConfig {
    private final BotProperties botProperties;
    private final ChatSessionManager chatSessionManager;

    private final MessageService messageService;
    public BotConfig(BotProperties botProperties, ChatSessionManager chatSessionManager, MessageService messageService){
        this.botProperties = botProperties;
        this.chatSessionManager = chatSessionManager;
        this.messageService = messageService;
    }
    @Bean
    public TelegramBotsApi telegramBotsApi() {
        try {
            TelegramBotsApi telegramBotsApi = new TelegramBotsApi(DefaultBotSession.class);
            return telegramBotsApi;
        } catch (Exception e) {
            throw new RuntimeException("Error creating TelegramBotsApi instance", e);
        }
    }

    @Bean
    public GoldBot echoBot(TelegramBotsApi telegramBotsApi) {
        GoldBot goldBot = new GoldBot(botProperties, chatSessionManager, messageService);
        try {
            telegramBotsApi.registerBot(goldBot);
        } catch (Exception e) {
            throw new RuntimeException("Error registering bot", e);
        }
        return goldBot;
    }
}

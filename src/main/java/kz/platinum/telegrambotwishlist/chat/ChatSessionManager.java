package kz.g0ld.telegrambotwishlist.chat;

import jakarta.transaction.Transactional;
import kz.g0ld.telegrambotwishlist.entity.SessionEntity;
import kz.g0ld.telegrambotwishlist.message.Commands;
import kz.g0ld.telegrambotwishlist.repo.SessionsRepo;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.HashMap;
import java.util.Map;

@Component
public class ChatSessionManager  {
    private final SessionsRepo sessionsRepo;
    private final Commands commands;

    public ChatSessionManager (SessionsRepo sessionsRepo, Commands commands){
        this.sessionsRepo = sessionsRepo;
        this.commands = commands;
    }

    @Transactional
    protected int chatSessionGetStage(Update update) throws InterruptedException {
        String chatId =  update.hasMessage() ? update.getMessage().getChatId().toString() : update.getCallbackQuery().getMessage().getChatId().toString();

        SessionEntity sessionEntity = sessionsRepo.findByChatId(chatId);


        if (sessionEntity == null){
            sessionsRepo.createSession(chatId);
            sessionEntity = new SessionEntity(chatId, 0);
            System.out.println("CREATE SESSIONS, chatId: " + chatId);
        }

        int commanId = commands.getCommand(update);
        if (commanId != -1){
            return commanId;
        }

        return sessionEntity.getStage();
    }
}

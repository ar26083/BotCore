package kz.g0ld.telegrambotwishlist.stage;

import kz.g0ld.telegrambotwishlist.chat.GoldBot;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.time.*;
import java.time.temporal.TemporalUnit;
import java.util.Date;
import java.util.concurrent.TimeUnit;

@Service
public class MenuStage {

    void subStageConversation(Integer subStage, String chatId, Update update, GoldBot goldBot) {
        switch (subStage){
            
        }
    }

}

package kz.g0ld.telegrambotwishlist.message;

import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.Update;

@Service
public class Commands {

    public int getCommand(Update update){
        String command = update.hasMessage() && update.getMessage().hasText() ? update.getMessage().getText() : update.hasCallbackQuery() ? update.getCallbackQuery().getData() : "";

        switch (command){
            case "/start":
                return 0;
            case "/menu":
                return 10;
            default:
                return -1;
        }
    }

}

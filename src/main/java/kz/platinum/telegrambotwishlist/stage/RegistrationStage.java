package kz.g0ld.telegrambotwishlist.stage;

import kz.g0ld.telegrambotwishlist.chat.GoldBot;
import kz.g0ld.telegrambotwishlist.repo.UserRepo;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.ArrayList;
import java.util.List;

@Service
public class RegistrationStage {

    private final UserRepo userRepo;

    public RegistrationStage(UserRepo userRepo){
        this.userRepo = userRepo;
    }



    public void subStageConversation(Integer subStage, String chatId, Update update, GoldBot goldBot) throws TelegramApiException {
        String message;
        switch (subStage){
            case -1:
                if (update.hasMessage() && update.getMessage().hasText()) {
                    message = "Добро пожаловать, " + update.getMessage().getText();
                   // goldBot.sendMessage(chatId, message);

                    List<KeyboardRow> keyboardRows = new ArrayList<>();

                    KeyboardRow keyboardButtons = new KeyboardRow();
                    KeyboardButton keyboardButton = new KeyboardButton();
                    keyboardButton.setText("My wishList");

                    keyboardButtons.add(keyboardButton);

                    keyboardRows.add(keyboardButtons);

                    ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
                    replyKeyboardMarkup.setKeyboard(keyboardRows);

                    SendMessage sendMessage = new SendMessage();
                    sendMessage.setChatId(chatId);
                    sendMessage.setReplyMarkup(replyKeyboardMarkup);
                    sendMessage.setText(message);

                    goldBot.execute(sendMessage);
                    goldBot.setSubStage(chatId, 1);

                    userRepo.saveUser(chatId, update.getMessage().getText());
                }else {

                }
                break;
            case 1:
                message = "Некст msg";
                goldBot.sendMessage(chatId, message);
                goldBot.setSubStage(chatId, 2);
                break;
            case 2:

                break;
            default:

                break;
        }
    }

}

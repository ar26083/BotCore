package kz.g0ld.telegrambotwishlist.message;

import kz.g0ld.telegrambotwishlist.chat.GoldBot;
import kz.g0ld.telegrambotwishlist.entity.UserEntity;
import kz.g0ld.telegrambotwishlist.repo.SessionsRepo;
import kz.g0ld.telegrambotwishlist.repo.UserRepo;
import kz.g0ld.telegrambotwishlist.stage.RegistrationStage;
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
public class MessageService {

    private GoldBot goldBot;
    private final SessionsRepo sessionsRepo;

    private final UserRepo  userRepo;

    private final RegistrationStage registrationStage;

    public MessageService(SessionsRepo sessionsRepo, RegistrationStage registrationStage, UserRepo userRepo) {
        this.sessionsRepo = sessionsRepo;
        this.registrationStage = registrationStage;
        this.userRepo = userRepo;
    }


    public void conversationByStage(String chatId, int stage, Integer subStage, Update update, GoldBot goldBot) throws TelegramApiException {
        switch (stage){
            case 0:
                UserEntity user = userRepo.getByChatId(chatId);

                if (user == null) {
                    goldBot.sendMessage(chatId, "Привет, назови свое имя");
                    sessionsRepo.updateSession(chatId, 1);
                    goldBot.setSubStage(chatId, -1);
                }else {
                    String message = "Добро пожаловать, " + user.getName();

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
                    sessionsRepo.updateSession(chatId, 2);
                }
                break;
            case 1:
                registrationStage.subStageConversation(subStage, chatId, update, goldBot);
            default:

                break;
        }
    }

}

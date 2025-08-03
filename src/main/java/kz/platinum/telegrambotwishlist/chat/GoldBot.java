package kz.g0ld.telegrambotwishlist.chat;

import kz.g0ld.telegrambotwishlist.configuration.BotProperties;
import kz.g0ld.telegrambotwishlist.entity.SessionEntity;
import kz.g0ld.telegrambotwishlist.message.MessageService;
import kz.g0ld.telegrambotwishlist.repo.SessionsRepo;
import org.mapdb.Atomic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageReplyMarkup;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class GoldBot extends TelegramLongPollingBot {

    private final String botName;
    private final String botToken;

    private List<String> cityList = new ArrayList<>();

    private final ChatSessionManager chatSessionManager;
    private final MessageService messageService;

    private static Map<String, AtomicInteger> subStageMap = new HashMap<>();

    @Autowired
    private SessionsRepo sessionsRepo;
    public GoldBot (BotProperties botProperties, ChatSessionManager chatSessionManager, MessageService messageService){

        this.botName = botProperties.getName();
        this.botToken = botProperties.getToken();

        this.chatSessionManager = chatSessionManager;
        this.messageService = messageService;

        try {
            String botTokenHash = new BigInteger(1, MessageDigest.getInstance("SHA-512").digest(botToken.getBytes())).toString();
            System.out.println("BotName: " + botName);
            System.out.println("BotToken: " + botTokenHash);
        }catch (Exception e){

        }
        cityList.add("Almaty");
        cityList.add("Aqtobe");
        cityList.add("Astana");
        cityList.add("Aqtau");
        cityList.add("Atyrau");
        cityList.add("Shymket");
        cityList.add("Taraz");
        cityList.add("Kysylorda");
        cityList.add("Karaganda");
        cityList.add("Oskemen");
        cityList.add("Petropavols");
        cityList.add("Pavlodar");
    }
    @Override
    public String getBotUsername() {
        return botName;
    }

    @Override
        public String getBotToken() {
        return botToken;
    }
    @Override
    public void onUpdateReceived(Update update) {
        try {
            String chatId =  update.hasMessage() ? update.getMessage().getChatId().toString() : update.getCallbackQuery().getMessage().getChatId().toString();
//
//            SessionEntity sessionEntity = sessionsRepo.findByChatId(chatId);

            int stage = chatSessionManager.chatSessionGetStage(update);

            Integer subStage = subStageMap.get(chatId) == null ? -1 : subStageMap.get(chatId).get();
            System.out.println(chatId + " " + stage + " " + subStage);
            messageService.conversationByStage(chatId, stage, subStage, update, this);



//            SendMessage message = new SendMessage();
//            message.setChatId(chatId);
//            message.setText("Hello");
//
//
//            execute(message);

//            if (update.hasMessage() && update.getMessage().hasText()) {
                //execute(sendMessageWithButton(chatId, "", new ArrayList<>()));
//            } else if (update.hasCallbackQuery()) {
//                String calbackData = update.getCallbackQuery().getData();
//                if (calbackData == null && calbackData.equals("")) {
//                    execute(sendMessageWithButton(chatId, calbackData, new ArrayList<>()));
//                }else {
//                    editMessageWithButton(sendMessageWithButton(chatId, calbackData, new ArrayList<>()), update, chatId);
//                }
//            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void sendMessage(String chatId, String text){
        sendMessage(new SendMessage(chatId, text));
    }

    public void setSubStage(String chatId, Integer subStage){
        if (subStageMap.get(chatId) == null){
            subStageMap.put(chatId, new AtomicInteger(subStage));
        }else {
            subStageMap.get(chatId).set(subStage);
        }
    }

    private void editMessageWithButton(SendMessage sendMessage, Update update, String chatId) throws TelegramApiException {
        EditMessageReplyMarkup editMessage = new EditMessageReplyMarkup();
        editMessage.setMessageId(update.getCallbackQuery().getMessage().getMessageId());
        editMessage.setChatId(chatId);
        editMessage.setReplyMarkup((InlineKeyboardMarkup) sendMessage.getReplyMarkup());

        execute(editMessage);
    }

    private SendMessage sendMessageWithButton(String chatId, String text, List<String> butttons) throws TelegramApiException {
        System.out.println("Text " + text);

        SendMessage sendButtonMessage = new SendMessage();

        sendButtonMessage.setText("Выберите город:");
        sendButtonMessage.setChatId(chatId);

        InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> buttonsList = new ArrayList<>();



       int rowIndex = 0;

       int rowStartIndex = 0;
       int rowEndIndex = 6;


       int page;
       if (text == null || text.equals("")) {
           page = 0;
       }else  {
           String [] calbackData = text.split(";");
           page = Integer.parseInt(calbackData[0]);

           System.out.println("calbackData[0] " + calbackData[0] + " calbackData[1] " + calbackData[1]);

           page = calbackData[1].equals("+") ? ++page : --page;
           if (page < 0){
               page = cityList.size() / 5;
           }else if (page * 5>= cityList.size()){
               page = 0;
           }
       }
        System.out.println("Page " + page + " fromList " + page * 5);
        for (int i = page * 5; i < cityList.size() && i < (page * 5) + 5 ; i++){
            InlineKeyboardButton buttonCity = new InlineKeyboardButton();
            buttonCity.setText(cityList.get(i));
            buttonCity.setCallbackData(cityList.get(i));

            buttonsList.add(new ArrayList<>());
            buttonsList.get(rowIndex++).add(buttonCity);
       }


        InlineKeyboardButton buttonPrev = new InlineKeyboardButton();
        buttonPrev.setText("<<");
        buttonPrev.setCallbackData(page + ";-");


        InlineKeyboardButton buttonNext = new InlineKeyboardButton();
        buttonNext.setText(">>");
        buttonNext.setCallbackData(page + ";+");

        buttonsList.add(new ArrayList<>());
        buttonsList.get(rowIndex).add(buttonPrev);
        buttonsList.get(rowIndex).add(buttonNext);

        inlineKeyboardMarkup.setKeyboard(buttonsList);
        sendButtonMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendButtonMessage;
    }
    private void sendMessage(SendMessage sendMessage) {
        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            System.out.println("Error");
            e.printStackTrace();
        }
    }
}

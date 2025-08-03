package kz.g0ld.telegrambotwishlist;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@SpringBootApplication
public class TelegramBotWishListApplication {

    public static void main(String[] args) throws TelegramApiException {
        SpringApplication.run(TelegramBotWishListApplication.class, args);


    }

}

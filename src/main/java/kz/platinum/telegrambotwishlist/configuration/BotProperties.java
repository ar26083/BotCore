package kz.g0ld.telegrambotwishlist.configuration;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@Data
public class BotProperties {
    @Value("${bot.name}")
    String name;
    @Value("${bot.token}")
    String token;
}
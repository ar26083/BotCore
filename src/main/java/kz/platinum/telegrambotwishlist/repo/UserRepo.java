package kz.g0ld.telegrambotwishlist.repo;

import jakarta.transaction.Transactional;
import kz.g0ld.telegrambotwishlist.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UserEntity, Long> {


    @Query(value = "INSERT INTO bot.user (CHAT_ID, NAME) VALUES (?1, ?2);", nativeQuery = true)
    @Modifying
    @Transactional
    void saveUser(String chatId, String name);

    @Query(value = "SELECT * FROM bot.user WHERE CHAT_ID = ?1", nativeQuery = true)
    UserEntity getByChatId(String chatId);

}

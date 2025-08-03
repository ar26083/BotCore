package kz.g0ld.telegrambotwishlist.repo;

import jakarta.transaction.Transactional;
import kz.g0ld.telegrambotwishlist.entity.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface SessionsRepo extends JpaRepository<SessionEntity, Long> {


    @Query(value = "SELECT * FROM bot.sessions WHERE CHAT_ID = ?1 FOR UPDATE SKIP LOCKED", nativeQuery = true)
    SessionEntity findByChatId(String chatId);


    @Query(value = "INSERT INTO bot.sessions (CHAT_ID, STAGE) VALUES (?1, 0)", nativeQuery = true)
    @Modifying
    @Transactional
    void createSession(String chatId);


    @Query(value = "UPDATE bot.sessions t SET t.STAGE = ?2 WHERE t.CHAT_ID = ?1", nativeQuery = true)
    @Modifying
    @Transactional
    void updateSession(String chtId, int stage);

}

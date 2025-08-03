package kz.g0ld.telegrambotwishlist.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "SESSIONS")
public class SessionEntity {

    @Id
    @Column(name = "CHAT_ID")
    private String chatId;


    @Column(name = "STAGE")
    private Integer stage;

    public SessionEntity() {}

    public SessionEntity(String chatId, Integer stage) {
        this.chatId = chatId;
        this.stage = stage;
    }

    public String getChatId() {
        return chatId;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public Integer getStage() {
        return stage;
    }

    public void setStage(Integer stage) {
        this.stage = stage;
    }
}

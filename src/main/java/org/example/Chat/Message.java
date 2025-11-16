package org.example.Chat;

import java.util.Date;

public class Message {
    private String senderId;
    private String content;
    private Date timestamp;


    public Message(String senderId, String content) {
        this.senderId = senderId;
        this.content = content;
        this.timestamp = new Date();
    }

    public String getSenderId() {
        return senderId;
    }

    public void setSenderId(String senderId) {
        this.senderId = senderId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public String toString(){
        return "[" + senderId + "] : " + content;
    }
}

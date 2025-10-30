package com.example.newchatapp.dto;

import java.util.Map;

public class ChatMessageDto {

    private Long roomId;
    private Long senderId;
    private String content;
    private String type;
    private Map<String, Object> metadata;

    public ChatMessageDto() {
    }

    public ChatMessageDto(Long roomId, Long senderId, String content, String type, Map<String, Object> metadata) {
        this.roomId = roomId;
        this.senderId = senderId;
        this.content = content;
        this.type = type;
        this.metadata = metadata;
    }


    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public Long getSenderId() {
        return senderId;
    }

    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }

    @Override
    public String toString() {
        return "ChatMessageDto{" +
                "roomId=" + roomId +
                ", senderId=" + senderId +
                ", content='" + content + '\'' +
                ", type='" + type + '\'' +
                ", metadata=" + metadata +
                '}';
    }
}
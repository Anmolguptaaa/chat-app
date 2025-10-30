package com.example.newchatapp.entities;

public class MessageDTO {
    private Long roomId;
    private Long senderId;
    private String type;
    private String content;

    public MessageDTO() {}

    public MessageDTO(Long roomId, Long senderId, String type, String content) {
        this.roomId = roomId;
        this.senderId = senderId;
        this.type = type;
        this.content = content;
    }

    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }

    public Long getSenderId() { return senderId; }
    public void setSenderId(Long senderId) { this.senderId = senderId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
package com.example.newchatapp.controllers;

import com.example.newchatapp.dto.ChatMessageDto;
import com.example.newchatapp.entities.Message;
import com.example.newchatapp.entities.Room;
import com.example.newchatapp.repositories.MessageRepository;
import com.example.newchatapp.repositories.RoomRepository;
import com.example.newchatapp.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.Optional;

@Controller
public class StompChatController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    @Autowired private MessageRepository messageRepo;
    @Autowired private RoomRepository roomRepo;
    @Autowired private UserRepository userRepo;


    @MessageMapping("/stomp/chat/{roomId}")
    public void handleChat(@DestinationVariable Long roomId, ChatMessageDto dto) {

        Optional<Room> r = roomRepo.findById(roomId);
        if (!r.isPresent()) return;


        if ("CHAT".equalsIgnoreCase(dto.getType())) {
            Message msg = new Message();
            msg.setRoom(r.get());
            userRepo.findById(dto.getSenderId()).ifPresent(msg::setSender);
            msg.setContent(dto.getContent());
            msg.setType("CHAT");
            messageRepo.save(msg);
        } else if ("SIGNAL".equalsIgnoreCase(dto.getType())) {

            Message signal = new Message();
            signal.setRoom(r.get());
            userRepo.findById(dto.getSenderId()).ifPresent(signal::setSender);
            signal.setContent(dto.getContent());
            signal.setType("SIGNAL");

            messageRepo.save(signal);
        }


        messagingTemplate.convertAndSend("/topic/room/" + roomId, dto);
    }


    @MessageMapping("/signal/{roomId}/user/{targetId}")
    public void sendToUser(@DestinationVariable Long roomId, @DestinationVariable Long targetId, ChatMessageDto dto) {

        messagingTemplate.convertAndSendToUser(String.valueOf(targetId), "/queue/signal", dto);
    }
}
package com.example.newchatapp.controllers;

import com.example.newchatapp.entities.Message;
import com.example.newchatapp.repositories.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    @Autowired
    MessageRepository messageRepo;

    @GetMapping("/room/{roomId}")
    public List<Message> history(@PathVariable Long roomId) {
        List<Message> recent = messageRepo.findTop200ByRoomIdOrderByCreatedAtDesc(roomId);
        Collections.reverse(recent);
        return recent;
    }
}

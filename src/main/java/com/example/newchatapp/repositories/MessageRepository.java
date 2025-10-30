package com.example.newchatapp.repositories;

import com.example.newchatapp.entities.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findTop200ByRoomIdOrderByCreatedAtDesc(Long roomId);
}
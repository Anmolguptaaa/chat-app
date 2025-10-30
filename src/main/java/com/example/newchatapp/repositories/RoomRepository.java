package com.example.newchatapp.repositories;

import com.example.newchatapp.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
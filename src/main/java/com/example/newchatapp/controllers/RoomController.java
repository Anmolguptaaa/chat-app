package com.example.newchatapp.controllers;

import com.example.newchatapp.entities.Room;
import com.example.newchatapp.repositories.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    @Autowired
    RoomRepository roomRepo;

    @GetMapping
    public List<Room> list() {
        return roomRepo.findAll();
    }

    @PostMapping
    public Room create(@RequestBody Room room) {
        return roomRepo.save(room);
    }
}

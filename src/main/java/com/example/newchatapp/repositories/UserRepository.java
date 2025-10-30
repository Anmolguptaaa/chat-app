package com.example.newchatapp.repositories;

import com.example.newchatapp.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
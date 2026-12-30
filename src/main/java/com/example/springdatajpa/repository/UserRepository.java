package com.example.springdatajpa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springdatajpa.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByName(String Name);
    List<User> findByEmailEndingWith(String domain);
}

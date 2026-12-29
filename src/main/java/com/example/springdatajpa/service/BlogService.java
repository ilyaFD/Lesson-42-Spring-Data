package com.example.springdatajpa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springdatajpa.entity.Post;
import com.example.springdatajpa.entity.User;
import com.example.springdatajpa.repository.PostRepository;
import com.example.springdatajpa.repository.UserRepository;

@Service
public class BlogService {
    private UserRepository userRepo;
    private PostRepository postRepo;
    public BlogService(UserRepository userRepo, PostRepository postRepo) {
        this.userRepo = userRepo;
        this.postRepo = postRepo;
    }
    
    public void createUser(User user) {
        userRepo.save(user);
    }
    public List<User> getUsersByName(String name) {
        return userRepo.findByName(name);
    }
    public List<User> getUsersByDomain(String domain) {
        return userRepo.findByEmailEndingWith(domain);
    }
    public List<Post> getPostsByUserId(Long userId) {
        return postRepo.findByUserId(userId);
    }
}

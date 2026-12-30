package com.example.springdatajpa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springdatajpa.entity.Post;
import com.example.springdatajpa.entity.User;
import com.example.springdatajpa.repository.PostRepository;
import com.example.springdatajpa.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class BlogService {
    private UserRepository userRepo;
    private PostRepository postRepo;
    public BlogService(UserRepository userRepo, PostRepository postRepo) {
        this.userRepo = userRepo;
        this.postRepo = postRepo;
    }
    
    public User createUser(User user) {
        return userRepo.save(user);
    }

    public List<User> getUsersByName(String name) {
        return userRepo.findByName(name);
    }

    public List<User> getUsersByDomain(String domain) {
        return userRepo.findByEmailEndingWith(domain);
    }

    @Transactional
    public Post createPost(Long userId, Post post) {
        User user = userRepo.findById(userId)
                .orElseThrow(() ->
                    new RuntimeException("User not found: " + userId)
                );

        user.addPost(post);

        return postRepo.save(post);
    }

    public List<Post> getPostsByUserId(Long userId) {
        return postRepo.findByUserId(userId);
    }

    @Transactional
    public User createUserWithPost(User user, Post post) {

        user.addPost(post);

        return userRepo.save(user);
    }
}

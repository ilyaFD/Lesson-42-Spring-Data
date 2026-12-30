
package com.example.springdatajpa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.springdatajpa.entity.Post;
import com.example.springdatajpa.entity.User;
import com.example.springdatajpa.service.BlogService;

@RestController
@RequestMapping("/api")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public User createUser(@RequestBody User user) {
        return blogService.createUser(user);
    }

    @GetMapping("/users")
    public List<User> getUsersByName(@RequestParam String name) {
        return blogService.getUsersByName(name);
    }

    @GetMapping("/users/domain")
    public List<User> getUsersByDomain(@RequestParam String domain) {
        return blogService.getUsersByDomain(domain);
    }

    @PostMapping("/users/{userId}/posts")
    @ResponseStatus(HttpStatus.CREATED)
    public Post createPost(
            @PathVariable Long userId,
            @RequestBody Post post
    ) {
        return blogService.createPost(userId, post);
    }

    @GetMapping("/users/{userId}/posts")
    public List<Post> getPostsByUserId(@PathVariable Long userId) {
        return blogService.getPostsByUserId(userId);
    }

    @PostMapping("/users/with-post")
    @ResponseStatus(HttpStatus.CREATED)
    public User createUserWithPost(
            @RequestBody CreateUserWithPostRequest request
    ) {
        User user = new User(request.name(), request.email());

        Post post = new Post(request.title(), request.content(), user);

        return blogService.createUserWithPost(user, post);
    }

    public record CreateUserWithPostRequest(
            String name,
            String email,
            String title,
            String content
    ) {
    }
}

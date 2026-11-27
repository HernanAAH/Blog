package com.tdcfinal.blogonline.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tdcfinal.blogonline.dto.PostDTO;
import com.tdcfinal.blogonline.models.Post;
import com.tdcfinal.blogonline.service.IPostService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
@RequestMapping("/posts")
public class PostController {

    @Autowired 
    private IPostService postService;

    @GetMapping("")
    @PreAuthorize("hasAnyRole('ADMIN','USER','AUTHOR')")
    public ResponseEntity<List<Post>> getAllPosts(@RequestParam String param) {
        return ResponseEntity.ok(postService.getAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','USER','AUTHOR')")
    public ResponseEntity<Post> getPostById(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getById(id));
    }
    
    @PostMapping("")
    @PreAuthorize("hasAnyRole('ADMIN','AUTHOR')")
    public ResponseEntity<PostDTO> createPost(@RequestBody PostDTO post) {
        return ResponseEntity.status(HttpStatus.CREATED).body(postService.save(post));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN')")
    public ResponseEntity<Void> deletePost(@PathVariable Long id){
        postService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
}

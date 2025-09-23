package com.example.mediumblog.controller;

import com.example.mediumblog.dto.PostTitleDateDTO;
import com.example.mediumblog.models.Post;
import com.example.mediumblog.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin(origins = "*")
public class PostController {
    
    @Autowired
    private PostService postService;

    
    @GetMapping("/titles-dates")
    public ResponseEntity<List<PostTitleDateDTO>> getPostTitlesAndDates() {
        List<PostTitleDateDTO> titlesAndDates = postService.getPostTitlesAndDates();
        return ResponseEntity.ok(titlesAndDates);
    }

    
    @PutMapping("/{id}/title")
    public ResponseEntity<Boolean> updatePostTitle(
            @PathVariable Long id,
            @RequestParam String title) {
        boolean updated = postService.updatePostTitleOnly(id, title);
        return updated ? ResponseEntity.ok(true) : ResponseEntity.notFound().build();
    }
    
    @PutMapping("/update-multiple")
    public ResponseEntity<Boolean> updateMultiplePosts(
            @RequestParam List<Long> ids,
            @RequestParam String title) {
        boolean updated = postService.updateMultiplePostTitles(ids, title);
        return ResponseEntity.ok(updated);
    }

    
    @DeleteMapping("/{id}/native")
    public ResponseEntity<Boolean> deletePostNative(@PathVariable Long id) {
        boolean deleted = postService.deletePostByIdNative(id);
        return deleted ? ResponseEntity.ok(true) : ResponseEntity.notFound().build();
    }
    
    // Additional convenience endpoints
    @GetMapping("/user/{userId}/posts")
    public ResponseEntity<List<Post>> getPostsByUser(@PathVariable Long userId) {
        List<Post> posts = postService.getPostsByUser(userId);
        return ResponseEntity.ok(posts);
    }
    
    @GetMapping("/recent/{limit}")
    public ResponseEntity<List<Post>> getRecentPostsByLimit(@PathVariable int limit) {
        List<Post> posts = postService.getRecentPosts(limit);
        return ResponseEntity.ok(posts);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Post>> searchPostsByUsernameParam(@RequestParam String username) {
        List<Post> posts = postService.searchPostsByUsername(username);
        return ResponseEntity.ok(posts);
    }
    
    @GetMapping("/export/excel")
    public ResponseEntity<byte[]> exportPostsToExcel() {
        try {
            // Call PostService to handle Excel export logic
            byte[] excelBytes = postService.exportPostsToExcel();
            
            // Set response headers for file download
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "posts_export.xlsx");
            headers.setContentLength(excelBytes.length);
            
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(excelBytes);
                    
        } catch (IOException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}

package com.example.mediumblog.service;

import com.example.mediumblog.dto.PostTitleDateDTO;
import com.example.mediumblog.models.Post;
import com.example.mediumblog.repository.PostRepository;
import com.example.mediumblog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    
    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private UserRepository userRepository;



    public List<PostTitleDateDTO> getPostTitlesAndDates() {
        return postRepository.getPostTitlesAndDates();
    }
    
    public List<Post> getPostsByUser(Long userId) {
        return postRepository.findPostsByUserId(userId);
    }
    
    public List<Post> getRecentPosts(int limit) {
        return postRepository.findRecentPosts(limit, 0);
    }
    
    public List<Post> searchPostsByUsername(String username) {
        return postRepository.findPostsByUserName(username);
    }
    
    public boolean updatePostTitleOnly(Long id, String title) {
        int updatedRows = postRepository.updatePostTitle(id, title);
        return updatedRows > 0;
    }
    
    public boolean updateMultiplePostTitles(List<Long> ids, String title) {
        int updatedRows = postRepository.updateMultiplePosts(ids, title);
        return updatedRows > 0;
    }
    
    public boolean deletePostByIdNative(Long id) {
        int deletedRows = postRepository.deletePostById(id);
        return deletedRows > 0;
    }
}

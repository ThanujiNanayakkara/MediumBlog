package com.example.mediumblog.service;

import com.example.mediumblog.dto.PostTitleDateDTO;
import com.example.mediumblog.dto.PostExcelDTO;
import com.example.mediumblog.dto.GetDownloadList;
import com.example.mediumblog.models.Post;
import com.example.mediumblog.repository.PostRepository;
import com.example.mediumblog.repository.UserRepository;
import com.example.mediumblog.service.ExcelFileGenerator;
import com.example.mediumblog.util.ExcelFileTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {
    
    @Autowired
    private PostRepository postRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ExcelFileGenerator excelFileGenerator;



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
    public byte[] exportPostsToExcel() throws IOException {
        long totalCount = postRepository.getTotalPostsCount();
        
        // Process data in chunks using the existing writeDataChunks method
        int chunkSize = 5000;
        int totalChunks = (int) Math.ceil((double) totalCount / chunkSize);
        
        for (int i = 0; i < totalChunks; i++) {
            int offset = i * chunkSize;

            List<PostExcelDTO> posts = postRepository.findAllPostsForExcel(chunkSize, offset);

            excelFileGenerator.writeDataChunks(i + 1, posts, ExcelFileTypes.DATA);
        }
        
        // Export the Excel file
        return excelFileGenerator.exportExcel();
    }
}

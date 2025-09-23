package com.example.mediumblog.repository;

import com.example.mediumblog.dto.PostExcelDTO;
import com.example.mediumblog.dto.PostTitleDateDTO;
import com.example.mediumblog.models.Post;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    @Query(value = "SELECT * FROM posts WHERE user_id = :userId", nativeQuery = true)
    List<Post> findPostsByUserId(@Param("userId") Long userId);

    @Query(nativeQuery = true, name = "getPostTitlesAndDates")
    List<PostTitleDateDTO> getPostTitlesAndDates();

    @Query(value = "SELECT * FROM posts ORDER BY created_at DESC LIMIT :limit OFFSET :offset", nativeQuery = true)
    List<Post> findRecentPosts(@Param("limit") int limit, @Param("offset") int offset);

    @Query(value = "SELECT p.* FROM posts p JOIN userss u ON p.user_id = u.id WHERE u.username LIKE %:username%", nativeQuery = true)
    List<Post> findPostsByUserName(@Param("username") String username);

    @Modifying
    @Transactional
    @Query(value = "UPDATE posts SET title = :title WHERE id = :id", nativeQuery = true)
    int updatePostTitle(@Param("id") Long id, @Param("title") String title);

    @Modifying
    @Transactional
    @Query(value = "UPDATE posts SET title = :title WHERE id IN (:ids)", nativeQuery = true)
    int updateMultiplePosts(@Param("ids") List<Long> ids, @Param("title") String title);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM posts WHERE id = :id", nativeQuery = true)
    int deletePostById(@Param("id") Long id);

    @Query(nativeQuery = true, name="findAllPostsForExcel")
    List<PostExcelDTO> findAllPostsForExcel(@Param("limit") int limit, @Param("offset") int offset);

    @Query(value = "SELECT COUNT(*) FROM posts", nativeQuery = true)
    long getTotalPostsCount();
}

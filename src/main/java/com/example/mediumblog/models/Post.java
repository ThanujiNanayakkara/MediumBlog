package com.example.mediumblog.models;

import com.example.mediumblog.dto.PostTitleDateDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "posts")
@SqlResultSetMapping(
        name = "PostTitleDateMapping",
        classes = @ConstructorResult(
                targetClass = PostTitleDateDTO.class,
                columns = {
                        @ColumnResult(name = "title", type = String.class),
                        @ColumnResult(name = "created_at", type = Timestamp.class)
                }
        )
)
@NamedNativeQuery(
        name = "getPostTitlesAndDates",
        query = "SELECT title, created_at FROM posts",
        resultSetMapping = "PostTitleDateMapping"
)
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String content;

    @CreationTimestamp
    @Column(name = "created_at",nullable = false,updatable = false)
    private Timestamp createdAt;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User userId;
}

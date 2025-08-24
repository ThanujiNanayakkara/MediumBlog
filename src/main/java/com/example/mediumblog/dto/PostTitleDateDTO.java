package com.example.mediumblog.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.sql.Timestamp;

@Getter
@Setter
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class PostTitleDateDTO {
    private String title;
    private Timestamp createdAt;

    public PostTitleDateDTO(String title, Timestamp createdAt) {
        this.title = title;
        this.createdAt = createdAt;
    }
}

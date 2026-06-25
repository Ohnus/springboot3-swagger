package com.example.swagger_practice.domain.content.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ContentRequestDTO {

    private int id;
    private String title;
    private String content;

    public static ContentRequestDTO from(int id, String title, String content) {
        return ContentRequestDTO.builder()
                .id(id)
                .title(title)
                .content(content)
                .build();
    }
}

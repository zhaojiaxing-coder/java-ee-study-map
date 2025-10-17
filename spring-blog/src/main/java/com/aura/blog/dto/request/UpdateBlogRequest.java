package com.aura.blog.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateBlogRequest {
    @NotNull(message = "博客Id不能为空")
    private Integer id;

    private String title;

    private String content;
}

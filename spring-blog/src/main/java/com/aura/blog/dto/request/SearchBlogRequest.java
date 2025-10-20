package com.aura.blog.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "搜索博客请求对象")
public class SearchBlogRequest {
    
    @NotBlank(message = "搜索关键字不能为空")
    @Schema(description = "搜索关键字", example = "Spring Boot")
    private String keyword;
}
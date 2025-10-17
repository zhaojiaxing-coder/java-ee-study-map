package com.aura.blog.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class AddBlogRequest {
    @NotNull(message = "作者不能为空")
    private Integer userId;

    @NotBlank(message = "标题不能为空")
    @Length(max = 20, message = "标题不能超过20")
    private String title;

    @NotBlank(message = "内容不能为空")
    private String content;
}

package com.aura.blog.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "更新用户请求对象")
public class UpdateUserRequest {
    
    @NotNull(message = "用户ID不能为空")
    @Schema(description = "用户ID")
    private Integer id;

    @Schema(description = "用户名", example = "李四")
    private String userName;

    @Schema(description = "GitHub地址", example = "https://github.com/newusername")
    private String githubUrl;
}
package com.aura.blog.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户登录响应对象
 * 用于封装用户登录成功后的响应信息
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "用户登录响应对象")
public class UserLoginResponse {
    
    @Schema(description = "用户ID")
    private Integer userId;
    
    @Schema(description = "认证令牌")
    private String token;
}
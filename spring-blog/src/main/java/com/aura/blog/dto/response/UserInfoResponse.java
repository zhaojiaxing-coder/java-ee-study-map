package com.aura.blog.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户信息响应对象
 * 用于封装用户信息的响应数据
 */
@Data
@Schema(description = "用户信息响应对象")
public class UserInfoResponse {
    
    @Schema(description = "用户ID")
    private Integer id;
    
    @Schema(description = "用户名")
    private String userName;
    
    @Schema(description = "GitHub地址")
    private String githubUrl;
}
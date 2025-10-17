package com.aura.blog.controller;

import com.aura.blog.pojo.request.AddBlogRequest;
import com.aura.blog.pojo.request.UpdateBlogRequest;
import com.aura.blog.pojo.response.BlogInfoResponse;
import com.aura.blog.pojo.response.Result;
import com.aura.blog.service.BlogService;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/blog")
public class BlogController {
    @Resource(name = "blogServiceImpl")
    private BlogService blogService;

    /**
     * 获取博客列表
     * 
     * @return 博客信息响应列表
     * @GetMapping: 映射GET请求到 /blog/getList
     */
    @GetMapping("/getList")
    public List<BlogInfoResponse> getList() {
        return blogService.getList();
    }

    /**
     * 获取博客详情
     * 
     * @param blogId 博客ID，不能为空
     * @return 博客信息响应对象
     * @GetMapping: 映射GET请求到 /blog/getBlogDetail
     * @NotNull: 参数验证注解，确保blogId不为空
     */
    @GetMapping("/getBlogDetail")
    public BlogInfoResponse getBlogDetail(@NotNull(message = "blogId 不能为null") Integer blogId) {
        log.info("查询博客详情, blogId:{}", blogId);

        return blogService.getBlogDetail(blogId);
    }

    /**
     * 添加博客
     * 
     * @param addBlogRequest 添加博客请求对象，包含博客标题、内容等信息
     * @return 操作结果
     * @PostMapping: 映射POST请求到 /blog/add
     * @Validated: 启用参数验证
     * @RequestBody: 将请求体中的JSON数据绑定到Java对象
     */
    @PostMapping("/add")
    public Result addBlog(@Validated @RequestBody AddBlogRequest addBlogRequest) {
        log.info("发布博客, request:{}", addBlogRequest);
        return Result.ok(blogService.addBlog(addBlogRequest));
    }

    /**
     * 更新博客
     * 
     * @param updateBlogRequest 更新博客请求对象，包含要更新的博客信息
     * @return 是否更新成功
     * @PostMapping: 映射POST请求到 /blog/update
     * @Validated: 启用参数验证
     * @RequestBody: 将请求体中的JSON数据绑定到Java对象
     */
    @PostMapping("/update")
    public Boolean updateBlog(@Validated @RequestBody UpdateBlogRequest updateBlogRequest) {
        log.info("修改博客, request:{}", updateBlogRequest);
        return blogService.updateBlog(updateBlogRequest);
    }

    /**
     * 删除博客（逻辑删除）
     * 
     * @param blogId 要删除的博客ID
     * @return 是否删除成功
     * @PostMapping: 映射POST请求到 /blog/delete
     */
    @PostMapping("/delete")
    public Boolean deleteBlog(@NotNull Integer blogId) {
        log.info("删除博客, blogId:{}", blogId);
        return blogService.deleteBlog(blogId);
    }


}

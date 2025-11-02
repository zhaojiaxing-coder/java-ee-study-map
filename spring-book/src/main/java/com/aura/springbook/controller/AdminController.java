package com.aura.springbook.controller;

import com.aura.springbook.common.R;
import com.aura.springbook.common.annotation.AdminRequired;
import com.aura.springbook.common.util.ResponseUtil;
import com.aura.springbook.common.exception.ResultCode;
import com.aura.springbook.model.Book;
import com.aura.springbook.model.BookCategory;
import com.aura.springbook.model.User;
import com.aura.springbook.service.AdminService;
import com.aura.springbook.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@AdminRequired
@Tag(name = "管理员接口", description = "管理员相关操作接口")
public class AdminController {

    @Autowired
    private AdminService adminService;

    /**
     * 创建图书分类
     */
    @PostMapping("/categories")
    @Operation(summary = "创建图书分类", description = "管理员创建新的图书分类")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "创建成功",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = R.class))),
            @ApiResponse(responseCode = "500", description = "系统错误")
    })
    public R<String> createCategory(@RequestBody BookCategory category) {
        try {
            boolean result = adminService.createCategory(category);
            return result ? ResponseUtil.success("分类创建成功") : ResponseUtil.fail(ResultCode.SYSTEM_ERROR, "分类创建失败");
        } catch (Exception e) {
            return ResponseUtil.fail(ResultCode.SYSTEM_ERROR, e.getMessage());
        }
    }

    /**
     * 更新图书分类
     */
    @PutMapping("/categories/{id}")
    @Operation(summary = "更新图书分类", description = "管理员更新图书分类信息")
    @Parameters({
            @Parameter(name = "id", description = "分类ID", required = true),
            @Parameter(name = "category", description = "分类信息", required = true)
    })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "更新成功"),
            @ApiResponse(responseCode = "500", description = "系统错误")
    })
    public R<String> updateCategory(@PathVariable Long id, @RequestBody BookCategory category) {
        category.setId(id);
        try {
            boolean result = adminService.updateCategory(category);
            return result ? ResponseUtil.success("分类更新成功") : ResponseUtil.fail(ResultCode.SYSTEM_ERROR, "分类更新失败");
        } catch (Exception e) {
            return ResponseUtil.fail(ResultCode.SYSTEM_ERROR, e.getMessage());
        }
    }

    /**
     * 删除图书分类
     */
    @DeleteMapping("/categories/{id}")
    @Operation(summary = "删除图书分类", description = "管理员删除图书分类")
    @Parameter(name = "id", description = "分类ID", required = true)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "删除成功"),
            @ApiResponse(responseCode = "500", description = "系统错误")
    })
    public R<String> deleteCategory(@PathVariable Long id) {
        try {
            boolean result = adminService.deleteCategory(id);
            return result ? ResponseUtil.success("分类删除成功") : ResponseUtil.fail(ResultCode.SYSTEM_ERROR, "分类删除失败，可能该分类下还有图书");
        } catch (Exception e) {
            return ResponseUtil.fail(ResultCode.SYSTEM_ERROR, e.getMessage());
        }
    }

    /**
     * 获取所有图书分类
     */
    @GetMapping("/categories")
    @Operation(summary = "获取所有图书分类", description = "管理员获取所有图书分类列表")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "查询成功"),
            @ApiResponse(responseCode = "500", description = "系统错误")
    })
    public R<List<BookCategory>> getAllCategories() {
        List<BookCategory> categories = adminService.getAllCategories();
        return ResponseUtil.success(categories);
    }

    /**
     * 创建图书
     */
    @PostMapping("/books")
    @Operation(summary = "创建图书", description = "管理员创建新的图书")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "创建成功"),
            @ApiResponse(responseCode = "500", description = "系统错误")
    })
    public R<String> createBook(@RequestBody Book book) {
        try {
            boolean result = adminService.createBook(book);
            return result ? ResponseUtil.success("图书创建成功") : ResponseUtil.fail(ResultCode.SYSTEM_ERROR, "图书创建失败");
        } catch (Exception e) {
            return ResponseUtil.fail(ResultCode.SYSTEM_ERROR, e.getMessage());
        }
    }

    /**
     * 更新图书
     */
    @PutMapping("/books/{id}")
    @Operation(summary = "更新图书", description = "管理员更新图书信息")
    @Parameters({
            @Parameter(name = "id", description = "图书ID", required = true),
            @Parameter(name = "book", description = "图书信息", required = true)
    })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "更新成功"),
            @ApiResponse(responseCode = "500", description = "系统错误")
    })
    public R<String> updateBook(@PathVariable Long id, @RequestBody Book book) {
        book.setId(id);
        try {
            boolean result = adminService.updateBook(book);
            return result ? ResponseUtil.success("图书更新成功") : ResponseUtil.fail(ResultCode.SYSTEM_ERROR, "图书更新失败");
        } catch (Exception e) {
            return ResponseUtil.fail(ResultCode.SYSTEM_ERROR, e.getMessage());
        }
    }

    /**
     * 删除图书
     */
    @DeleteMapping("/books/{id}")
    @Operation(summary = "删除图书", description = "管理员删除图书")
    @Parameter(name = "id", description = "图书ID", required = true)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "删除成功"),
            @ApiResponse(responseCode = "500", description = "系统错误")
    })
    public R<String> deleteBook(@PathVariable Long id) {
        try {
            boolean result = adminService.deleteBook(id);
            return result ? ResponseUtil.success("图书删除成功") : ResponseUtil.fail(ResultCode.SYSTEM_ERROR, "图书删除失败，可能还有未归还的借阅记录");
        } catch (Exception e) {
            return ResponseUtil.fail(ResultCode.SYSTEM_ERROR, e.getMessage());
        }
    }

    /**
     * 更新图书库存
     */
    @PutMapping("/books/{id}/stock")
    @Operation(summary = "更新图书库存", description = "管理员更新图书库存数量")
    @Parameters({
            @Parameter(name = "id", description = "图书ID", required = true),
            @Parameter(name = "stock", description = "库存数量", required = true)
    })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "更新成功"),
            @ApiResponse(responseCode = "400", description = "参数错误"),
            @ApiResponse(responseCode = "500", description = "系统错误")
    })
    public R<String> updateBookStock(@PathVariable Long id, @RequestParam int stock) {
        if (stock < 0) {
            return ResponseUtil.paramError("库存不能为负数");
        }

        try {
            boolean result = adminService.updateBookStock(id, stock);
            return result ? ResponseUtil.success("库存更新成功") : ResponseUtil.fail(ResultCode.SYSTEM_ERROR, "库存更新失败");
        } catch (Exception e) {
            return ResponseUtil.fail(ResultCode.SYSTEM_ERROR, e.getMessage());
        }
    }

    /**
     * 获取所有用户
     */
    @GetMapping("/users")
    @Operation(summary = "获取所有用户", description = "管理员获取所有用户列表")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "查询成功"),
            @ApiResponse(responseCode = "500", description = "系统错误")
    })
    public R<List<User>> getAllUsers() {
        List<User> users = adminService.getAllUsers();
        return ResponseUtil.success(users);
    }

    /**
     * 更新用户角色
     */
    @PutMapping("/users/{id}/role")
    @Operation(summary = "更新用户角色", description = "管理员更新用户角色（普通用户/管理员）")
    @Parameters({
            @Parameter(name = "id", description = "用户ID", required = true),
            @Parameter(name = "role", description = "用户角色（USER/ADMIN）", required = true)
    })
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "更新成功"),
            @ApiResponse(responseCode = "500", description = "系统错误")
    })
    public R<String> updateUserRole(@PathVariable Long id, @RequestParam String role) {
        try {
            boolean result = adminService.updateUserRole(id, role);
            return result ? ResponseUtil.success("用户角色更新成功") : ResponseUtil.fail(ResultCode.SYSTEM_ERROR, "用户角色更新失败");
        } catch (Exception e) {
            return ResponseUtil.fail(ResultCode.SYSTEM_ERROR, e.getMessage());
        }
    }
}
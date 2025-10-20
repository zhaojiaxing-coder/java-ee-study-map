package com.aura.springbook.controller;

import com.aura.springbook.common.R;
import com.aura.springbook.common.util.PageUtil;
import com.aura.springbook.common.util.ResponseUtil;
import com.aura.springbook.model.Book;
import com.aura.springbook.model.BookCategory;
import com.aura.springbook.model.vo.BookVO;
import com.aura.springbook.service.BookCategoryService;
import com.aura.springbook.service.BookService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/books")
public class BookController {
    
    @Autowired
    private BookService bookService;
    
    @Autowired
    private BookCategoryService bookCategoryService;
    
    /**
     * 查询所有图书（分页）
     */
    @GetMapping
    public R<IPage<Book>> getBooksByPage(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        // 验证分页参数
        if (!PageUtil.validatePageParams(page, size)) {
            return ResponseUtil.paramError("分页参数不合法");
        }
        
        page = PageUtil.getDefaultPage(page);
        size = PageUtil.getDefaultSize(size);
        
        IPage<Book> books = bookService.getBooksByPage(page, size);
        return ResponseUtil.success(books);
    }
    
    /**
     * 按分类查询图书（分页）
     */
    @GetMapping("/category/{cid}")
    public R<IPage<Book>> getBooksByCategory(
            @PathVariable Long cid,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        // 验证分页参数
        if (!PageUtil.validatePageParams(page, size)) {
            return ResponseUtil.paramError("分页参数不合法");
        }
        
        page = PageUtil.getDefaultPage(page);
        size = PageUtil.getDefaultSize(size);
        
        IPage<Book> books = bookService.getBooksByCategory(cid, page, size);
        return ResponseUtil.success(books);
    }
    
    /**
     * 按关键词搜索图书
     */
    @GetMapping("/search")
    public R<IPage<Book>> searchBooks(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        // 验证分页参数
        if (!PageUtil.validatePageParams(page, size)) {
            return ResponseUtil.paramError("分页参数不合法");
        }
        
        page = PageUtil.getDefaultPage(page);
        size = PageUtil.getDefaultSize(size);
        
        IPage<Book> books = bookService.searchBooks(keyword, page, size);
        return ResponseUtil.success(books);
    }
    
    /**
     * 查询单本图书详情
     */
    @GetMapping("/{id}")
    public R<BookVO> getBookDetail(@PathVariable Long id) {
        Book book = bookService.getBookDetail(id);
        if (book != null) {
            // 转换为VO对象，包含分类名称
            BookVO bookVO = new BookVO();
            BeanUtils.copyProperties(book, bookVO);
            
            // 获取分类名称
            BookCategory category = bookCategoryService.getCategoryById(book.getCategoryId());
            if (category != null) {
                bookVO.setCategoryName(category.getName());
            }
            
            return ResponseUtil.success(bookVO);
        } else {
            return ResponseUtil.notFound();
        }
    }
}
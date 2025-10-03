package com.itheima.book.controller;

import com.itheima.book.pojo.Books;
import com.itheima.book.pojo.PageResult;
import com.itheima.book.pojo.Result;
import com.itheima.book.service.BooksService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

/**
 * TODO
 *
 * @author lusu
 * @date 2025/7/3
 */
@Slf4j
@RestController
@RequestMapping("books")
public class BooksController {

    @Autowired
    private BooksService booksService;

    @GetMapping("findPage")
    public PageResult list(@RequestParam(required = false) String title,
                                  @RequestParam(required = false) String author,
                                  @RequestParam(required = false) LocalDate publishDate,
                                  @RequestParam(defaultValue = "1") Integer page,
                                  @RequestParam(defaultValue = "5") Integer size) {
        return booksService.findPage(title, author, publishDate, page, size);
    }

    @PostMapping("add")
    public Result add(@RequestBody Books books){
        if (books == null){
            return Result.error("参数错误");
        }
        else{
            log.info("添加图书：{}", books);
            if (booksService.add(books)){
                return Result.success();
            }
            return Result.error("添加失败！");
        }

    }
}

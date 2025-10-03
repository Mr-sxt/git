package com.itheima.book.service;

import com.itheima.book.pojo.Books;
import com.itheima.book.pojo.PageResult;

import java.time.LocalDate;

/**
 * TODO
 *
 * @author lusu
 * @date 2025/7/3
 */
public interface BooksService {

    PageResult findPage(String title, String author, LocalDate publishDate, Integer page, Integer pageSize);

    boolean add(Books books);


}

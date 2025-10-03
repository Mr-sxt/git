package com.itheima.book.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.github.pagehelper.Page;
import com.itheima.book.pojo.Books;
import org.apache.ibatis.annotations.Mapper;

import java.awt.print.Book;
import java.time.LocalDate;
import java.util.List;

/**
 * TODO
 *
 * @author lusu
 * @date 2025/7/3
 */
@Mapper
public interface BooksMapper extends BaseMapper<Books> {

    List<Books> list(String title, String author, LocalDate publishDate);
    boolean add(Books books);
}

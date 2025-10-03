package com.itheima.book.service;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.book.mapper.BooksMapper;
import com.itheima.book.pojo.Books;
import com.itheima.book.pojo.PageResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * TODO
 *
 * @author lusu
 * @date 2025/7/3
 */
@Service
public class BooksServiceImpl implements BooksService {

    @Autowired
    private BooksMapper booksMapper;

    @Override
    public PageResult findPage(String title, String author, LocalDate publishDate, Integer page, Integer pageSize) {
        PageHelper.startPage(page, pageSize);

        List<Books> list = booksMapper.list(title, author, publishDate);
        Page<Books> p = (Page<Books>) list;

        return new PageResult(p.getTotal(), p.getResult());
    }

    @Override
    public boolean add(Books books) {
        return booksMapper.add(books);
    }

    public List<Books> list(){
        return booksMapper.selectList(null);

    }
}

package com.itheima.book;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.itheima.book.mapper.BooksMapper;
import com.itheima.book.pojo.Books;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class BooksTest {
    @Autowired
    private BooksMapper booksMapper;

    @Test
    public void listTest(){
//        QueryWrapper<Books> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("id",1);
//        List<Books> list = booksMapper.selectList(queryWrapper);
        booksMapper.insert(new Books(null,"测试","测试","2025-07-03","123456"));
//        System.out.println(list);
    }
}

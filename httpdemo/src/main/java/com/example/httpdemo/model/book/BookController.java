package com.example.httpdemo.model.book;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/book")
public class BookController
{
    @Autowired
    private BookRepository bookRepository;

    // TODO soon :)
}

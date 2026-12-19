package com.example.httpdemo.author;

import com.example.httpdemo.book.BookController;
import com.example.httpdemo.book.BookDTO;
import com.example.httpdemo.book.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = AuthorController.BASE_PATH)
public class AuthorBookController
{
    @Autowired
    private BookService bookService;

    @GetMapping(path = "/{authorId}" + BookController.BASE_PATH)
    @ResponseStatus(HttpStatus.OK)
    public List<BookDTO> getBooksByAuthorId(@PathVariable Long authorId)
    {
        return bookService.getAllByAuthorId(authorId);
    }
}

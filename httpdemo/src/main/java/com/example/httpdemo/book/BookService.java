package com.example.httpdemo.book;

import com.example.httpdemo.author.Author;
import com.example.httpdemo.author.AuthorService;
import com.example.httpdemo.service.MainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.List;

@Service
public class BookService
{
    @Autowired
    private MainService mainService;
    @Autowired
    private AuthorService authorService;
    @Autowired
    private BookRepository bookRepository;

    public URI createBook(Long authorId, Book book)
    {
        Author author = authorService.findAuthorById(authorId);
        author.getBooks().add(book);
        return mainService.getLocation(bookRepository.save(book));
    }

    public List<Book> findByAuthorId(Long authorId)
    {
        return bookRepository.findByAuthorId(authorId);
    }
}

package com.example.httpdemo.book;

import com.example.httpdemo.author.AuthorController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class BookController
{
    public static final String BASE_PATH = "/books";

    @Autowired
    private BookService bookService;

    @PostMapping(path = BASE_PATH)
    public ResponseEntity<Void> createBook(@RequestBody BookDTO bookDto)
    {
        return ResponseEntity.created(bookService.create(bookDto)).build();
    }

    @GetMapping(path = BASE_PATH + "/{id}")
    @ResponseStatus(HttpStatus.OK)
    public BookDTO getById(@PathVariable Long id)
    {
        return bookService.getById(id);
    }

    @GetMapping(path = BASE_PATH)
    @ResponseStatus(HttpStatus.OK)
    public List<BookDTO> getAll()
    {
        return bookService.getAll();
    }

    @GetMapping(path = AuthorController.BASE_PATH + "/{authorId}" + BASE_PATH)
    @ResponseStatus(HttpStatus.OK)
    public List<BookDTO> getBooksByAuthorId(@PathVariable Long authorId)
    {
        return bookService.getAllByAuthorId(authorId);
    }

    @PutMapping(path = BASE_PATH + "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void update(@PathVariable Long id, @RequestBody BookDTO bookDto)
    {
        bookService.update(id, bookDto);
    }

    @DeleteMapping(path = BASE_PATH + "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(@PathVariable Long id)
    {
        bookService.delete(id);
    }
}

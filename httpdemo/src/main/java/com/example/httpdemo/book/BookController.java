package com.example.httpdemo.book;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static com.example.httpdemo.book.BookController.BASE_PATH;

@RestController
@RequestMapping(path = BASE_PATH)
public class BookController
{
    public static final String BASE_PATH = "/books";

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<Void> createBook(@RequestBody BookDTO bookDto)
    {
        return ResponseEntity
                .created(bookService.create(bookDto))
                .build();
    }

    @PostMapping("asynchronous")
    public ResponseEntity<CompletableFuture<BookDTO>> createBookButAsynchronous(@RequestBody BookDTO bookDto)
    {
        return ResponseEntity
                .accepted()
                .location(bookService.createAsynchronous(bookDto))
                .build();
    }

    @GetMapping(path = "/{id}")
    @ResponseStatus(HttpStatus.OK)
    public BookDTO getById(@PathVariable Long id)
    {
        return bookService.getById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<BookDTO> getAll()
    {
        return bookService.getAll();
    }

    @PutMapping(path = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void update(@PathVariable Long id, @RequestBody BookDTO bookDto)
    {
        bookService.update(id, bookDto);
    }

    @DeleteMapping(path = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(@PathVariable Long id)
    {
        bookService.delete(id);
    }
}

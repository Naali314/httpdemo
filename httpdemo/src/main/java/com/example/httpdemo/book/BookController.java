package com.example.httpdemo.book;

import com.example.httpdemo.author.AuthorController;
import org.springframework.beans.factory.annotation.Autowired;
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
    public ResponseEntity<BookDTO> getById(@PathVariable Long id)
    {
        return ResponseEntity.ok().body(bookService.getById(id));
    }

    @GetMapping(path = BASE_PATH)
    public ResponseEntity<List<BookDTO>> getAll()
    {
        return ResponseEntity.ok().body(bookService.getAll());
    }

    @GetMapping(path = AuthorController.BASE_PATH + "/{authorId}" + BASE_PATH)
    public ResponseEntity<List<BookDTO>> getBooksByAuthorId(@PathVariable Long authorId)
    {
        return ResponseEntity.ok().body(bookService.getAllByAuthorId(authorId));
    }

    @PutMapping(path = BASE_PATH + "/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody BookDTO bookDto)
    {
        bookService.update(id, bookDto);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping(path = BASE_PATH + "/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id)
    {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

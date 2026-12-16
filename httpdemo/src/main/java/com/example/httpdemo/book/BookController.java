package com.example.httpdemo.book;

import com.example.httpdemo.author.AuthorController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = AuthorController.BASE_PATH + "/{authorId}" + BookController.BASE_PATH)
public class BookController
{
    public static final String BASE_PATH = "/books";

    @Autowired
    private BookService bookService;

//    @PostMapping
//    public ResponseEntity<Void> createAuthor(@RequestBody Author author)
//    {
//        // POST steht für die Erstellung von Entitäten
//        // Beispiel: POST http://localhost:8080/author
//        String name = author.getName();
//        if (authorService.authorExistsWithName(name))
//        {
//            throw new ResourceExistsException(name);
//        }
//        return ResponseEntity.created(authorService.createAuthor(author)).build();  // Gib den Status 201 CREATED zurück
//    }

    @GetMapping
    public ResponseEntity<List<Book>> getBooksOfAuthor()
    {
        return ResponseEntity.ok().body(bookService.findByAuthorId(1L));
    }
}

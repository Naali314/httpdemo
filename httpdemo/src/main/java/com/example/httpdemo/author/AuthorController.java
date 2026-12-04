package com.example.httpdemo.author;

import com.example.httpdemo.MainService;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Validated
@RestController
@RequestMapping(path = "/author")
public class AuthorController
{
    @Autowired
    private MainService mainService;

    @Autowired
    private AuthorRepository authorRepository;

    @PostMapping
    public ResponseEntity<Void> createAuthor(@RequestBody Author author)
    {
        // POST steht für die Erstellung von Entitäten
        // Beispiel: POST http://localhost:8080/author
        authorRepository.save(author);                      // speichere die Resource, die im Request-Body angegeben ist
        URI location = getLocation(author);                 // hole die URL, unter der die Resource dann gefunden werden kann
        return ResponseEntity.created(location).build();    // Gib den Status 201 CREATED zurück
    }

    private URI getLocation(Author author)
    {
        return ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(author.getId())
                .toUri();
    }

    @GetMapping
    public ResponseEntity<?> getAuthors(@RequestParam
                                        @Min(value = 0, message = "Parameter 'page' is too small")
                                        int page,                                                   // Nummer der zu ladenden Seite (0 ist die erste Seite)
                                        @RequestParam
                                        @Min(value = 1, message = "Parameter 'size' is too small")
                                        int size,                                                   // Gewünschte Größe der Seite
                                        @RequestParam
                                        String sortProperty,                                        // Feld nach dem sortiert werden soll
                                        @RequestParam(defaultValue = "asc")
                                        String sortDirection,                                       // Sortierrichtung: asc -> aufsteigend, desc -> absteigend
                                        @RequestParam(required = false)
                                        String name                                                 // Filterung nach Namen
    )
    {
        // GET steht für Lese-Zugriffe
        // Beispiel: GET http://localhost:8080/author?page=1&size=5&sortProperty=name&sortDirection=desc&name=Max
        List<Sort.Order> sortOrders = new ArrayList<>();
        final Sort.Direction determinedSortDirection = mainService.getSortDirection(sortDirection);
        sortOrders.add(new Sort.Order(determinedSortDirection, sortProperty));

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortOrders));
        Page<Author> authors = authorRepository.findAll(mainService.hasNameLike(name), pageable);      // hole alle passenden sortierten Entitäten

        return ResponseEntity.ok().body(authors);                       // gib alles gefundene mit 200 OK zurück
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Author> getAuthorById(@PathVariable Integer id)
    {
        // GET kann zusammen mit einem Parameter verwendet werden, um eine spezifische Resource abzufragen
        // Beispiel: GET http://localhost:8080/author/1
        Optional<Author> author = authorRepository.findById(id);    // suche nur die Resource mit der gegebenen ID
        return author.map(value -> ResponseEntity.ok().body(value)) // gib sie mit 200 OK zurück
                .orElse(ResponseEntity.notFound().build());         // oder wenn sie nicht existiert, 404 NOT FOUND
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<Void> replaceAuthor(@RequestBody Author newAuthor, @PathVariable Integer id)
    {
        // PUT steht für Updates. Das Prinzip besagt meist:
        // Ich kenne diese Resource mit der gegebenen ID. Aktualisiere sie mit der kompletten Resource, die ich im Request-Body angebe
        // Dies überschreibt (normalerweise) die bisherige Resource komplett.
        // Beispiel: PUT  http://localhost:8080/author/1
        Optional<Author> authorOpt = authorRepository.findById(id); // finde die Resource hinter der gegebenen ID
        if (authorOpt.isPresent())
        {
            Author author = authorOpt.get();
            author.setName(newAuthor.getName());        // aktualisiere alle Attribute der gefundenen Resource mit der im Request-Body
            authorRepository.save(author);              // Speichere die aktualisierte Resource
            return ResponseEntity.noContent().build();  // Gib 204 NO CONTENT zurück ("alles klar, es gibt nichts zu erzählen")
        }                                               // man kann die Resource nochmal an den Aufrufer zurückgeben, wenn es sinnvoll ist.
        else
        {
            return ResponseEntity.notFound().build();   // ansonsten 404 NOT FOUND
        }                                               // man kann die Resource einfach erstellen, wenn sie noch nicht existiert
        // und man dafür sorgen kann, dass sie an der gegebenen URL zu finden sein wird (siehe POST)
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Integer id)
    {
        // DELETE steht für Löschung.
        // Beispiel: DELETE  http://localhost:8080/author/1
        Optional<Author> authorOpt = authorRepository.findById(id); // finden
        if (authorOpt.isPresent())
        {
            authorRepository.delete(authorOpt.get());               // löschen
            return ResponseEntity.noContent().build();              // 204 NO CONTENT ist üblich
        }
        else
        {
            return ResponseEntity.notFound().build();               // bzw. 404 NOT FOUND
        }
    }
}

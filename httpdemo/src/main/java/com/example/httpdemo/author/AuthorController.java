package com.example.httpdemo.author;

import com.example.httpdemo.exception.ResourceExistsException;
import com.example.httpdemo.service.MainService;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static com.example.httpdemo.author.AuthorController.BASE_PATH;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import static org.springframework.http.MediaType.TEXT_HTML_VALUE;

@Validated
@RestController
@RequestMapping(path = BASE_PATH)
public class AuthorController
{
    public static final String BASE_PATH = "/authors";
    @Autowired
    private MainService mainService;
    @Autowired
    private AuthorService authorService;

    @PostMapping
    public ResponseEntity<Void> createAuthor(@RequestBody Author author)
    {
        // POST steht für die Erstellung von Entitäten
        // Beispiel: POST http://localhost:8080/author
        String name = author.getName();
        if (authorService.authorExistsWithName(name))
        {
            throw new ResourceExistsException(name);
        }
        return ResponseEntity.created(authorService.createAuthor(author)).build();  // Gib den Status 201 CREATED zurück
    }

    @GetMapping
    // Note: ResponseEntity für GET Requests ist oft unnötig, ich find aber das Streamlining besser ("überall" statt "hier und da nicht")
    public ResponseEntity<Page<Author>> getAuthors(@RequestParam(defaultValue = "0")
                                                   @Min(value = 0, message = "Parameter 'page' is too small")
                                                   int page,                                                   // Nummer der zu ladenden Seite (0 ist die erste Seite)
                                                   @RequestParam(defaultValue = "10")
                                                   @Min(value = 1, message = "Parameter 'size' is too small")
                                                   int size,                                                   // Gewünschte Größe der Seite
                                                   @RequestParam(defaultValue = "id")
                                                   String sortProperty,                                        // Feld nach dem sortiert werden soll
                                                   @RequestParam(defaultValue = "asc")
                                                   String sortDirection,                                       // Sortierrichtung: asc -> aufsteigend, desc -> absteigend
                                                   @RequestParam(required = false)
                                                   String name,                                                // Filterung nach Namen
                                                   @RequestParam(required = false)
                                                   String id
    )
    {
        // GET steht für Lese-Zugriffe
        // Beispiel: GET http://localhost:8080/author?page=1&size=5&sortProperty=name&sortDirection=desc&name=Max&id=123
        List<Sort.Order> sortOrders = new ArrayList<>();
        final Sort.Direction determinedSortDirection = mainService.getSortDirectionOrDefaultAsc(sortDirection);
        sortOrders.add(new Sort.Order(determinedSortDirection, sortProperty));
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortOrders));

        Page<Author> authors = authorService.findAuthors(name, pageable);       // hole alle passenden sortierten Entitäten

        return ResponseEntity.ok().body(authors);                               // gib alles gefundene mit 200 OK zurück
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<EntityModel<Author>> getAuthorById(@PathVariable Long id)
    {
        // GET kann zusammen mit einem Parameter verwendet werden, um eine spezifische Ressource abzufragen
        // Beispiel: GET http://localhost:8080/author/1
        Link selfLink = linkTo(methodOn(AuthorController.class).getAuthorById(id)).withSelfRel();   // einfacher HATEOAS Link auf sich selbst
        EntityModel<Author> model = EntityModel.of(authorService.findAuthorById(id),
                selfLink);
        return ResponseEntity.ok().body(model);   // suche nur die Ressource mit der gegebenen ID
    }

    @GetMapping(path = "/{id}", produces = TEXT_HTML_VALUE)
    public ResponseEntity<?> getAuthorByIdButItsHtml(@PathVariable Long id)
    {
        // Proof of Concept: der selbe Endpunkt kann für verschiedene Repräsentationsformate anders implementiert werden
        return ResponseEntity.ok().body("läuft");
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<Void> updateAuthor(@PathVariable Long id, @RequestBody Author updateDTO)
    {
        // PUT steht für Updates. Das Prinzip besagt meist:
        // Ich kenne diese Ressource mit der gegebenen ID. Aktualisiere sie mit der kompletten Ressource, die ich im Request-Body angebe
        // Dies überschreibt (normalerweise) die bisherige Ressource komplett.
        // Beispiel: PUT  http://localhost:8080/author/1
        authorService.updateAuthor(id, updateDTO);  // Aktualisiere die Ressource
        return ResponseEntity.noContent().build();  // Gib 204 NO CONTENT zurück ("alles klar, es gibt sonst nichts zu berichten")
        // man könnte die Ressource nochmal an den Aufrufer zurückgeben, wenn es sinnvoll ist.
        // man kann die Ressource auch einfach erstellen, wenn sie noch nicht existiert und man dafür sorgen kann,
        // dass sie an der gegebenen URL zu finden sein wird (siehe POST)
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id)
    {
        // DELETE steht für Löschung.
        // Beispiel: DELETE  http://localhost:8080/author/1
        authorService.deleteAuthor(id);             // löschen
        return ResponseEntity.noContent().build();  // 204 NO CONTENT ist üblich
    }
}

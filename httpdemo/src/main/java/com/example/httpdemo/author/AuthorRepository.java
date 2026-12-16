package com.example.httpdemo.author;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.Collection;

public interface AuthorRepository extends JpaRepository<Author, Integer>, JpaSpecificationExecutor<Author>
{
    // (Crud-)Repositories liefern automatisch die Standardmethoden für
    // C - Create / Erstellung
    // R - Read / Lesen
    // U - Update / Aktualisierung
    // D - Delete / Löschung
    // von Entitäten
    // siehe Klasse CrudRepository

    boolean existsByName(String name);

    @Query("SELECT a FROM Author a WHERE a.name LIKE %:name% and a.id > 2")
    Page<Author> findOldAuthorsWithName(String name, Pageable pageable);

    @Query(value = "SELECT * FROM Author a WHERE a.name LIKE %:name% and a.id > 2", nativeQuery = true)
    Page<Author> findOldAuthorsWithNameButNativeQuery(String name, Pageable pageable);

    Page<Author> findByNameInOrderByIdDesc(Collection<String> names, Pageable pageable);

    Page<Author> findByNameNot(String name, Pageable pageable);

    Page<Author> findByNameIn(Collection<String> names, Pageable pageable);

    Page<Author> findByNameNotIn(Collection<String> names, Pageable pageable);

    Page<Author> findByNameLike(String name, Pageable pageable);            // für diese LIKE Suche müssen % manuell gesetzt werden

    Page<Author> findByNameLikeIgnoreCase(String name, Pageable pageable);  // Groß-/Kleinschreibung ignorieren (funzt natürlich auch mit Containing)

    Page<Author> findByNameContaining(String name, Pageable pageable);      // LIKE Suche, die die % automatisch an Start und Ende setzt

    Page<Author> findByNameStartingWith(String suffix, Pageable pageable);  // setzt % nur am Start

    Page<Author> findByNameEndingWith(String suffix, Pageable pageable);    // setzt % nur am Ende

    Page<Author> findByCreatedAtAfter(LocalDateTime date, Pageable pageable);

    Page<Author> findByUpdatedAtBeforeOrderById(LocalDateTime date, Pageable pageable);
    // mehr Stuff gibt's unter https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
}

/*
    Notiz an mich: in JDBC könnte man Statements (gewöhnliche) wie folgt parametrisiert aufbauen:
    "SELECT * FROM entity WHERE name LIKE '" + someParam + "'"
    Und das ist böse! der vom Nutzer eingehende Parameter könnte zur SQL Injection ausgenutzt werden, weil der Param
    1 zu 1 in die Query eingebaut wird, inklusive Formatierung

    Bei PreparedStatement ist das okay, da benutzt man eh Platzhalter für, die verhindern das Problem.
 */
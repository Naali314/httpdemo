package com.example.httpdemo.author;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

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
}

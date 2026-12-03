package com.example.httpdemo.model.author;

import org.springframework.data.repository.CrudRepository;

public interface AuthorRepository extends CrudRepository<Author, Integer>
{
    // (Crud-)Repositories liefern automatisch die Standardmethoden für
    // C - Create / Erstellung
    // R - Read / Lesen
    // U - Update / Aktualisierung
    // D - Delete / Löschung
    // von Entitäten
    // siehe Klasse CrudRepository
}

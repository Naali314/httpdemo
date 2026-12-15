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

/*
    Notiz an mich: in JDBC könnte man Statements wie folgt parametrisiert aufbauen:
    "SELECT * FROM entity WHERE name LIKE '" + someParam + "'"
    Und das ist böse! der vom Nutzer eingehende Parameter könnte zur SQL Injection ausgenutzt werden, weil der Param
    1 zu 1 in die Query eingebaut wird, inklusive Formatierung
 */
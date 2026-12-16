package com.example.httpdemo.author;

import com.example.httpdemo.AuditedBaseEntity;
import com.example.httpdemo.book.Book;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Author extends AuditedBaseEntity
{
    @Column(unique = true, nullable = false)
    // man könnte es auch an der Klasse angeben und einen Namen mitgeben, solange es nur ein UK
    // ist, finde ich das so aber besser - trotz autogeneriertem UK-Namen
    private String name;

    @JsonBackReference  // verhindert infinite Rekursion beim Serializen von JSON
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)    // alle Operationen auf einen Autor werden an seine Bücher propagiert
    private List<Book> books;

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public List<Book> getBooks()
    {
        return books;
    }

    public void setBooks(List<Book> books)
    {
        this.books = books;
    }

    public Author update(Author authorDTO)
    {
        this.setName(authorDTO.getName());
        return this;
    }
}
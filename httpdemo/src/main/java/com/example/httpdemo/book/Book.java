package com.example.httpdemo.book;

import com.example.httpdemo.AuditedBaseEntity;
import com.example.httpdemo.author.Author;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
public class Book extends AuditedBaseEntity
{
    private String title;

    @JsonManagedReference   // verhindert infinite Rekursion beim Serializen von JSON
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id") /* mit der Annotation steuert man den spezifisch gewünschten Namen der entstehenden Spalte für den FK */
    private Author author;

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public Author getAuthor()
    {
        return author;
    }

    public void setAuthor(Author author)
    {
        this.author = author;
    }
}
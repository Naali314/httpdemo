package com.example.httpdemo.author;

import jakarta.persistence.*;

@Entity
public class Author
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    // man könnte es auch an der Klasse angeben und einen Namen mitgeben, solange es nur ein UK
    // ist, finde ich das so aber besser - trotz autogeneriertem UK-Namen
    private String name;

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public Author update(AuthorDTO authorDTO)
    {
        this.name = authorDTO.name();
        return this;
    }
}
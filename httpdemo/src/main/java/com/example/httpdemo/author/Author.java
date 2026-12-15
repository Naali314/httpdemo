package com.example.httpdemo.author;

import com.example.httpdemo.AuditedBaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Author extends AuditedBaseEntity
{
    @Column(unique = true, nullable = false)
    // man könnte es auch an der Klasse angeben und einen Namen mitgeben, solange es nur ein UK
    // ist, finde ich das so aber besser - trotz autogeneriertem UK-Namen
    private String name;

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public Author update(Author authorDTO)
    {
        this.setName(authorDTO.getName());
        return this;
    }
}
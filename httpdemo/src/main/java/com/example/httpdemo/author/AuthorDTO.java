package com.example.httpdemo.author;

// DTO (Data Transfer Object) Klasse, die nur die Felder enthalten soll, die bei einem Update nötig sind.
public record AuthorDTO(String name)
{
    // Es reicht hier schon, record zu nutzen.
    // Wir erstellen das DTO wenn nötig, reichen es soweit nötig rum und vergessen es dann wieder
}

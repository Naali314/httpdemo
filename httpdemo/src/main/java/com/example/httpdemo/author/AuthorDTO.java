package com.example.httpdemo.author;

// DTO (Data Transfer Object) Klasse, die nur die Felder enthalten soll, die bei einem Create/Update nötig sind.
public record AuthorDTO(String name)
{
    // Es reicht hier schon, record zu nutzen.
    // Wir erstellen das DTO wenn nötig, reichen es soweit nötig rum und vergessen es dann wieder
    // man könnte auch separate DTOs für Requests und Responses machen
    // (macht besonders wenn man vom Client gewisse Felder nicht erwartet / erwarten kann
    // bzw. spezielle Felder in der Antwort mitschicken bzw. auslassen will)
}

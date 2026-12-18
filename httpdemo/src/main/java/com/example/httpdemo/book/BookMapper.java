package com.example.httpdemo.book;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookMapper
{
    @Mapping(source = "authorId", target = "author.id")
    Book toEntity(BookDTO bookDTO);

    @Mapping(source = "author.id", target = "authorId")
    BookDTO toDto(Book book);
}

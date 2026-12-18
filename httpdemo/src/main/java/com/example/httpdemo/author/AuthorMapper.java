package com.example.httpdemo.author;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthorMapper
{
    AuthorDTO entityToDto(Author author);

    Author dtoToEntity(AuthorDTO authorDTO);
}

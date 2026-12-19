package com.example.httpdemo.author;

import com.example.httpdemo.exception.ResourceExistsException;
import com.example.httpdemo.exception.ResourceNotFoundException;
import com.example.httpdemo.service.MainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.net.URI;

@Service
public class AuthorService
{
    public final static String RESOURCE_NOT_FOUND_BY_ID_EXCEPTION_MESSAGE = "The author with id %d could not be found.";
    public final static String RESOURCE_EXISTS_BY_NAME_EXCEPTION_MESSAGE = "The author with the name %s already exists.";

    @Autowired
    private AuthorMapper mapper;
    @Autowired
    private MainService mainService;
    @Autowired
    private AuthorRepository authorRepository;

    public URI create(AuthorDTO authorDto)
    {
        if (existsByName(authorDto.name()))
        {
            throw new ResourceExistsException(String.format(RESOURCE_EXISTS_BY_NAME_EXCEPTION_MESSAGE, authorDto.name()));
        }
        Author author = mapper.dtoToEntity(authorDto);
        return mainService.getLocation(authorRepository.save(author));  // speichere die Resource, die im Request-Body angegeben ist
    }

    private boolean existsByName(String name)
    {
        return authorRepository.existsByName(name);
    }

    public boolean existsById(Long id)
    {
        return authorRepository.existsById(id);
    }

    public AuthorDTO getById(Long id)
    {
        return mapper.entityToDto(findById(id));
    }

    public Page<AuthorDTO> getAll(String name, Pageable pageable)
    {
        return authorRepository.findAll(mainService.hasNameLike(name), pageable)
                .map(author -> mapper.entityToDto(author));
    }

    public Author findById(Long id)
    {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(RESOURCE_NOT_FOUND_BY_ID_EXCEPTION_MESSAGE, id)));
    }

    public void update(Long id, AuthorDTO authorDto)
    {
        if (existsByName(authorDto.name()))
        {
            throw new ResourceExistsException(String.format(RESOURCE_EXISTS_BY_NAME_EXCEPTION_MESSAGE, authorDto.name()));
        }
        Author authorToUpdate = findById(id);
        Author updatedAuthor = mergeWithDto(authorToUpdate, authorDto);
        authorRepository.save(updatedAuthor);
    }

    private Author mergeWithDto(Author authorToUpdate, AuthorDTO authorDto)
    {
        authorToUpdate.setName(authorDto.name());
        return authorToUpdate;
    }

    public void delete(Long id)
    {
        Author authorToDelete = findById(id);
        authorRepository.delete(authorToDelete);
    }
}
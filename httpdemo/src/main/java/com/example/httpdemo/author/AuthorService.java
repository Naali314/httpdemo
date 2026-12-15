package com.example.httpdemo.author;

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
    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private MainService mainService;

    public URI createAuthor(Author author)
    {
        return mainService.getLocation(authorRepository.save(author));  // speichere die Resource, die im Request-Body angegeben ist
    }

    public Author findAuthorById(Integer id)
    {
        return authorRepository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }

    boolean authorExistsWithName(String name)
    {
        return authorRepository.existsByName(name);
    }

    public Page<Author> findAuthors(String name, Pageable pageable)
    {
        return authorRepository.findAll(mainService.hasNameLike(name), pageable);
    }

    public void updateAuthor(Integer id, Author authorDTO)
    {
        Author authorToUpdate = findAuthorById(id);
        Author updatedAuthor = authorToUpdate.update(authorDTO);
        authorRepository.save(updatedAuthor);
    }

    public void deleteAuthor(Integer id)
    {
        Author authorToDelete = findAuthorById(id);
        authorRepository.delete(authorToDelete);
    }
}

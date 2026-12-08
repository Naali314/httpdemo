package com.example.httpdemo.author;

import com.example.httpdemo.ResourceNotFoundException;
import com.example.httpdemo.service.MainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@Service
public class AuthorService
{
    @Autowired
    private AuthorRepository authorRepository;
    @Autowired
    private MainService mainService;

    public URI createAuthor(Author author)
    {
        authorRepository.save(author);  // speichere die Resource, die im Request-Body angegeben ist
        return getLocation(author);
    }

    private URI getLocation(Author author)
    {
        return ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(author.getId())
                .toUri();
    }

    public Author getAuthorById(Integer id)
    {
        Optional<Author> author = authorRepository.findById(id);
        return author.orElseThrow(ResourceNotFoundException::new);
    }

    public Page<Author> findAuthors(String name, Pageable pageable)
    {
        return authorRepository.findAll(mainService.hasNameLike(name), pageable);
    }

    public void updateAuthor(Integer id, AuthorDTO updateDTO)
    {
        Author authorToUpdate = getAuthorById(id);
        authorToUpdate.update(updateDTO);
        authorRepository.save(authorToUpdate);
    }

    public void deleteAuthor(Integer id)
    {
        Author authorToDelete = getAuthorById(id);
        authorRepository.delete(authorToDelete);
    }
}

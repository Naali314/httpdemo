package com.example.httpdemo.service;

import com.example.httpdemo.UnauditedBaseEntity;
import com.example.httpdemo.author.Author;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@Service
public class MainService
{
    private boolean isDescString(String sortDirection)
    {
        return "desc".equalsIgnoreCase(sortDirection);
    }

    private boolean isAscString(String sortDirection)
    {
        return "asc".equalsIgnoreCase(sortDirection);
    }

    public Sort.Direction getSortDirectionOrDefaultAsc(String sortDirection)
    {
        if (isDescString(sortDirection))
        {
            return Sort.Direction.DESC;
        }
        else
        {
            return Sort.Direction.ASC;
        }
    }

    public Sort.Direction getSortDirectionOrDefaultDesc(String sortDirection)
    {
        if (isAscString(sortDirection))
        {
            return Sort.Direction.ASC;
        }
        else
        {
            return Sort.Direction.DESC;
        }
    }

    public Specification<Author> hasNameLike(String expectedName)
    {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("name"), "%" + expectedName + "%");
    }

    public URI getLocation(UnauditedBaseEntity entity)
    {
        return ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(entity.getId())
                .toUri();
    }
}

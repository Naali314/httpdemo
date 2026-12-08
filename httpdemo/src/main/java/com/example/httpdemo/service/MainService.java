package com.example.httpdemo.service;

import com.example.httpdemo.author.Author;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class MainService
{
    public Sort.Direction getSortDirectionOrDefaultAsc(String sortDirection)
    {
        if ("desc".equalsIgnoreCase(sortDirection))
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
        if ("asc".equalsIgnoreCase(sortDirection))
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
}

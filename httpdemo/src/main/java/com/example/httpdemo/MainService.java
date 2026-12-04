package com.example.httpdemo;

import com.example.httpdemo.author.Author;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class MainService
{
    public Sort.Direction getSortDirection(String sortDirection)
    {
        final Sort.Direction determinedSortDirection;
        if (isValidSortDirection(sortDirection))
        {
            determinedSortDirection = Sort.Direction.fromString(sortDirection);
        }
        else
        {
            determinedSortDirection = Sort.Direction.ASC;
        }
        return determinedSortDirection;
    }

    private boolean isValidSortDirection(String direction)
    {
        return "asc".equalsIgnoreCase(direction) || "desc".equalsIgnoreCase(direction);
    }

    public Specification<Author> hasNameLike(String expectedName)
    {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("name"), "%" + expectedName + "%");
    }
}

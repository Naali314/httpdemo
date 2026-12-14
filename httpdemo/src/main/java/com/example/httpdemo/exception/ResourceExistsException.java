package com.example.httpdemo.exception;

public class ResourceExistsException extends RuntimeException
{
    private final String description;

    public ResourceExistsException(String name)
    {
        super();
        this.description = String.format("A resource with the name '%s' already exists.", name);
    }

    public String getDescription()
    {
        return this.description;
    }
}

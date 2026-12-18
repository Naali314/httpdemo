package com.example.httpdemo.exception;

public class ResourceExistsException extends RuntimeException
{
    private final String description;

    public ResourceExistsException(String description)
    {
        super();
        this.description = description;
    }

    public String getDescription()
    {
        return this.description;
    }
}

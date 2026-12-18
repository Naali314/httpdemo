package com.example.httpdemo.exception;

public class ResourceNotFoundException extends RuntimeException
{
    private final String description;

    public ResourceNotFoundException(String description)
    {
        this.description = description;
    }

    public String getDescription()
    {
        return this.description;
    }
}

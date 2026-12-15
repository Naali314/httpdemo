package com.example.httpdemo.exception;

public class ResourceNotFoundException extends RuntimeException
{
    public String getDescription()
    {
        return "The requested resource could not be found.";
    }
}

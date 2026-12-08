package com.example.httpdemo;

public class ResourceNotFoundException extends RuntimeException
{
    public String getDescription()
    {
        return "The requested resource could not be found.";
    }
}

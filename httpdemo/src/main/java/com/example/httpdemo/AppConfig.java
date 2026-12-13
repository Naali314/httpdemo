package com.example.httpdemo;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.config.annotation.ContentNegotiationConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AppConfig implements WebMvcConfigurer
{
    @Override
    public void configureContentNegotiation(ContentNegotiationConfigurer configurer)
    {
        // so kann die Content Negotiation konfiguriert werden. Hier sind zurzeit eher die Defaults :P
        configurer.favorParameter(false)        // Content Negotiation kann per Parameter gesteuert werden
                .parameterName("mediaType")     // kann ggf. als Parameter an jeden Request ran, um den gewünschten Content Type zu steuern
                .ignoreAcceptHeader(false)      // der Accept Header ist normalerweise bei Spring Boot der Default
                .defaultContentType(MediaType.APPLICATION_JSON)         // JSON ist allgemeiner Standard in Spring Boot
                .mediaType("xml", MediaType.APPLICATION_XML)    // ggf. einstellbare Konfiguration von Parameterwerten
                .mediaType("json", MediaType.APPLICATION_JSON); // zu entsprechenden rausgegebenen Dateiformaten
    }
}

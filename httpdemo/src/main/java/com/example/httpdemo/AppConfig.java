package com.example.httpdemo;

import jakarta.servlet.Filter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.filter.ShallowEtagHeaderFilter;
import org.springframework.web.servlet.config.annotation.ContentNegotiationConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableJpaAuditing  // mötig für @CreatedDate und @LastModifiedDate
@EnableAsync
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

    // Erlaubt das Erzeugen von dem ETag header in GET Requests. Man kann in Requests den If-None-Match Header nutzen,
    // um dem Server mitzuteilen, welche Repräsentation(en) man zuletzt in der Hand hatte und er daher nicht senden braucht.
    // verursacht beim Match eine 304 (Not Modified) und die Repräsentation wird nicht mitgesendet
    @Bean
    public FilterRegistrationBean<Filter> shallowEtagHeaderFilter()
    {
        FilterRegistrationBean<Filter> registration = new FilterRegistrationBean<>(new ShallowEtagHeaderFilter());
        registration.addUrlPatterns("*");
        return registration;
    }
}

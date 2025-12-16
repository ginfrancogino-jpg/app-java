package com.tintme.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class tintmeWebConfig implements WebMvcConfigurer {

    @Autowired
    private tintmeAuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Interceptor riabilitato con configurazione corretta
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                    "/login",
                    "/register", 
                    "/css/**", 
                    "/js/**", 
                    "/images/**",
                    "/static/**",
                    "/webjars/**",
                    "/error",
                    "/favicon.ico",
                    "/api/**"  // Escludi le API REST
                );
    }
}

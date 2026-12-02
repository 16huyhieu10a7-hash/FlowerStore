package com.flowerstore.config;

import com.flowerstore.interceptor.AuthInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Autowired
    private AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns(
                        "/checkout", "/checkout/**",
                        "/profile", "/profile/**",
                        "/my-orders", "/my-orders/**",
                        "/change-password", "/change-password/**",
                        "/admin", "/admin/**"
                );
    }
}

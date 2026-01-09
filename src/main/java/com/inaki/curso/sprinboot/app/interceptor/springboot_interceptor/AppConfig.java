package com.inaki.curso.sprinboot.app.interceptor.springboot_interceptor;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AppConfig implements WebMvcConfigurer {
    @NonNull
    private final HandlerInterceptor timeInterceptor;

    public AppConfig(
        @Qualifier("loadingTimeInterceptor") @NonNull HandlerInterceptor timeInterceptor
    ) {
        this.timeInterceptor = timeInterceptor;
    }

    @Override
    public void addInterceptors(@NonNull InterceptorRegistry registry) {
        registry.addInterceptor(timeInterceptor).excludePathPatterns("/app/bar");
    }
}

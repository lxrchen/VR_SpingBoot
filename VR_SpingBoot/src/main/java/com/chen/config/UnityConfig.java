package com.chen.config;

import com.chen.interceptor.CrossIntercptorHandler;
import com.chen.interceptor.Logininterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;



@Configuration
public class UnityConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(new CrossIntercptorHandler()).addPathPatterns("/**");
        registry.addInterceptor(new Logininterceptor()).addPathPatterns("/**").addPathPatterns("/login/**","/error/**","/user/**");
        WebMvcConfigurer.super.addInterceptors(registry);
    }
}

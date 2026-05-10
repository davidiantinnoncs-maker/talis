package com.itheima.config;

import com.itheima.interceptor.JwtInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

   /* @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册JWT拦截器，排除登录接口
        registry.addInterceptor(new JwtInterceptor())
                // 拦截所有请求
                .addPathPatterns("/**")
                // 排除登录接口
                .excludePathPatterns("/login");
    }*/
}

package com.codegym.configuration;

import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInit extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[]{};  // Không dùng RootConfig
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{AppConfiguration.class};  // Nạp cấu hình MVC + JPA
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};  // Map toàn bộ request
    }
}

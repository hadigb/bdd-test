package com.dotin.config;

import org.springframework.context.support.ReloadableResourceBundleMessageSource;

import java.util.Locale;

/**
 * @author h.ghahramanzadeh on  11/16/2025
 */
public class ExceptionMessageSource extends ReloadableResourceBundleMessageSource {

    public ExceptionMessageSource() {
        this.setBasename("classpath:exceptions");
        this.setDefaultEncoding("UTF-8");
        this.setFallbackToSystemLocale(false);
        this.setDefaultLocale(Locale.forLanguageTag("fa"));
    }
}
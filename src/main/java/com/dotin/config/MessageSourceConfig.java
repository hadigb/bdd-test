package com.dotin.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

import java.util.Locale;

/**
 * @author h.ghahramanzadeh on  11/16/2025
 */
@Configuration
public class MessageSourceConfig {

    @Value("${default.locale:fa}")
    private String defaultLocale;

    @Bean
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setBasename("classpath:messages");
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setDefaultLocale(Locale.forLanguageTag(defaultLocale));
        messageSource.setFallbackToSystemLocale(false);
        return messageSource;
    }

}

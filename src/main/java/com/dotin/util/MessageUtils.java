package com.dotin.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.NoSuchMessageException;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * @author h.ghahramanzadeh on  11/16/2025
 */
@Component
public class MessageUtils {

    @Value("${default.locale:fa}")
    private String defaultLocale;
    private static MessageSource messageSource;

    public MessageUtils(MessageSource messageSource) {
        MessageUtils.messageSource = messageSource;
    }

    public String getMessage(String messageKey, @Nullable Object[] args) {
        try {
            return messageSource.getMessage(messageKey, args, Locale.forLanguageTag(defaultLocale));
        } catch (NoSuchMessageException e) {
            return messageKey;
        }
    }
}

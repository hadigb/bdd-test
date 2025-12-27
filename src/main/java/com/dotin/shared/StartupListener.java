package com.dotin.shared;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * @author h.ghahramanzadeh on 08/30/2025.
 */
@Component
public class StartupListener {
    private static final Logger logger = LoggerFactory.getLogger(StartupListener.class);

    @EventListener(ApplicationReadyEvent.class)
    public void initializeServer() {
        // add code which u want to execute after app is started
        logger.debug("app started successfully");
    }
}

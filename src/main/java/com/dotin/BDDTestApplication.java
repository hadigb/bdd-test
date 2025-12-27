package com.dotin;

import org.apache.commons.lang3.StringUtils;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.metrics.buffering.BufferingApplicationStartup;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.Security;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

@SpringBootApplication
public class BDDTestApplication {
    private final static Logger logger = LoggerFactory.getLogger(BDDTestApplication.class);


    public static void main(String[] args) {
        Security.addProvider(new BouncyCastleProvider());
        Instant start = Instant.now();
        logger.info("Starting BDDTestApplication at {}", start.toString());
        SpringApplication app = new SpringApplication(BDDTestApplication.class);
        app.setApplicationStartup(new BufferingApplicationStartup(10_000));
        Environment env = app.run(args).getEnvironment();
        logApplicationStartup(env, start);
    }

    private static void logApplicationStartup(Environment env, Instant start) {
        String protocol = "http";
        if (env.getProperty("server.ssl.key-store") != null) {
            protocol = "https";
        }
        String serverPort = env.getProperty("server.port");
        String contextPath = env.getProperty("server.servlet.context-path");
        if (StringUtils.isBlank(contextPath)) {
            contextPath = "/";
        }
        String hostAddress = "localhost";
        try {
            hostAddress = InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            logger.warn("The host name could not be determined, using `localhost` as fallback");
        }

        Instant finish = Instant.now();
        long time = Duration.between(start, finish).toMillis() / 1000;

        logger.info("""
                                                
                        ----------------------------------------------------------
                        \tApplication '{}' is running! Access URLs:
                        \tLocal: \t\t\t{}://localhost:{}{}
                        \tExternal: \t\t{}://{}:{}{}
                        \tStartUp Date: \t{}
                        \tVersion: \t\t{}
                        \tStarted in: \t{} seconds
                        \tProfile(s): \t{}
                        ----------------------------------------------------------""",
                env.getProperty("spring.application.name"),
                protocol,
                serverPort,
                contextPath,
                protocol,
                hostAddress,
                serverPort,
                contextPath,
                new Date(),
                env.getProperty("spring.application.version"),
                time,
                env.getActiveProfiles());
    }
}

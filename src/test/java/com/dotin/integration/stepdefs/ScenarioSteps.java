package com.dotin.integration.stepdefs;

import com.dotin.integration.shared.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * @author h.ghahramanzadeh on  12/25/2025 
 * Hook to perform after & before for each scenario
 * Place any general before & after here
 */

public class ScenarioSteps {

    private static final Logger logger = LoggerFactory.getLogger(ScenarioSteps.class);

    @Before
    public void setUp() {
        logger.info("------------- TEST CONTEXT SETUP -------------");
        //todo add general before here
    }

    @After
    public void tearDown() {
        TestContext.reset();
        SecurityContextHolder.clearContext();
        //todo add general after here
        logger.info("------------- TEST CONTEXT TEAR DOWN -------------");

    }
}

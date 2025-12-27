package com.dotin.integration.stepdefs;

import com.dotin.integration.shared.TestContext;
import io.cucumber.java.en.Given;

/**
 * @author h.ghahramanzadeh on  12/24/2025 
 */
public class TokenSteps extends CucumberSpringBootTest {

    @Given("client has valid token")
    public void client_token() {
        // todo implement token here
        String token = "clientToken";
        TestContext.setToken(token);
    }

    @Given("user has valid token")
    public void user_token() {
        // todo implement token here
        String token = "userToken";
        TestContext.setToken(token);
    }

}

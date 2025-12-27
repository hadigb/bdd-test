package com.dotin.integration.stepdefs;

import com.dotin.config.ExceptionMessageSource;
import com.dotin.integration.shared.TestContext;
import com.dotin.util.MessageUtils;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.NoSuchMessageException;

import java.util.Locale;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author h.ghahramanzadeh on  12/25/2025 
 */
public class GeneralSteps extends CucumberSpringBootTest {
    private static final Logger logger = LoggerFactory.getLogger(GeneralSteps.class);
    private static final ExceptionMessageSource exceptionMessageSource = new ExceptionMessageSource();
    private final MessageUtils messageUtils;

    public GeneralSteps(MessageUtils messageUtils) {
        this.messageUtils = messageUtils;
    }

    @Value("${default.locale:fa}")
    private String defaultLocale;

    @Then("the request is SUCCESSFUL")
    public void check_successful_response() {
        final Response response = TestContext.getResponse();
        logger.info("checking response header has http 200-201 status code");
        assertThat(response.getStatusCode()).isBetween(200, 201);
    }

    @Then("the request FAILS")
    public void check_failed_response() {
        final Response response = TestContext.getResponse();
        logger.info("checking response header has http 400-412 status code");
        assertThat(response.getStatusCode()).isBetween(400, 412);

    }

    @Then("the client receives status code of {int}")
    public void check_status_code(Integer statusCode) {
        final Response response = TestContext.getResponse();
        logger.info("checking header status code is {}", statusCode);
        assertEquals(statusCode, response.getStatusCode());
    }


    /**
     * Verifies that the HTTP response body contains the expected response code.
     * <p>
     * This step asserts the value of the {@code code} field in the response JSON body.
     * If your application uses a different field name for response codes
     * (e.g. {@code errorCode}, {@code statusCode}), update the JSON path accordingly.
     *
     * @param code the expected response code value
     *
     * @throws AssertionError if the {@code code} field is missing or does not match
     *                        the expected value
     */
    @Then("response body contains code {int}")
    public void check_body_code(Integer code) {
        final Response response = TestContext.getResponse();
        logger.info("check response body contains rsCode :: {}", code);
        assertEquals(code, response.getBody().jsonPath().get("code"));

    }


    /**
     * Verifies that the HTTP response body is empty.
     * <p>
     * This assertion is typically used for security-related responses such as
     * {@code 401 Unauthorized} or {@code 403 Forbidden}, where the server is
     * expected to return no response body.
     *
     * <p>
     * This step is intended for BDD integration tests and validates that
     * the response does not contain any payload.
     *
     * @throws AssertionError if the response body is not empty
     */
    @Then("empty response body$")
    public void check_empty_body() {
        final Response response = TestContext.getResponse();
        assertTrue(response.getBody().asString().isEmpty());
    }

    @Then("response body contains message {string}")
    public void check_response_message(String message) {
        validateMessage(message);
    }

    @Then("response body contains message {string} with parameter {string}")
    public void check_response_message(String message, String params) {
        validateMessage(message, params);
    }

    /**
     * Validates that the HTTP response body contains the expected localized message.
     * The message is resolved using the following fallback strategy:
     * <ol>
     *   <li>Resolve from {@code exceptionMessageSource} using the configured default locale</li>
     *   <li>Fallback to {@code messageUtils}</li>
     *   <li>Fallback to the raw message key itself</li>
     * </ol>
     * change response body message key according to you're app response class
     * @param message the message key or default message to validate against the response
     * @param args optional arguments used for message parameterization
     * @throws AssertionError if the response does not contain a {@code message} field
     *                        or if the resolved message does not match the response value
     */
    private void validateMessage(String message, String... args) {
        String localizedMessage;
        try {
            localizedMessage = exceptionMessageSource.getMessage(message, args, Locale.forLanguageTag(defaultLocale));
        } catch (NoSuchMessageException e) {
            logger.info("could not find localized exception message for {}", message);
            try {
                localizedMessage = messageUtils.getMessage(message, args);
            } catch (NoSuchMessageException ex) {
                logger.info("could not find localized message for {}", message);
                localizedMessage = message;
            }
        }
        final Response response = TestContext.getResponse();
        logger.info("check response body contains exactly message : {} ", localizedMessage);
        assertEquals(localizedMessage, response.getBody().jsonPath().get("message"));
    }


}

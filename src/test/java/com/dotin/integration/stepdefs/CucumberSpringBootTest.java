package com.dotin.integration.stepdefs;

import com.dotin.integration.dto.HTTPRequest;
import com.dotin.integration.shared.TestContext;
import io.cucumber.spring.CucumberContextConfiguration;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import jakarta.annotation.PostConstruct;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.nio.charset.StandardCharsets;
import java.security.Security;

import static com.dotin.shared.Constants.TEST;

@CucumberContextConfiguration
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles(TEST)
public class CucumberSpringBootTest {
    private static final Logger LOG = LoggerFactory.getLogger(CucumberSpringBootTest.class);

    protected String baseUrl() {
        return "http://localhost:8080";
    }

    @PostConstruct
    public void init() {
        Security.addProvider(new BouncyCastleProvider());
    }


    protected void executeRequest(HTTPRequest requestData) {

        final RequestSpecification request = TestContext.getRequest();
        final String url = baseUrl() + requestData.getApiPath();

        request.contentType(requestData.getContentType().withCharset(StandardCharsets.UTF_8));

        if (requestData.getToken() != null) {
            LOG.info("set request token: {}", requestData.getToken());
            request.header("Authorization", "Bearer " + requestData.getToken());
        }

        if (requestData.getHeaderParams() != null) {
            LOG.info("set request headers: {}", requestData.getHeaderParams());
            request.headers(requestData.getHeaderParams());
        }

        if (requestData.getQueryParams() != null) {
            LOG.info("set request query param with data: {}", requestData.getQueryParams());
            request.queryParams(requestData.getQueryParams());
        }

        if (requestData.getPathParams() != null) {
            LOG.info("set request path param with data: {}", requestData.getPathParams());
            request.pathParams(requestData.getPathParams());
        }

        if (requestData.getPayload() != null) {
            if (requestData.getContentType() == ContentType.JSON) {
                LOG.info("set request body with data: {}", requestData.getPayload());
                request.body(requestData.getPayload());
            } else {
                LOG.info("set request form data with value: {}", requestData.getPayload());
                request.formParams(requestData.getPayload());
            }
        }

        if (requestData.getCookie() != null) {
            LOG.info("set request cookie with value: {}", requestData.getCookie());
            request.cookie(requestData.getCookie());
        }

        request.config(RestAssuredConfig.config().sslConfig(new SSLConfig().relaxedHTTPSValidation()));

        Response response = request.accept(ContentType.JSON)
                .request(requestData.getMethod(), url);

        response.then()
                .log()
                .all();

        TestContext.setResponse(response);
    }
}
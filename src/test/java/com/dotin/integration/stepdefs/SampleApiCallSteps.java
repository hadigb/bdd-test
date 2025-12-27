package com.dotin.integration.stepdefs;

import com.dotin.integration.dto.HTTPRequest;
import com.dotin.integration.dto.HTTPRequestBuilder;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;
import io.restassured.http.Method;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import static com.dotin.integration.TestUtils.convertDataTableToMap;
import static com.dotin.integration.TestUtils.convertDataTableToMultiValueMap;
import static com.dotin.shared.Routes.HEALTH_CHECK_CONTROLLER;

/**
 * @author h.ghahramanzadeh on  12/24/2025 
 */
public class SampleApiCallSteps extends CucumberSpringBootTest {

    HTTPRequest request;

    @When("^client sends (GET|POST|PUT) request to (/.+)$")
    public void initiate_service_call(Method method, String path) {
        request = new HTTPRequestBuilder()
                .withMethod(method)
                .withApiPath(path)
                .build();
    }

    @When("with path Param")
    public void path_param(DataTable table) {
        request.setPathParams(convertDataTableToMap(table));
    }

    @When("with header Param")
    public void header_param(DataTable table) {
        request.setHeaderParams(convertDataTableToMap(table));
    }

    @When("with query Param")
    public void query_param(DataTable table) {
        request.setQueryParams(convertDataTableToMap(table));

    }

    @When("with body Param")
    public void Body_param(DataTable table) {
        request.setPayload(convertDataTableToMultiValueMap(table).entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> e.getValue().size() == 1 ? e.getValue().getFirst() : e.getValue(),
                        (a, b) -> b,
                        LinkedHashMap::new
                )));
    }

    @When("send request")
    public void service_call() {
        executeRequest(request);
    }


    @When("Client Want To get Health Check")
    public void get_health_check() {
        executeRequest(new HTTPRequestBuilder()
                .withMethod(Method.GET)
                .withApiPath(HEALTH_CHECK_CONTROLLER)
                .build());
    }

}

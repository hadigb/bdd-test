package com.dotin.integration.dto;

import com.dotin.integration.shared.TestContext;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import org.apache.commons.beanutils.BeanMap;

import java.util.HashMap;
import java.util.Map;

public class HTTPRequestBuilder {
    private Method method;
    private String apiPath;
    private String token = TestContext.getToken();
    private Map<String, Object> payload = TestContext.getPayload();
    private ContentType contentType = ContentType.URLENC;
    private Map<String, String> pathParams;
    private Map<String, String> queryParams;
    private Map<String, String> headerParams;


    public HTTPRequestBuilder withMethod(Method method) {
        this.method = method;
        return this;
    }

    public HTTPRequestBuilder withApiPath(String apiPath) {
        this.apiPath = apiPath;
        return this;
    }

    public HTTPRequestBuilder withToken(String token) {
        this.token = token;
        return this;
    }

    public HTTPRequestBuilder withPayload(Object payload) {
        Map<String, Object> map = new HashMap<>();
        new BeanMap(payload).forEach((key, value) -> map.put(key.toString(), value));
        this.payload = map;
        return this;
    }

    public HTTPRequestBuilder withPayload(Map<String, Object> payload) {
        this.payload = payload;
        return this;
    }

    public HTTPRequestBuilder withContentType(ContentType contentType) {
        this.contentType = contentType;
        return this;
    }

    public HTTPRequestBuilder withPathParams(Map<String, String> pathParams) {
        this.pathParams = pathParams;
        return this;
    }

    public HTTPRequestBuilder withPathParams(Object pathParams) {
        Map<String, String> map = new HashMap<>();
        new BeanMap(pathParams).entrySet().stream()
                .filter(entry -> !entry.getKey().toString().equalsIgnoreCase("class")) //filter class key
                .filter(entry -> entry.getValue() != null) //filter null values
                .forEach(entry -> map.put(entry.getKey() == null ? null : entry.getKey().toString(), entry.getValue() == null ? null : entry.getValue().toString()));
        this.pathParams = map;
        return this;
    }

    public HTTPRequestBuilder withQueryParams(Map<String, String> queryParams) {
        this.queryParams = queryParams;
        return this;
    }

    public HTTPRequestBuilder withQueryParams(Object queryParams) {
        Map<String, String> map = new HashMap<>();
        new BeanMap(queryParams).entrySet().stream()
                .filter(entry -> !entry.getKey().toString().equalsIgnoreCase("class")) //filter class key
                .filter(entry -> entry.getValue() != null) //filter null values
                .forEach(entry -> map.put(entry.getKey() == null ? null : entry.getKey().toString(), entry.getValue() == null ? null : entry.getValue().toString()));
        this.queryParams = map;
        return this;
    }

    public HTTPRequestBuilder withHeaderParams(Map<String, String> headerParams) {
        this.headerParams = queryParams;
        return this;
    }

    public HTTPRequestBuilder withHeaderParams(Object headerParams) {
        Map<String, String> map = new HashMap<>();
        new BeanMap(headerParams).entrySet().stream()
                .filter(entry -> !entry.getKey().toString().equalsIgnoreCase("class")) //filter class key
                .filter(entry -> entry.getValue() != null) //filter null values
                .forEach(entry -> map.put(entry.getKey() == null ? null : entry.getKey().toString(), entry.getValue() == null ? null : entry.getValue().toString()));
        this.headerParams = map;
        return this;
    }


    public HTTPRequest build() {
        return new HTTPRequest(method, apiPath, token, payload, contentType, pathParams, queryParams, headerParams, TestContext.getCookie());
    }
}
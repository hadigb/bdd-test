package com.dotin.integration.dto;

import io.restassured.http.ContentType;
import io.restassured.http.Cookie;
import io.restassured.http.Method;

import java.util.Map;

public class HTTPRequest {
    private Method method;
    private String apiPath;
    private String token;
    private Map<String, Object> payload;
    private ContentType contentType;
    private Map<String, String> pathParams;
    private Map<String, String> queryParams;
    private Map<String, String> headerParams;
    private Cookie cookie;

    public HTTPRequest() {
    }

    public HTTPRequest(Method method, String apiPath, String token, Map<String, Object>  payload, ContentType contentType, Map<String, String> pathParams, Map<String, String> queryParams, Map<String, String> headerParams, Cookie cookie) {
        this.method = method;
        this.apiPath = apiPath;
        this.token = token;
        this.payload = payload;
        this.contentType = contentType;
        this.pathParams = pathParams;
        this.queryParams = queryParams;
        this.cookie = cookie;
        this.headerParams=headerParams;
    }

    public Method getMethod() {
        return method;
    }

    public String getApiPath() {
        return apiPath;
    }

    public String getToken() {
        return token;
    }

    public Map<String, Object>  getPayload() {
        return payload;
    }

    public ContentType getContentType() {
        return contentType;
    }

    public Map<String, String> getPathParams() {
        return pathParams;
    }

    public Map<String, String> getQueryParams() {
        return queryParams;
    }

    public Cookie getCookie() {
        return cookie;
    }

    public Map<String, String> getHeaderParams() {
        return headerParams;
    }

    public void setHeaderParams(Map<String, String> headerParams) {
        this.headerParams = headerParams;
    }

    public void setPayload(Map<String, Object> payload) {
        this.payload = payload;
    }

    public void setPathParams(Map<String, String> pathParams) {
        this.pathParams = pathParams;
    }

    public void setQueryParams(Map<String, String> queryParams) {
        this.queryParams = queryParams;
    }
}
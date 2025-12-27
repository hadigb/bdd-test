package com.dotin.integration.shared;

import io.restassured.http.Cookie;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * @author h.ghahramanzadeh on  12/24/2025 
 */
public class TestContext {

    private static final Map<String, Object> CONTEXT = new HashMap<>();
    private static final String PAYLOAD = "PAYLOAD";
    private static final String REQUEST = "REQUEST";
    private static final String RESPONSE = "RESPONSE";
    private static final String TOKEN = "TOKEN";
    private static final String COOKIE = "COOKIE";

    public static <T> T get(String name) {
        return (T) CONTEXT.get(name);
    }

    public static <T> T set(String name, T object) {
        CONTEXT.put(name, object);
        return object;
    }

    public static RequestSpecification getRequest() {
        if (null == get(REQUEST)) {
            set(REQUEST, given().log()
                    .all());
        }

        return get(REQUEST);
    }


    public static Response getResponse() {
        return get(RESPONSE);
    }

    public static void setResponse(Response response) {
        set(RESPONSE, response);
    }

    public static RequestSpecification setRequest(RequestSpecification request) {
        return set(REQUEST, request);
    }

    public static Map<String, Object> getPayload() {
        return get(PAYLOAD);
    }

    public static <T> void setPayload(Map<String, Object> payload) {
        set(PAYLOAD, payload);
    }

    public static void reset() {
        CONTEXT.clear();
    }


    public static String getToken() {
        return get(TOKEN);
    }

    public static void setToken(String s) {
        set(TOKEN, s);
    }

    public static Cookie getCookie() {
        return get(COOKIE);
    }

    public static void setCookie(Cookie cookie) {
        set(COOKIE, cookie);
    }
}

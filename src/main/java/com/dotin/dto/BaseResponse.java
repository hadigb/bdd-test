package com.dotin.dto;

import com.dotin.config.ExceptionMessageSource;
import com.dotin.shared.RsCode;

import java.util.Date;
import java.util.Locale;

/**
 * @author h.ghahramanzadeh on  11/17/2025
 */
public class BaseResponse<T> {

    private static final ExceptionMessageSource exceptionMessageSource = new ExceptionMessageSource();

    private Boolean successful;
    private Long time;
    private Integer code;
    private String message;
    private T data;

    public BaseResponse() {
    }


    public BaseResponse<T> response(T data, Integer code, String message) {
        this.time = new Date().getTime();
        this.successful = true;
        this.message = message;
        this.code = code;
        this.data = data;
        return this;
    }

    public BaseResponse<T> response(T data, RsCode rsCode) {
        this.time = new Date().getTime();
        this.successful = true;
        this.message = rsCode.getDescription();
        this.code = rsCode.getCode();
        this.data = data;
        return this;
    }

    public BaseResponse<T> successResponse(T data) {
        this.time = new Date().getTime();
        this.successful = true;
        this.message = getLocalizedMessage(RsCode.REQUEST_PROCESSED_SUCCESSFULLY.getDescription());
        this.code = RsCode.REQUEST_PROCESSED_SUCCESSFULLY.getCode();
        this.data = data;
        return this;
    }

    public static <T> BaseResponse<T> ok(T data) {
        BaseResponse<T> response = new BaseResponse<>();
        response.setTime(new Date().getTime());
        response.setSuccessful(true);
        response.setMessage(getLocalizedMessage(RsCode.REQUEST_PROCESSED_SUCCESSFULLY.getDescription()));
        response.setCode(RsCode.REQUEST_PROCESSED_SUCCESSFULLY.getCode());
        response.setData(data);
        return response;
    }


    public BaseResponse<?> successResponse() {
        this.time = new Date().getTime();
        this.successful = true;
        this.message = getLocalizedMessage(RsCode.REQUEST_PROCESSED_SUCCESSFULLY.getDescription());
        this.code = RsCode.REQUEST_PROCESSED_SUCCESSFULLY.getCode();
        return this;
    }

    public BaseResponse<?> successResponse(RsCode rsCode) {
        this.time = new Date().getTime();
        this.successful = true;
        this.message = getLocalizedMessage(rsCode.getDescription());
        this.code = rsCode.getCode();
        return this;
    }

    public BaseResponse<T> unSuccessResponse(T data, RsCode rsCode) {
        this.time = new Date().getTime();
        this.successful = false;
        this.message = rsCode.getDescription();
        this.code = rsCode.getCode();
        this.data = data;
        return this;
    }

    public BaseResponse<T> unSuccessResponse(T data, Integer code, String message) {
        this.time = new Date().getTime();
        this.successful = false;
        this.message = message;
        this.code = code;
        this.data = data;
        return this;
    }

    public BaseResponse<?> unSuccessResponse(String message, Integer code) {
        this.time = new Date().getTime();
        this.successful = false;
        this.message = message;
        this.code = code;
        return this;
    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public Long getTime() {
        return time;
    }

    public void setTime(Long time) {
        this.time = time;
    }

    public Boolean getSuccessful() {
        return successful;
    }

    public void setSuccessful(Boolean successful) {
        this.successful = successful;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    private static String getLocalizedMessage(String message) {
        return exceptionMessageSource.getMessage(message, new String[]{}, Locale.forLanguageTag("fa"));
    }
}

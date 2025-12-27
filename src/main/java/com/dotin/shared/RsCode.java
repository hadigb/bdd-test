package com.dotin.shared;

/**
 * @author h.ghahramanzadeh on  11/17/2025
 */
public enum RsCode {
    REQUEST_PROCESSED_SUCCESSFULLY(0, "REQUEST_PROCESSED_SUCCESSFULLY"),
    GENERAL_NEGARA_ERROR(1, "GENERAL_ERROR"),
    INVALID_REQUEST_PARAMETERS(2, "PARAMETER_{}_IS_INVALID"),
    SERVICE_PROVIDER_ERROR(3, "SERVICE_PROVIDER_ERROR");


    private final int code;
    private final String description;

    RsCode(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }
}

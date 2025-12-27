package com.dotin.exeption;

import com.dotin.shared.RsCode;

/**
 * @author h.ghahramanzadeh on  11/17/2025
 */
public class AppException extends RuntimeException {

    private int code;
    private Object[] arg;

    public AppException(int code, String message) {
        super(message);
        this.code = code;
    }

    public AppException(int code, String message, Object[] arg) {
        super(message);
        this.code = code;
        this.arg = arg;
    }

    public AppException(String message, String... arg) {
        super(message);
        this.code = RsCode.GENERAL_NEGARA_ERROR.getCode();
        this.arg = arg;
    }

    public AppException(RsCode rsCode) {
        super(rsCode.getDescription());
        this.code = rsCode.getCode();
    }


    public AppException(int code, String message, Throwable cause) {
        super(message, cause);
    }

    public AppException(int code, Throwable cause) {
        super(cause);
        this.code = code;
    }

    public AppException(RsCode rsCode, Object[] arg) {
        super(rsCode.getDescription());
        this.code = rsCode.getCode();
        this.arg = arg;
    }

    public Object[] getArg() {
        return arg;
    }

    public void setArg(Object[] arg) {
        this.arg = arg;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }
}

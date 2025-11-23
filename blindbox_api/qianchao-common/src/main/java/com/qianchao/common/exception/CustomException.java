package com.qianchao.common.exception;

import com.qianchao.common.utils.result.ResultCodeService;

/**
 * 业务异常
 * 
 * @author jyc
 */
public final class CustomException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private int code;
    private String message;

    public CustomException(ResultCodeService resultCodeService) {
        super(resultCodeService.getMessage());
        this.code = resultCodeService.getCode();
        this.message = resultCodeService.getMessage();
    }

    public CustomException(ResultCodeService resultCodeService, Throwable cause) {
        super(cause);
        this.code = resultCodeService.getCode();
        this.message = resultCodeService.getMessage();
    }

    public CustomException(int code,String msg) {
        this.code = code;
        this.message = msg;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }
}
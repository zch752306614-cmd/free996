package com.free996.common.exception;

import com.free996.common.enums.ResultCodeEnum;
import lombok.Getter;

import java.io.Serial;

/**
 * 系统异常
 */
@Getter
public class SystemException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final int code;

    public SystemException(String message) {
        super(message);
        this.code = ResultCodeEnum.SYSTEM_ERROR.getCode();
    }

    public SystemException(String message, Throwable cause) {
        super(message, cause);
        this.code = ResultCodeEnum.SYSTEM_ERROR.getCode();
    }

    public SystemException(ResultCodeEnum resultCode, String message) {
        super(message);
        this.code = resultCode.getCode();
    }
}

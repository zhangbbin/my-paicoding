package com.bin.api.model.exception;

import com.bin.api.model.vo.constants.StatusEnum;

public class ExceptionUtil {
    public static ForumException of(StatusEnum status, Object... args) {
        return new ForumException(status, args);
    }
}

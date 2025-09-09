package com.bin.api.model.exception;

import com.bin.api.model.vo.Status;
import com.bin.api.model.vo.constants.StatusEnum;
import lombok.Getter;

public class ForumException extends RuntimeException {
    @Getter
    private Status status;

    public ForumException(Status status) {
        this.status = status;
    }

    public ForumException(int code, String msg) {
        this.status = Status.newStatus(code, msg);
    }

    public ForumException(StatusEnum statusEnum, Object... args) {
        this.status = Status.newStatus(statusEnum, args);
    }

}

package com.whale.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCode {

    SUCCESS(200, "Success"),
    BAD_REQUEST(400, "Bad Request"),
    UNAUTHORIZED(401, "Unauthorized"),
    FORBIDDEN(403, "Forbidden"),
    NOT_FOUND(404, "Resource Not Found"),
    INTERNAL_ERROR(500, "Internal Server Error"),

    // Business error codes (1xxx)
    USER_NOT_FOUND(1001, "User not found"),
    USERNAME_EXISTS(1002, "Username already exists"),
    INVALID_CREDENTIALS(1003, "Invalid username or password"),
    CONTAINER_NOT_FOUND(1004, "Container not found"),
    DELIVERY_DATE_CONFLICT(1005, "Delivery date already taken"),
    INVALID_STATUS_TRANSITION(1006, "Invalid container status transition");

    private final Integer code;
    private final String message;
}

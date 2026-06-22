package com.whale.common.result;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResultTest {

    @Test
    void successWithData_shouldReturnCode200() {
        Result<String> result = Result.success("hello");

        assertEquals(200, result.getCode());
        assertEquals("Success", result.getMessage());
        assertEquals("hello", result.getData());
    }

    @Test
    void successWithoutData_shouldReturnNullData() {
        Result<Void> result = Result.success();

        assertEquals(200, result.getCode());
        assertNull(result.getData());
    }

    @Test
    void failWithResultCode_shouldReturnCorrectCodeAndMessage() {
        Result<Void> result = Result.fail(ResultCode.UNAUTHORIZED);

        assertEquals(401, result.getCode());
        assertEquals("Unauthorized", result.getMessage());
        assertNull(result.getData());
    }

    @Test
    void failWithCustomCodeAndMessage_shouldReturnCustomValues() {
        Result<Void> result = Result.fail(9999, "Custom error");

        assertEquals(9999, result.getCode());
        assertEquals("Custom error", result.getMessage());
    }
}

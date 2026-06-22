package com.whale.common.exception;

import com.whale.common.result.ResultCode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BusinessExceptionTest {

    @Test
    void constructWithResultCode_shouldExtractCodeAndMessage() {
        BusinessException ex = new BusinessException(ResultCode.CONTAINER_NOT_FOUND);

        assertEquals(1004, ex.getCode());
        assertEquals("Container not found", ex.getMessage());
    }

    @Test
    void constructWithCustomCodeAndMessage() {
        BusinessException ex = new BusinessException(5000, "Something went wrong");

        assertEquals(5000, ex.getCode());
        assertEquals("Something went wrong", ex.getMessage());
    }

    @Test
    void shouldBeRuntimeException() {
        BusinessException ex = new BusinessException(ResultCode.INTERNAL_ERROR);
        assertInstanceOf(RuntimeException.class, ex);
    }
}

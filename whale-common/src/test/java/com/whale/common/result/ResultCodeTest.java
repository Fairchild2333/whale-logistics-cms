package com.whale.common.result;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResultCodeTest {

    @Test
    void allCodes_shouldHaveUniqueValues() {
        ResultCode[] codes = ResultCode.values();
        long distinctCount = java.util.Arrays.stream(codes)
                .map(ResultCode::getCode)
                .distinct()
                .count();

        assertEquals(codes.length, distinctCount, "All ResultCode values should have unique codes");
    }

    @Test
    void successCode_shouldBe200() {
        assertEquals(200, ResultCode.SUCCESS.getCode());
    }

    @Test
    void businessCodes_shouldStartFrom1000() {
        assertTrue(ResultCode.USER_NOT_FOUND.getCode() >= 1000);
        assertTrue(ResultCode.CONTAINER_NOT_FOUND.getCode() >= 1000);
        assertTrue(ResultCode.INVALID_STATUS_TRANSITION.getCode() >= 1000);
    }
}

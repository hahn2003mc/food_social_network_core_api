package com.foodsocialnetwork.coreapi;

import java.time.Instant;

import com.foodsocialnetwork.coreapi.service.FrontendDataParserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.assertEquals;

@JsonTest
@Import(FrontendDataParserService.class)
class FrontendDataParserServiceTest {

    @Autowired
    private FrontendDataParserService parserService;

    @Test
    void parsesInstantWithOffset() {
        var data = parserService.parseData(
                "{\"postInfo\":{\"createdAt\":\"2026-08-09T17:31:29.402-04:00\"}}");

        assertEquals(Instant.parse("2026-08-09T21:31:29.402Z"),
                data.getPostInfo().getCreatedAt());
    }
}

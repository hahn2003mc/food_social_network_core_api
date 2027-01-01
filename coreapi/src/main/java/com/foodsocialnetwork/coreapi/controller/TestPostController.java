package com.foodsocialnetwork.coreapi.controller;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.foodsocialnetwork.coreapi.dto.FrontendRequestDTO;
import com.foodsocialnetwork.coreapi.service.FrontendDataParserService;
import com.foodsocialnetwork.coreapi.service.FrontendDataPersisterService;

@RestController
@RequestMapping("/api")
public class TestPostController {

    private final JdbcTemplate jdbcTemplate;
    private final FrontendDataParserService parserService;
    private final FrontendDataPersisterService persisterService;

    public TestPostController(
            JdbcTemplate jdbcTemplate,
            FrontendDataParserService parserService,
            FrontendDataPersisterService persisterService) {
        this.jdbcTemplate = jdbcTemplate;
        this.parserService = parserService;
        this.persisterService = persisterService;
    }

    @GetMapping("/test-random-posts")
    public List<Map<String, Object>> getTestRandomPosts() {

        String sql = """
                SELECT
                    post_id,
                    user_id,
                    username,
                    created_at,
                    dish_name,
                    description,
                    prep_time_minutes,
                    cook_time_minutes,
                    cost,
                    serves,
                    ingredients,
                    likes,
                    shares,
                    average_rating
                FROM app.test_postinfo
                ORDER BY created_at DESC
                LIMIT 20
                """;

        return jdbcTemplate.queryForList(sql);
    }

    @PostMapping("/get-posts-by-written-query")
    public List<Map<String, Object>> getPostsByWrittenQuery(@RequestBody String query) {
        String parsedQuery = query.replace("\"", "");
        return jdbcTemplate.queryForList(parsedQuery);
    }

    @PostMapping("/test-sample-json")
    public String testSampleJson() throws IOException {
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("FrontendSampleJSON.json");
        if (inputStream == null) {
            throw new IOException("FrontendSampleJSON.json was not found in the classpath");
        }
        String sample = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        FrontendRequestDTO parsedData = parserService.parseData(sample);
        persisterService.persistData(parsedData);
        // change this to return the persisted data by last updated time with metadata

        return "Data persisted successfully";
    }
}

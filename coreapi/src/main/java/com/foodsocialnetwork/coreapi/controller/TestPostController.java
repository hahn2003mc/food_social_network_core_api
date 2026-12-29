package com.foodsocialnetwork.coreapi.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestPostController {

    private final JdbcTemplate jdbcTemplate;

    public TestPostController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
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

    // TODO: Remove this or add security
    @PostMapping("/get-posts-by-written-query")
    public List<Map<String, Object>> getPostsByWrittenQuery(@RequestBody String query) {
        String parsedQuery = query.replace("\"", "");
        return jdbcTemplate.queryForList(parsedQuery);
    }
}

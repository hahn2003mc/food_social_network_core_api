package com.foodsocialnetwork.coreapi.service;

import java.sql.Timestamp;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.foodsocialnetwork.coreapi.constants.DatabaseConstants;
import com.foodsocialnetwork.coreapi.dto.FrontendRequestDTO;
import com.foodsocialnetwork.coreapi.dto.FrontendRequestPostInfoDTO;

import tools.jackson.databind.ObjectMapper;

@Service
public class FrontendDataPersisterService {

    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;

    public FrontendDataPersisterService(JdbcTemplate jdbcTemplate, ObjectMapper objectMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.objectMapper = objectMapper;
    }

    public int persistData(FrontendRequestDTO request) {
        String sql = """
                INSERT INTO <SCHEMA>.<TESTPOSTINFO>
                (post_id, user_id, username, image_url, description, created_at,
                 prep_time_minutes, cook_time_minutes, cost, serves, ingredients,
                 likes, shares, average_rating, cuisine_type, dish_name)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CAST(? AS JSONB), ?, ?, ?, ?, ?)
                """;
        sql = sql.replace("<SCHEMA>", DatabaseConstants.APP_SCHEMA).replace("<TESTPOSTINFO>", DatabaseConstants.POST_INFO_TABLE);
        FrontendRequestPostInfoDTO postInfo = request.getPostInfo();
        String ingredients = objectMapper.writeValueAsString(postInfo.getIngredients());

        // refactor this to add error handling for duplicate entries etc.
        return jdbcTemplate.update(
                sql,
                postInfo.getPostId(),
                postInfo.getUserId(),
                postInfo.getUsername(),
                postInfo.getImageURL(),
                postInfo.getDescription(),
                Timestamp.from(postInfo.getCreatedAt()),
                postInfo.getPrepTimeMinutes(),
                postInfo.getCookTimeMinutes(),
                postInfo.getCost(),
                postInfo.getServesCount(),
                ingredients,
                postInfo.getLikes(),
                postInfo.getShares(),
                postInfo.getAverageRating(),
                postInfo.getCuisineType(),
                postInfo.getDishName());
    }
}
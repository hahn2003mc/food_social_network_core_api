package com.foodsocialnetwork.coreapi.service;

import org.springframework.stereotype.Service;

import com.foodsocialnetwork.coreapi.dto.FrontendRequestDTO;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
public class FrontendDataParserService {

    private final ObjectMapper objectMapper;

    public FrontendDataParserService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public FrontendRequestDTO parseData(String request) // exception handling
    {
        try {
            return objectMapper.readValue(request, FrontendRequestDTO.class);
        } catch (JacksonException exception) {
            throw new IllegalArgumentException("Invalid frontend JSON", exception);
        }
    }
}
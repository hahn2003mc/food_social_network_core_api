package com.foodsocialnetwork.coreapi.controller;

import com.foodsocialnetwork.coreapi.dto.FrontendRequestDTO;
import com.foodsocialnetwork.coreapi.service.FrontendDataParserService;
import com.foodsocialnetwork.coreapi.service.FrontendDataPersisterService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PostDataController {

    private final FrontendDataParserService parserService;
    private final FrontendDataPersisterService persisterService;

    public PostDataController(
            FrontendDataParserService parserService,
            FrontendDataPersisterService persisterService) {
        this.parserService = parserService;
        this.persisterService = persisterService;
    }

    // Method to accept JSON incoming request to post data to database
    @PostMapping("/post-json")
    public String postJsonFromFrontend(@RequestBody String input) {
        // TODO: add validation/security class

        // TODO: add request parsing class (?)

        // for now assume one input in JSON, but can be list later on
        FrontendRequestDTO data = parserService.parseData(input);
        persisterService.persistData(data);
        return "Data persisted successfully";
    }
}

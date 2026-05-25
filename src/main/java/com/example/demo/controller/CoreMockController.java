package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/core-mock")
public class CoreMockController {

    private static final Logger logger = LoggerFactory.getLogger(CoreMockController.class);

    // This endpoint demonstrates access to a protected resource.
    @PostMapping("/evento")
    public ResponseEntity<String> data(
            @RequestHeader(value = "x-api-key", required = true) String apiKey,
            @RequestParam(value = "polizaId", required = true) Long polizaId) {

        long id = polizaId;
        // Log JSON structure as requested
        String jsonLog = String.format("{\"evento\": \"ACTUALIZACION\", \"polizaId\": %d}", id);
        logger.info(jsonLog);

        return ResponseEntity.ok("core-mock data: you are authorized");
    }
}

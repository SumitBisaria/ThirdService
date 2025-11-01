package com.example.thirdService.controller;

import com.example.thirdService.service.ThirdService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller class is used to provide operation related to records.
 * @author SBisaria
 */
@RestController
@RequestMapping("/api")
public class ThirdServiceController {

    private final ThirdService thirdService;

    // Constructor injection
    public ThirdServiceController(ThirdService thirdService) {
        this.thirdService = thirdService;
    }

    /**
     * Method is used to provide dummy records.
     * @return instance of {@link ResponseEntity<String>}
     * @author SBisaria
     */
    @GetMapping("/getFinalRecords")
    public ResponseEntity<String> getRecords() {
        return new ResponseEntity<>(thirdService.fetchData(), HttpStatus.OK);
    }
}

package com.example.thirdService.service.impl;

import com.example.thirdService.service.ThirdService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * Service implementation class is used to provide definition of each abstraction.
 * @author SBisaria
 */
@Service
public class ThirdServiceImpl implements ThirdService {

    /**
     * Method is used to delay response by 5 secs.
     * @return instance of {@link String}
     * @author SBisria
     */
    @Override
    public String fetchData() {
       try {
           Thread.sleep(4000);
       }catch (InterruptedException e) {
           System.err.println("Exception received " + e.getMessage());
       }
       return "Response from C service after " + 5000 + " ms";
    }
}

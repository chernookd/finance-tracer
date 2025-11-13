package com.tracker.financetracker.controller;


import com.tracker.financetracker.domain.service.impl.LogService;
import com.tracker.financetracker.dto.LogBodyDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("front-log")
@Slf4j
public class FrontLogController {

    private final LogService logService;


    @Autowired
    public FrontLogController(LogService logService) {
        this.logService = logService;
    }



    @PostMapping("/add")
    public ResponseEntity<Boolean> addLog(LogBodyDto logBodyDto) {
        log.info("логируем");


        if (logService.addLog(logBodyDto)) {
            return ResponseEntity.ok(true);
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

}

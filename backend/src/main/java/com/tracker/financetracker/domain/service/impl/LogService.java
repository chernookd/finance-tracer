package com.tracker.financetracker.domain.service.impl;


import com.tracker.financetracker.domain.entity.FrontLog;
import com.tracker.financetracker.domain.repository.LogRepository;
import com.tracker.financetracker.dto.LogBodyDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
public class LogService {

    private final LogRepository logRepository;

    @Autowired
    public LogService(LogRepository logRepository) {
        this.logRepository = logRepository;
    }


    public boolean addLog(LogBodyDto logBodyDto) {
        FrontLog frontLog = new FrontLog();

        frontLog.setId(null);
        frontLog.setDescription(logBodyDto.getText());
        frontLog.setDate(LocalDateTime.now());

        try {
            logRepository.save(frontLog);
        } catch (Exception e) {
            log.info("ex");
            return false;
        }
        return true;
    }



}

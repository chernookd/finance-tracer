package com.tracker.financetracker.domain.repository;


import com.tracker.financetracker.domain.entity.FrontLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogRepository extends JpaRepository<FrontLog, Long> {

}

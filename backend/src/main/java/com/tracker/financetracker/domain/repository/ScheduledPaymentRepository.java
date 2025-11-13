package com.tracker.financetracker.domain.repository;

import com.tracker.financetracker.domain.entity.ScheduledPaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScheduledPaymentRepository extends JpaRepository<ScheduledPaymentEntity, Long> {
    @Query("SELECT sp " +
            "FROM ScheduledPaymentEntity sp " +
            "WHERE sp.isPayed = false AND " +
            " ((:currentDay >= sp.dayOfFirstPayment AND MOD(:currentDay - sp.dayOfFirstPayment, sp.period) = 0) OR " +
            " (:currentDay <= sp.dayOfFirstPayment AND MOD(sp.dayOfFirstPayment - :currentDay, sp.period) = 0))")
    List<ScheduledPaymentEntity> findScheduledPaymentsDueForNotification(@Param("currentDay") int currentDay);
}

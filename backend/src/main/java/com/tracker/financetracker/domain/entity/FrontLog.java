package com.tracker.financetracker.domain.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "front_logs")
public class FrontLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date", nullable = false)
    @CreatedDate
    private LocalDateTime date;

    @Column(name = "description", columnDefinition = "TEXT", nullable = false)
    private String description;

    public FrontLog(LocalDateTime date, String description) {
        this.date = date;
        this.description = description;
    }
}

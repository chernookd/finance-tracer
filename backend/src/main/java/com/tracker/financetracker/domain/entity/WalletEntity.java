package com.tracker.financetracker.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "wallets",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "name"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WalletEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private UserEntity userEntity;

    @Column
    private Long balance = 0L;

    @Column
    private Long expenses = 0L;

    @Column(nullable = false)
    private String name;

    @Column
    private Long countOfOperation = 0L;

    @OneToMany(mappedBy = "walletEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OperationEntity> operationEntities = new ArrayList<>();

    @OneToMany(mappedBy = "walletEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ScheduledPaymentEntity> scheduledPaymentEntities = new ArrayList<>();

    @CreationTimestamp
    @Column(columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private OffsetDateTime updatedAt;
}

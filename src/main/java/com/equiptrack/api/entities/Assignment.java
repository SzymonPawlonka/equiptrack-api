package com.equiptrack.api.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Table(name="assignments")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Assignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "asset_id", nullable = false)
    private Asset asset;

    @NotNull
    @Column(name="assigned_at",nullable = false)
    private LocalDateTime assignedAt;

    @Column(name="return_date")
    private  LocalDateTime returnDate;

    @Column(name="created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column
    private String notes;

    @PrePersist
    protected void onCreate(){
        this.createdAt=LocalDateTime.now();
        if (this.assignedAt == null) this.assignedAt = LocalDateTime.now();
    }
}
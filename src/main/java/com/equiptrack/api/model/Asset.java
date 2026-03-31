package com.equiptrack.api.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.context.annotation.Primary;

import java.time.LocalDateTime;
import java.util.Date;
@Entity //This class represents table from DB and every object represents one row
@Table(name = "assets") //Tells framework which name from table to use
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Asset {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private long id;
    @Column(name="name")
    private String name;
    @Column(name="serial_number")
    private String serialNumber;
    @Column(name="status")
    private String status;
    @Column(name="created_at")
    private LocalDateTime createdAt;
}

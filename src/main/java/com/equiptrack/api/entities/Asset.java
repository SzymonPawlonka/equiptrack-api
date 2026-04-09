package com.equiptrack.api.entities;
import com.equiptrack.api.enums.AssetStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "assets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Asset {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotBlank
    @Column(name="serial_number", unique = true, nullable = false)
    private String serialNumber;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AssetStatus status = AssetStatus.AVAILABLE;

    @Column(name="created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @NotNull
    @Column(name="purchase_price", nullable = false)
    private BigDecimal purchasePrice;

    @NotNull
    @Column(name="purchase_date", nullable = false)
    private LocalDate purchaseDate;

    @PrePersist //Sets createdAt before insertion into DB
    protected void onCreate(){
        this.createdAt = LocalDateTime.now();
        if(this.status == null){
            this.status = AssetStatus.AVAILABLE;
        }
    }
}

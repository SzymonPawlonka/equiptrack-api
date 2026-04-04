package com.equiptrack.api.entities;
import com.equiptrack.api.enums.AssetStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
    @Column(nullable = false)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotBlank
    @Column(name="serial_number", unique = true, nullable = false)
    private String serialNumber;

    @NotNull
    //Using STRING instead of ORDINAL so if order of statuses inside Enum is changed won't affect DB, it also increases readability of database so instead of number there is Varchar.
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AssetStatus status = AssetStatus.AVAILABLE;

    //No need for NotNull it would cause an error because PrePersist is done after before Hibernate invokes it.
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

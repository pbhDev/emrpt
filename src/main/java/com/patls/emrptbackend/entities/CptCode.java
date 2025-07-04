package com.patls.emrptbackend.entities;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "cpt_codes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CptCode {

    @Id
    @GeneratedValue
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "code", nullable = false, unique = true, length = 20)
    private CptCodeEnum code;

    @Column(name = "category", length = 100)
    private String category;

    @Column(name = "cost", precision = 10, scale = 2)
    private BigDecimal cost;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum CptCodeEnum {
        _97110("97110", "Therapeutic exercises", true, 1),
        _97140("97140", "Manual therapy techniques", true, 1),
        _97530("97530", "Therapeutic activities", true, 1),
        _97116("97116", "Gait training", true, 1),
        _97035("97035", "Ultrasound therapy", true, 1),
        _97112("97112", "Neuromuscular re-education", true, 1),
        _99203("99203", "New patient evaluation (E/M)", false, 1);

        private final String code;
        private final String shortDescription;
        private final boolean isTimeBased;
        private final int units;

        CptCodeEnum(String code, String shortDescription, boolean isTimeBased, int units) {
            this.code = code;
            this.shortDescription = shortDescription;
            this.isTimeBased = isTimeBased;
            this.units = units;
        }

        public String getCode() {
            return code;
        }

        public String getShortDescription() {
            return shortDescription;
        }

        public boolean isTimeBased() {
            return isTimeBased;
        }

        public int getUnits() {
            return units;
        }
    }
}

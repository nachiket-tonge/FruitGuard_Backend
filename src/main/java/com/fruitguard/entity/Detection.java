package com.fruitguard.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "detections")
public class Detection {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(
            fetch = FetchType.LAZY,
            optional = false
    )
    @JoinColumn(
            name = "user_id",
            nullable = false
    )
    private User user;

    @Column(
            nullable = false,
            length = 150
    )
    private String disease;

    @Column(
            nullable = false,
            length = 50
    )
    private String severity;

    @Column(
            precision = 7,
            scale = 3
    )
    private BigDecimal diseasedAreaPct;

    @Lob
    private String mlTreatment;

    @Lob
    private String treatmentPlan;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public String getDisease() {
        return disease;
    }

    public String getSeverity() {
        return severity;
    }

    public BigDecimal getDiseasedAreaPct() {
        return diseasedAreaPct;
    }

    public String getMlTreatment() {
        return mlTreatment;
    }

    public String getTreatmentPlan() {
        return treatmentPlan;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public void setDiseasedAreaPct(
            BigDecimal diseasedAreaPct
    ) {
        this.diseasedAreaPct =
                diseasedAreaPct;
    }

    public void setMlTreatment(
            String mlTreatment
    ) {
        this.mlTreatment =
                mlTreatment;
    }

    public void setTreatmentPlan(
            String treatmentPlan
    ) {
        this.treatmentPlan =
                treatmentPlan;
    }
}
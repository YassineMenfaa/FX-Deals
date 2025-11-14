package com.example.fxdeals.model;

import jakarta.persistence.*;

@Entity
@Table(name = "deal_rejection")
public class DealRejection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int rowNumber;
    private String errorMessage;

    // Constructeur personnalisé pour pouvoir faire : new DealRejection(row, msg)
    public DealRejection(int rowNumber, String errorMessage) {
        this.rowNumber = rowNumber;
        this.errorMessage = errorMessage;
    }

    // Constructeur par défaut requis par JPA
    public DealRejection() {}

    // === Getters & Setters ===
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getRowNumber() { return rowNumber; }
    public void setRowNumber(int rowNumber) { this.rowNumber = rowNumber; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
}
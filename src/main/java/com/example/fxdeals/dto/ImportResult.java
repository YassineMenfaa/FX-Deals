package com.example.fxdeals.dto;

import java.util.List;

public class ImportResult {
    private int savedCount;
    private int validCount;
    private int invalidCount;
    private List<RowError> errors;

    public int getSavedCount() { return savedCount; }
    public void setSavedCount(int savedCount) { this.savedCount = savedCount; }

    public int getValidCount() { return validCount; }
    public void setValidCount(int validCount) { this.validCount = validCount; }

    public int getInvalidCount() { return invalidCount; }
    public void setInvalidCount(int invalidCount) { this.invalidCount = invalidCount; }

    public List<RowError> getErrors() { return errors; }
    public void setErrors(List<RowError> errors) { this.errors = errors; }
}

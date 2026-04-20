package com.dermadata.dto;

import java.util.List;

public class IngredientResult {
    private String inciName;
    private String status; // SAFE, RESTRICTED, PROHIBITED, EXCEEDED, NOT_REGULATED
    private Double detectedConcentration;
    private Double euMaxConcentration;
    private Integer penaltyPoints;
    private String regulationRef;
    private String advantages;
    private String safeAlternatives;
    private String sideEffects;
    private String shampooLimit;
    private String soapLimit;
    private String conditions;
    private Boolean prohibited;
    private Boolean restricted;
    private List<String> aliases;

    public IngredientResult() {}

    public IngredientResult(String inciName, String status, Double detectedConcentration, 
                            Double euMaxConcentration, Integer penaltyPoints, String regulationRef) {
        this.inciName = inciName;
        this.status = status;
        this.detectedConcentration = detectedConcentration;
        this.euMaxConcentration = euMaxConcentration;
        this.penaltyPoints = penaltyPoints;
        this.regulationRef = regulationRef;
    }

    // Getters and Setters
    public String getInciName() { return inciName; }
    public void setInciName(String inciName) { this.inciName = inciName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Double getDetectedConcentration() { return detectedConcentration; }
    public void setDetectedConcentration(Double detectedConcentration) { this.detectedConcentration = detectedConcentration; }
    public Double getEuMaxConcentration() { return euMaxConcentration; }
    public void setEuMaxConcentration(Double euMaxConcentration) { this.euMaxConcentration = euMaxConcentration; }
    public Integer getPenaltyPoints() { return penaltyPoints; }
    public void setPenaltyPoints(Integer penaltyPoints) { this.penaltyPoints = penaltyPoints; }
    public String getRegulationRef() { return regulationRef; }
    public void setRegulationRef(String regulationRef) { this.regulationRef = regulationRef; }
    public String getAdvantages() { return advantages; }
    public void setAdvantages(String advantages) { this.advantages = advantages; }
    public String getSafeAlternatives() { return safeAlternatives; }
    public void setSafeAlternatives(String safeAlternatives) { this.safeAlternatives = safeAlternatives; }
    public String getSideEffects() { return sideEffects; }
    public void setSideEffects(String sideEffects) { this.sideEffects = sideEffects; }
    public String getShampooLimit() { return shampooLimit; }
    public void setShampooLimit(String shampooLimit) { this.shampooLimit = shampooLimit; }
    public String getSoapLimit() { return soapLimit; }
    public void setSoapLimit(String soapLimit) { this.soapLimit = soapLimit; }
    public String getConditions() { return conditions; }
    public void setConditions(String conditions) { this.conditions = conditions; }
    public Boolean getProhibited() { return prohibited; }
    public void setProhibited(Boolean prohibited) { this.prohibited = prohibited; }
    public Boolean getRestricted() { return restricted; }
    public void setRestricted(Boolean restricted) { this.restricted = restricted; }
    public List<String> getAliases() { return aliases; }
    public void setAliases(List<String> aliases) { this.aliases = aliases; }
}

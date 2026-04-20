package com.dermadata.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ingredient_regulation")
public class IngredientRegulation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "inci_name", unique = true)
    private String inciName;

    @Column(name = "max_concentration")
    private Double maxConcentration;

    private Boolean restricted;
    private Boolean prohibited;

    @Column(columnDefinition = "TEXT")
    private String conditions;

    @Column(name = "product_types")
    private String productTypes;

    @Column(name = "regulation_ref")
    private String regulationRef;

    @Column(name = "advantages", columnDefinition = "TEXT")
    private String advantages;

    @Column(name = "safe_alternatives", columnDefinition = "TEXT")
    private String safeAlternatives;

    @Column(name = "side_effects", columnDefinition = "TEXT")
    private String sideEffects;

    @Column(name = "max_limit_shampoo")
    private String maxLimitShampoo;

    @Column(name = "max_limit_soap")
    private String maxLimitSoap;

    public IngredientRegulation() {}

    public IngredientRegulation(String inciName, Double maxConcentration, Boolean restricted, Boolean prohibited, 
                                String conditions, String productTypes, String regulationRef, 
                                String advantages, String safeAlternatives, String sideEffects, 
                                String maxLimitShampoo, String maxLimitSoap) {
        this.inciName = inciName;
        this.maxConcentration = maxConcentration;
        this.restricted = restricted;
        this.prohibited = prohibited;
        this.conditions = conditions;
        this.productTypes = productTypes;
        this.regulationRef = regulationRef;
        this.advantages = advantages;
        this.safeAlternatives = safeAlternatives;
        this.sideEffects = sideEffects;
        this.maxLimitShampoo = maxLimitShampoo;
        this.maxLimitSoap = maxLimitSoap;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getInciName() { return inciName; }
    public void setInciName(String inciName) { this.inciName = inciName; }
    public Double getMaxConcentration() { return maxConcentration; }
    public void setMaxConcentration(Double maxConcentration) { this.maxConcentration = maxConcentration; }
    public Boolean getRestricted() { return restricted; }
    public void setRestricted(Boolean restricted) { this.restricted = restricted; }
    public Boolean getProhibited() { return prohibited; }
    public void setProhibited(Boolean prohibited) { this.prohibited = prohibited; }
    public String getConditions() { return conditions; }
    public void setConditions(String conditions) { this.conditions = conditions; }
    public String getProductTypes() { return productTypes; }
    public void setProductTypes(String productTypes) { this.productTypes = productTypes; }
    public String getRegulationRef() { return regulationRef; }
    public void setRegulationRef(String regulationRef) { this.regulationRef = regulationRef; }
    public String getAdvantages() { return advantages; }
    public void setAdvantages(String advantages) { this.advantages = advantages; }
    public String getSafeAlternatives() { return safeAlternatives; }
    public void setSafeAlternatives(String safeAlternatives) { this.safeAlternatives = safeAlternatives; }
    public String getSideEffects() { return sideEffects; }
    public void setSideEffects(String sideEffects) { this.sideEffects = sideEffects; }
    public String getMaxLimitShampoo() { return maxLimitShampoo; }
    public void setMaxLimitShampoo(String maxLimitShampoo) { this.maxLimitShampoo = maxLimitShampoo; }
    public String getMaxLimitSoap() { return maxLimitSoap; }
    public void setMaxLimitSoap(String maxLimitSoap) { this.maxLimitSoap = maxLimitSoap; }
}

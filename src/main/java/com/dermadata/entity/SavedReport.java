package com.dermadata.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "saved_reports")
public class SavedReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "product_type")
    private String productType;

    @Column(name = "safety_score")
    private Integer safetyScore;

    @Column(name = "score_category")
    private String scoreCategory;

    @Column(name = "analysis_date")
    private LocalDateTime analysisDate;

    @Column(name = "full_report_json", columnDefinition = "TEXT")
    private String fullReportJson;

    @Column(name = "screenshot_data", columnDefinition = "TEXT")
    private String screenshotData;

    public SavedReport() {}

    public SavedReport(String productName, String productType, Integer safetyScore,
                       String scoreCategory, LocalDateTime analysisDate, String fullReportJson) {
        this.productName = productName;
        this.productType = productType;
        this.safetyScore = safetyScore;
        this.scoreCategory = scoreCategory;
        this.analysisDate = analysisDate;
        this.fullReportJson = fullReportJson;
    }

    public SavedReport(String productName, String productType, Integer safetyScore,
                       String scoreCategory, LocalDateTime analysisDate, String fullReportJson,
                       String screenshotData) {
        this(productName, productType, safetyScore, scoreCategory, analysisDate, fullReportJson);
        this.screenshotData = screenshotData;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public String getProductType() { return productType; }
    public void setProductType(String productType) { this.productType = productType; }
    public Integer getSafetyScore() { return safetyScore; }
    public void setSafetyScore(Integer safetyScore) { this.safetyScore = safetyScore; }
    public String getScoreCategory() { return scoreCategory; }
    public void setScoreCategory(String scoreCategory) { this.scoreCategory = scoreCategory; }
    public LocalDateTime getAnalysisDate() { return analysisDate; }
    public void setAnalysisDate(LocalDateTime analysisDate) { this.analysisDate = analysisDate; }
    public String getFullReportJson() { return fullReportJson; }
    public void setFullReportJson(String fullReportJson) { this.fullReportJson = fullReportJson; }
    public String getScreenshotData() { return screenshotData; }
    public void setScreenshotData(String screenshotData) { this.screenshotData = screenshotData; }
}

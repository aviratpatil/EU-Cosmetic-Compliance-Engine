package com.dermadata.controller;

import com.dermadata.entity.SavedReport;
import com.dermadata.repository.SavedReportRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportHistoryController {

    @Autowired
    private SavedReportRepository reportRepo;

    @Autowired
    private ObjectMapper objectMapper;

    @PostMapping("/save")
    public ResponseEntity<?> saveReport(@RequestBody Map<String, Object> payload) {
        try {
            System.out.println(">>> SAVE ATTEMPT RECEIVED <<<");
            System.out.println("Payload keys: " + payload.keySet());
            
            String productNamePrefix = (String) payload.getOrDefault("productName", "Unknown Product");
            String productType = (String) payload.getOrDefault("productType", "Unknown Type");
            Number safetyScoreNum = (Number) payload.get("safetyScore");
            Integer safetyScore = safetyScoreNum != null ? safetyScoreNum.intValue() : 0;
            String scoreCategory = (String) payload.get("scoreCategory");
            String screenshotData = (String) payload.getOrDefault("screenshotData", null);

            System.out.println("Product: " + productNamePrefix + " | Score: " + safetyScore + " | Screenshot: " + (screenshotData != null ? "YES (" + screenshotData.length() + " chars)" : "NO"));

            // Remove screenshotData from payload before serializing fullReportJson
            payload.remove("screenshotData");
            String fullJson = objectMapper.writeValueAsString(payload);
            System.out.println("Serialized fullReportJson length: " + fullJson.length());

            SavedReport report = new SavedReport(
                productNamePrefix,
                productType,
                safetyScore,
                scoreCategory,
                LocalDateTime.now(),
                fullJson,
                screenshotData
            );

            SavedReport saved = reportRepo.save(report);
            System.out.println(">>> SAVE SUCCESSFUL: ID " + saved.getId() + " <<<");
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            System.err.println("!!! SAVE FAILED !!!");
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Failed to save report: " + e.getMessage());
        }
    }

    @GetMapping("/history")
    public ResponseEntity<List<SavedReport>> getHistory() {
        return ResponseEntity.ok(reportRepo.findAll());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteReport(@PathVariable Long id) {
        reportRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }
}

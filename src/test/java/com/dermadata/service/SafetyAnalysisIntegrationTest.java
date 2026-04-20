package com.dermadata.service;

import com.dermadata.dto.AnalysisReport;
import com.dermadata.dto.IngredientInput;
import com.dermadata.dto.IngredientResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class SafetyAnalysisIntegrationTest {

    @Autowired
    private SafetyScoreEngineService engine;

    @Test
    void verifyAquaIsSafe() {
        IngredientInput input = new IngredientInput();
        input.setInciName("AQUA");
        input.setConcentration(60.0);

        AnalysisReport report = engine.analyze(List.of(input), "Shampoo");

        assertEquals(100, report.getSafetyScore(), "Aqua should be 100% safe");
        assertEquals("SAFE", report.getScoreCategory());
        
        IngredientResult aquaResult = report.getIngredientResults().get(0);
        assertEquals("AQUA", aquaResult.getInciName());
        assertEquals("SAFE", aquaResult.getStatus());
        assertEquals(0, aquaResult.getPenaltyPoints());
    }

    @Test
    void verifyFormaldehydeIsProhibited() {
        IngredientInput input = new IngredientInput();
        input.setInciName("FORMALDEHYDE");
        input.setConcentration(0.1);

        AnalysisReport report = engine.analyze(List.of(input), "Conditioner");

        assertTrue(report.getSafetyScore() <= 40, "Formaldehyde must result in a danger score");
        assertEquals("DANGER", report.getScoreCategory());
        assertTrue(report.getHardCapApplied());
        
        IngredientResult result = report.getIngredientResults().get(0);
        assertEquals("PROHIBITED", result.getStatus());
    }

    @Test
    void verifyMethylparabenIsRestrictedAndPenalized() {
        IngredientInput input = new IngredientInput();
        input.setInciName("METHYLPARABEN");
        input.setConcentration(0.2); // Within 0.4% limit

        AnalysisReport report = engine.analyze(List.of(input), "Soap");

        // 100 - 5 (Restricted penalty) = 95
        assertEquals(95, report.getSafetyScore(), "Methylparaben should have a base penalty even if within limits");
        assertEquals("SAFE", report.getScoreCategory()); // 95 is still safe category but with penalty
        
        IngredientResult result = report.getIngredientResults().get(0);
        assertEquals("RESTRICTED", result.getStatus());
        assertEquals(5, result.getPenaltyPoints());
    }

    @Test
    void verifySlsIsRestrictedAndPenalized() {
        IngredientInput input = new IngredientInput();
        input.setInciName("SODIUM LAURYL SULFATE");
        input.setConcentration(5.0); // Within 15% limit

        AnalysisReport report = engine.analyze(List.of(input), "Shampoo");

        // 100 - 5 (Restricted penalty) = 95
        assertEquals(95, report.getSafetyScore());
        
        IngredientResult result = report.getIngredientResults().get(0);
        assertEquals("RESTRICTED", result.getStatus());
        assertEquals(5, result.getPenaltyPoints());
    }
}

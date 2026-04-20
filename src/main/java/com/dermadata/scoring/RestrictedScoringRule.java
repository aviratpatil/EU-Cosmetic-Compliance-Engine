package com.dermadata.scoring;

import com.dermadata.dto.IngredientResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Applies a penalty for ingredients that are marked as RESTRICTED,
 * even if they haven't exceeded their concentration limit yet.
 * This ensures restricted chemicals are flagged as potential risks.
 */
@Component
public class RestrictedScoringRule implements ScoringRule {

    @Value("${scoring.penalty.restricted:5}")
    private int penaltyPoints;

    @Override
    public int calculatePenalty(IngredientResult result) {
        if ("RESTRICTED".equalsIgnoreCase(result.getStatus())) {
            return penaltyPoints;
        }
        return 0;
    }
}

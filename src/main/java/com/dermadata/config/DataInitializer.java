package com.dermadata.config;

import com.dermadata.entity.IngredientRegulation;
import com.dermadata.entity.CombinationRule;
import com.dermadata.repository.IngredientRegulationRepository;
import com.dermadata.repository.CombinationRuleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(IngredientRegulationRepository regRepo, 
                                       CombinationRuleRepository ruleRepo) {
        return args -> {
            if (regRepo.count() == 0) {
                System.out.println("Seeding ingredient regulations...");
                regRepo.saveAll(Arrays.asList(
                    // name, maxConc, restricted, prohibited, conditions, productTypes, regRef, advantages, safeAlts, sideEffects, shampooLimit, soapLimit
                    new IngredientRegulation("AQUA", 100.0, false, false, "Universal solvent", "Shampoo,Soap,Conditioner", null, "Universal solvent, hydrates", "Hydrosols; Aloe juice; Rose water", "Microbial growth risk", "No limit", "No limit"),
                    new IngredientRegulation("GLYCERIN", 100.0, false, false, "Humectant", "Shampoo,Soap,Conditioner", null, "Humectant, moisturizing", "Honey; Aloe vera; Sorbitol", "Sticky feel at high levels", "No limit", "No limit"),
                    new IngredientRegulation("ALOE VERA EXTRACT", 100.0, false, false, "Botanical", "Shampoo,Soap,Conditioner", null, "Soothing, moisturizing", "Chamomile extract; Cucumber extract", "Preservation challenges", "No limit", "No limit"),
                    new IngredientRegulation("NEEM EXTRACT", 100.0, false, false, "Botanical", "Shampoo,Soap,Conditioner", null, "Antimicrobial, dandruff control", "Tea tree oil; Tulsi extract", "Strong odor, allergen risk", "No limit", "No limit"),
                    new IngredientRegulation("AMLA EXTRACT", 100.0, false, false, "Botanical", "Shampoo,Soap,Conditioner", null, "Antioxidant rich, strengthens hair", "Vitamin C; Hibiscus extract", "Mild staining possible", "No limit", "No limit"),
                    new IngredientRegulation("HIBISCUS EXTRACT", 100.0, false, false, "Botanical", "Shampoo,Soap,Conditioner", null, "Nourishes hair, adds shine", "Amla extract; Rose water", null, "No limit", "No limit"),
                    new IngredientRegulation("BHRINGRAJ EXTRACT", 100.0, false, false, "Botanical", "Shampoo,Soap,Conditioner", null, "Promotes hair growth", "Neem extract; Tulsi extract", null, "No limit", "No limit"),
                    new IngredientRegulation("TULSI EXTRACT", 100.0, false, false, "Botanical", "Shampoo,Soap,Conditioner", null, "Antimicrobial, soothing", "Neem extract; Aloe vera", "Strong scent", "No limit", "No limit"),
                    new IngredientRegulation("COCONUT OIL", 100.0, false, false, "Botanical Oil", "Shampoo,Soap,Conditioner", null, "Deep conditioning", "Argan oil; Jojoba oil", "Can be comedogenic", "No limit", "No limit"),
                    new IngredientRegulation("ALMOND OIL", 100.0, false, false, "Botanical Oil", "Shampoo,Soap,Conditioner", null, "Nourishing, emollient", "Coconut oil; Argan oil", "Nut allergen risk", "No limit", "No limit"),
                    new IngredientRegulation("ARGAN OIL", 100.0, false, false, "Botanical Oil", "Shampoo,Soap,Conditioner", null, "Conditioning, shine", "Jojoba oil; Coconut oil", "Expensive", "No limit", "No limit"),
                    new IngredientRegulation("SHEA BUTTER", 100.0, false, false, "Botanical Butter", "Soap,Conditioner", null, "Deep moisturizing", "Cocoa butter; Mango butter", "Heavy texture", "No limit", "No limit"),
                    new IngredientRegulation("COCOA BUTTER", 100.0, false, false, "Botanical Butter", "Soap,Conditioner", null, "Emollient, protective", "Shea butter; Mango butter", "Can be comedogenic", "No limit", "No limit"),
                    new IngredientRegulation("HONEY", 100.0, false, false, "Humectant", "Shampoo,Soap,Conditioner", null, "Nourishing, humectant", "Glycerin; Aloe vera", "Sticky texture", "No limit", "No limit"),
                    new IngredientRegulation("MILK PROTEIN", 100.0, false, false, "Protein", "Shampoo,Conditioner", null, "Nourishing, conditioning", "Rice protein; Soy protein", "Animal-derived", "No limit", "No limit"),
                    new IngredientRegulation("SILK PROTEIN", 100.0, false, false, "Protein", "Shampoo,Conditioner", null, "Smooth feel, shine", "Keratin; Wheat protein", "Animal-derived", "No limit", "No limit"),
                    new IngredientRegulation("HYDROLYZED KERATIN", 100.0, false, false, "Protein", "Shampoo,Conditioner", null, "Strengthens hair", "Hydrolyzed wheat protein; Silk protein", "Animal-derived", "No limit", "No limit"),
                    new IngredientRegulation("VITAMIN E (TOCOPHEROL)", 100.0, false, false, "Antioxidant", "Shampoo,Soap,Conditioner", null, "Antioxidant, skin conditioning", "Vitamin C; Rosemary extract", null, "No limit", "No limit"),
                    new IngredientRegulation("VITAMIN C (ASCORBIC ACID)", 100.0, false, false, "Antioxidant", "Shampoo,Soap,Conditioner", null, "Antioxidant, brightening", "Vitamin E; Niacinamide", "Unstable in water", "No limit", "No limit"),
                    new IngredientRegulation("NIACINAMIDE", 100.0, false, false, "Vitamin B3", "Shampoo,Soap,Conditioner", null, "Brightening, barrier repair", "Vitamin C; Panthenol", null, "No limit", "No limit"),
                    new IngredientRegulation("BIOTIN", 100.0, false, false, "Vitamin B7", "Shampoo,Conditioner", null, "Supports hair growth", "Keratin; Panthenol", null, "No limit", "No limit"),
                    new IngredientRegulation("CAFFEINE", 100.0, false, false, "Active", "Shampoo", null, "Stimulates scalp", "Green tea extract", null, "No limit", "No limit"),
                    new IngredientRegulation("CHARCOAL / CLAY", 100.0, false, false, "Absorbent", "Shampoo,Soap", null, "Deep cleansing, detox", "Kaolin; Bentonite", "Can be drying", "No limit", "No limit"),
                    new IngredientRegulation("CETEARYL ALCOHOL", 100.0, false, false, "Emulsion stabilizer", "Conditioner", null, "Thickener, emollient", "Stearyl alcohol", null, "No limit", "No limit"),
                    new IngredientRegulation("DIMETHICONE", 100.0, false, false, "Silicone", "Shampoo,Conditioner", null, "Smooth feel, conditioning", "Argan oil; Jojoba oil", "Non-biodegradable", "No limit", "No limit"),
                    new IngredientRegulation("CERAMIDE", 100.0, false, false, "Lipid", "Shampoo,Conditioner", null, "Restores barrier", "Shea butter; Rice bran oil", "Expensive", "No limit", "No limit"),
                    new IngredientRegulation("FRAGRANCE (PARFUM)", 1.0, true, false, "Fragrance", "Shampoo,Soap,Conditioner", null, "Consumer appeal", "Essential oils", "Allergies, sensitization", "Depends on allergens (~0.01\u20131%)", "Depends on allergens (~0.01\u20131%)"),
                    new IngredientRegulation("CITRIC ACID", 0.2, true, false, "pH adjuster", "Shampoo,Soap,Conditioner", null, "pH control only", "Lactic acid", "Can irritate skin", "0.2% (pH control)", "0.2% (pH control)"),
                    new IngredientRegulation("MENTHOL", 1.0, true, false, "Cooling agent", "Shampoo,Soap", null, "Cooling sensation", "Peppermint oil", "High concentrations cause irritation", "\u22641%", "\u22641%"),
                    new IngredientRegulation("TEA TREE OIL", 2.0, true, false, "Essential Oil", "Shampoo,Soap", null, "Antimicrobial", "Neem oil", "Allergen limits apply", "1\u20132%", "1\u20132%"),
                    new IngredientRegulation("LEMON/ORANGE EXTRACT (CITRUS OILS)", 5.0, true, false, "Botanical", "Shampoo,Soap", null, "Antioxidant, fragrance", "Aloe vera", "Photosensitivity risk", "2\u20135%", "2\u20135%"),
                    new IngredientRegulation("UV FILTERS", 2.0, true, false, "Sun protection", "Shampoo,Conditioner", null, "UV protection", "Zinc oxide", "Strict limits vary per compound", "~2%", "Not applicable"),
                    new IngredientRegulation("BEHENTRIMONIUM CHLORIDE", 5.0, true, false, "Conditioner", "Conditioner", null, "Detangling, conditioning", "Guar hydroxypropyltrimonium chloride", "Irritant at high concentrations", "Max ~5%", "Not applicable"),
                    new IngredientRegulation("SODIUM LAURYL SULFATE", 15.0, true, false, "Primary surfactant", "Shampoo,Soap", null, "Strong foaming, cleansing", "Coco-glucoside", "Irritation monitored", "Allowed (typically 8–9%)", "Allowed"),
                    new IngredientRegulation("SODIUM LAURETH SULFATE", 15.0, true, false, "Ethoxylated surfactant", "Shampoo,Soap", null, "Gentle foaming", "Decyl glucoside", "Must control 1,4-dioxane", "Allowed (typically 8–9%)", "Allowed"),
                    new IngredientRegulation("METHYLPARABEN", 0.4, true, false, "Preservative", "Shampoo,Soap,Conditioner", "Annex V/12", "Broad-spectrum antimicrobial", "Sodium benzoate", "Endocrine disruption concern", "0.4%", "0.4%"),
                    new IngredientRegulation("FORMALDEHYDE", 0.0, false, true, "Banned as cosmetic ingredient", "Shampoo,Soap,Conditioner", "Annex II/1577", "Preservative (historical)", "Phenoxyethanol", "Carcinogenic, severe allergen", "Banned", "Banned"),
                    new IngredientRegulation("DMDM HYDANTOIN", 0.6, true, false, "Formaldehyde releaser", "Shampoo,Soap", "Annex V/13", "Preservative", "Sodium benzoate", "Formaldehyde release hazards", "0.6%", "0.6%"),
                    new IngredientRegulation("TITANIUM DIOXIDE", 1.0, true, false, "Opacifier", "Shampoo,Soap", null, "Opacifier, whitening", "Zinc oxide", "Restricted in spray/inhalation", "~1%", "~1%"),
                    new IngredientRegulation("PANTHENOL (PRO-VITAMIN B5)", 1.0, false, false, "Humectant", "Shampoo,Soap", null, "Moisturizing", "Aloe vera", null, "\u22641%", "\u22640.5%"),
                    new IngredientRegulation("ZINC PYRITHIONE", 1.0, true, true, "Banned in EU as of 2022", "Shampoo", "Annex II", "Anti-dandruff", "Tea tree oil", "Environmental persistence", "Banned in EU", "Not used"),
                    new IngredientRegulation("PHENOXYETHANOL", 1.0, true, false, "Preservative", "Shampoo,Soap", null, "Broad-spectrum antimicrobial", "Sodium benzoate", "Mild irritant", "\u22641%", "\u22641%"),
                    new IngredientRegulation("MICROPLASTICS", 0.0, true, true, "Banned in EU", "Shampoo,Soap", "Annex II", "Exfoliation", "Apricot kernel", "Environmental pollution", "Banned in EU", "Banned in EU")
                ));
            }

            if (ruleRepo.count() == 0) {
                System.out.println("Seeding combination rules...");
                CombinationRule rule = new CombinationRule();
                rule.setIngredientA("SODIUM LAURYL SULFATE");
                rule.setIngredientB("METHYLISOTHIAZOLINONE");
                rule.setCondition("SLS enhances penetration of sensitizing preservatives");
                rule.setSafeConcentrationA(1.0);
                rule.setRequiredConcentrationB(0.0015);
                rule.setExplanation("SLS disrupts skin barrier, increasing penetration of MIT.");
                rule.setSource("SCCS/1521/13");
                ruleRepo.save(rule);
            }
        };
    }
}

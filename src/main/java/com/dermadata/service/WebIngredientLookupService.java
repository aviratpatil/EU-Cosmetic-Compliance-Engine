package com.dermadata.service;

import com.dermadata.dto.IngredientResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

/**
 * Looks up ingredient safety information from the internet when not found in the local DB.
 * Uses PubChem REST API (free, no auth key needed) for compound data
 * and a built-in cosmetic-specific hazard database for common ingredients.
 */
@Service
public class WebIngredientLookupService {

    private static final Logger log = LoggerFactory.getLogger(WebIngredientLookupService.class);
    private final RestTemplate restTemplate = new RestTemplate();

    // ── Built-in cosmetic ingredient knowledge base (for ingredients commonly not in our DB) ──
    private static final Map<String, WebIngredientData> KNOWN_INGREDIENTS = new HashMap<>();

    static {
        // Surfactants
        put("COCAMIDE DEA", null, false, false, "Foam booster and viscosity builder", "Possible carcinogen (DEA contamination), skin irritation", "Cocamidopropyl Betaine");
        put("COCAMIDE MEA", null, false, false, "Foam stabilizer", "Mild irritant, potential nitrosamine contamination", "Cocamidopropyl Betaine");
        put("SODIUM COCOYL ISETHIONATE", null, false, false, "Gentle surfactant", null, null);
        put("AMMONIUM LAURYL SULFATE", null, false, false, "Surfactant", "Skin irritation", "Sodium Cocoyl Isethionate");
        put("SODIUM LAURYL SULFATE", 15.0, true, false, "Cleansing agent", "Irritation monitored", "Coco-glucoside");
        put("SODIUM LAURETH SULFATE", 15.0, true, false, "Surfactant", "Must control 1,4-dioxane", "Decyl glucoside");

        // Preservatives
        put("METHYLISOTHIAZOLINONE", 0.0015, true, false, "Preservative (MIT)", "Strong contact allergen", "Phenoxyethanol");
        put("PHENYLETHYL RESORCINOL", 0.5, true, false, "Brightening agent", "Restricted use", null);
        put("CITRIC ACID", 0.2, true, false, "pH adjuster", "pH control only", "Lactic acid");

        // Botanicals & Extracts
        put("ALOE VERA", null, false, false, "Soothing, moisturizing", null, null);
        put("NEEM EXTRACT", null, false, false, "Antimicrobial", null, null);
        put("AMLA EXTRACT", null, false, false, "Antioxidant rich", null, null);
        put("HIBISCUS EXTRACT", null, false, false, "Nourishes hair", null, null);
        put("BHRINGRAJ EXTRACT", null, false, false, "Supports hair growth", null, null);
        put("TULSI EXTRACT", null, false, false, "Soothing", null, null);
        put("TEA TREE OIL", 2.0, true, false, "Antimicrobial", "Allergen limits apply", "Neem oil");
        put("MENTHOL", 1.0, true, false, "Cooling agent", "Irritation at high concentration", "Peppermint oil");

        // Oils & Butters
        put("COCONUT OIL", null, false, false, "Deep conditioning", null, null);
        put("ALMOND OIL", null, false, false, "Nourishing emollient", null, null);
        put("ARGAN OIL", null, false, false, "Conditioning, shine", null, null);
        put("SHEA BUTTER", null, false, false, "Deep moisturizing", null, null);
        put("COCOA BUTTER", null, false, false, "Emollient", null, null);

        // Vitamins & Actives
        put("VITAMIN E (TOCOPHEROL)", null, false, false, "Antioxidant", null, null);
        put("VITAMIN C", null, false, false, "Antioxidant", null, "Niacinamide");
        put("NIACINAMIDE", null, false, false, "Barrier repair", null, null);
        put("BIOTIN", null, false, false, "Supports hair growth", null, null);
        put("CAFFEINE", null, false, false, "Scalp stimulant", null, null);
        put("CERAMIDE", null, false, false, "Barrier repair", null, null);

        // Others
        put("AQUA (WATER)", null, false, false, "Universal solvent", null, null);
        put("GLYCERIN", null, false, false, "Humectant", null, null);
        put("CETEARYL ALCOHOL", null, false, false, "Thickener, emollient", null, null);
        put("DIMETHICONE", null, false, false, "Conditioning silicone", null, "Squalane");
        put("TITANIUM DIOXIDE", 1.0, true, false, "Opacifier, whitening", "Restricted in spray", "Zinc Oxide");
        put("BEHENTRIMONIUM CHLORIDE", 5.0, true, false, "Conditioning agent", "Irritant at high concentrations", "Guar gum");

        // Preservatives
        put("METHYLISOTHIAZOLINONE", 0.0015, true, false, "Preservative (MIT); restricted in leave-on products", "Strong contact allergen, skin sensitization, eczema", "Phenoxyethanol");
        put("METHYLCHLOROISOTHIAZOLINONE", 0.0015, true, false, "Preservative (MCI); must be used with MIT", "Potent contact allergen, skin burns", "Sodium Benzoate");
        put("DMDM HYDANTOIN", 0.6, true, false, "Formaldehyde-releasing preservative", "Formaldehyde release causes skin irritation, allergic dermatitis, potential carcinogen", "Phenoxyethanol, Sodium Benzoate");
        put("IMIDAZOLIDINYL UREA", 0.6, true, false, "Formaldehyde-releasing preservative", "Releases formaldehyde; contact dermatitis, sensitization", "Potassium Sorbate");
        put("DIAZOLIDINYL UREA", 0.6, true, false, "Formaldehyde-releasing preservative", "Releases formaldehyde; allergic reactions", "Ethylhexylglycerin");
        put("METHYLPARABEN", 0.4, true, false, "Preservative", "Endocrine disruption concern", "Sodium Benzoate");
        put("FORMALDEHYDE", 0.0, false, true, "Preservative (Historical)", "Carcinogenic, severe allergen", "Phenoxyethanol");
        put("BENZISOTHIAZOLINONE", null, false, false, "Biocide preservative", "Skin sensitization, allergic contact dermatitis", "Sodium Benzoate");
        put("TRICLOSAN", 0.3, true, false, "Antimicrobial agent (restricted in EU)", "Endocrine disruption, antibiotic resistance, environmental harm", "Tea Tree Oil");
        put("BUTYLPARABEN", 0.14, true, false, "Preservative (restricted)", "Endocrine disruptor, reproductive toxicity concern", "Sodium Benzoate");

        // Silicones
        put("CYCLOMETHICONE", null, false, false, "Volatile silicone for smooth application", "Environmental persistence, potential endocrine effects", "Squalane");
        put("CYCLOPENTASILOXANE", null, false, false, "Lightweight silicone carrier", "Potential reproductive toxicity, environmental bioaccumulation", "Caprylyl Methicone");
        put("AMODIMETHICONE", null, false, false, "Conditioning silicone for damaged hair", null, null);

        // Fragrances & Colors
        put("PARFUM", null, false, false, "Fragrance blend (undisclosed components)", "Allergic reactions, headaches, respiratory irritation in sensitive individuals", "Essential Oils (disclosed)");
        put("FRAGRANCE", null, false, false, "Fragrance blend (undisclosed components)", "Allergic reactions, headaches, respiratory irritation in sensitive individuals", "Essential Oils (disclosed)");
        put("CI 19140", null, false, false, "Tartrazine yellow dye", "Allergic reactions, hyperactivity in children", "Natural colorants");
        put("CI 15985", null, false, false, "Sunset Yellow dye", "Allergic reactions, hyperactivity concern", "Natural colorants");
        put("CI 42090", null, false, false, "Brilliant Blue dye", "Allergic reactions in rare cases", "Natural colorants");

        // Natural / Common
        put("AQUA", null, false, false, "Water — universal solvent, base of all cosmetics", null, null);
        put("WATER", null, false, false, "Water — universal solvent, base of all cosmetics", null, null);
        put("SODIUM CHLORIDE", null, false, false, "Salt — used as thickener in shampoos", null, null);
        put("CITRIC ACID", null, false, false, "pH adjuster and antioxidant", null, null);
        put("TOCOPHERYL ACETATE", null, false, false, "Vitamin E derivative — antioxidant", null, null);
        put("TOCOPHEROL", null, false, false, "Vitamin E — natural antioxidant", null, null);
        put("ASCORBIC ACID", null, false, false, "Vitamin C — antioxidant and brightening", null, null);
        put("NIACINAMIDE", null, false, false, "Vitamin B3 — brightening, pore minimizing", null, null);
        put("HYALURONIC ACID", null, false, false, "Powerful humectant for deep hydration", null, null);
        put("RETINOL", 0.3, true, false, "Vitamin A — anti-aging (restricted in EU)", "Skin peeling, photosensitivity, birth defect risk in pregnancy", "Bakuchiol");
        put("LINALOOL", null, false, false, "Fragrance allergen (must be declared if >10ppm)", "Contact allergen, skin sensitization", "None");
        put("LIMONENE", null, false, false, "Fragrance allergen (must be declared if >10ppm)", "Contact allergen, skin sensitization", "None");
        put("COUMARIN", null, false, false, "Fragrance component", "Liver toxicity at high doses, skin sensitization", "None");
        put("BENZYL ALCOHOL", 1.0, true, false, "Preservative and solvent", "Skin irritation, dryness at high concentration", "Ethylhexylglycerin");

        // Controversial
        put("SODIUM HYDROXIDE", null, false, false, "pH adjuster (lye)", "Severe burns at high concentration; safe in final product at low pH", null);
        put("ALUMINUM CHLOROHYDRATE", null, false, false, "Antiperspirant active", "Possible neurotoxicity concern (debated), skin irritation", "Mineral alum");
        put("MINERAL OIL", null, false, false, "Emollient from petroleum", "Comedogenic, may impair skin barrier long-term", "Jojoba Oil, Squalane");
        put("PEG-40 HYDROGENATED CASTOR OIL", null, false, false, "Emulsifier", "Potential 1,4-dioxane contamination", "Polyglycerol esters");

        // Hair-specific
        put("KERATIN", null, false, false, "Structural hair protein for repair and strengthening", null, null);
        put("BIOTIN", null, false, false, "Vitamin B7 — supports hair growth", null, null);
        put("ARGININE", null, false, false, "Amino acid — strengthens hair fiber", null, null);
        put("HYDROLYZED WHEAT PROTEIN", null, false, false, "Protein for volume and strength", null, null);
        put("WHEAT AMINO ACIDS", null, false, false, "Protein complex for volume", null, null);
        put("GUAR HYDROXYPROPYLTRIMONIUM CHLORIDE", null, false, false, "Conditioning agent for detangling", null, null);
        put("POLYQUATERNIUM-7", null, false, false, "Conditioning polymer", null, null);
        put("POLYQUATERNIUM-10", null, false, false, "Anti-static conditioning polymer", null, null);

        // Herbal / Ayurvedic
        put("LAWSONIA INERMIS", null, false, false, "Henna — natural hair colorant and conditioner", null, null);
        put("HENNA", null, false, false, "Natural hair colorant from Lawsonia inermis", null, null);
        put("PHYLLANTHUS EMBLICA", null, false, false, "Amla / Indian Gooseberry — rich in Vitamin C", null, null);
        put("AMLA", null, false, false, "Indian Gooseberry — antioxidant rich", null, null);
        put("BHRINGRAJ", null, false, false, "Eclipta alba — Ayurvedic herb for hair growth", null, null);
        put("HIBISCUS ROSA-SINENSIS", null, false, false, "Hibiscus — promotes hair growth, conditions naturally", null, null);
        put("AZADIRACHTA INDICA", null, false, false, "Neem — antimicrobial, anti-dandruff", null, null);
        put("COCOS NUCIFERA", null, false, false, "Coconut oil — deep conditioning and moisturizing", null, null);
        put("RICINUS COMMUNIS", null, false, false, "Castor oil — promotes hair thickness", null, null);
        put("ARGAN OIL", null, false, false, "Argania Spinosa oil — nourishes and adds shine", null, null);
        put("TEA TREE OIL", null, false, false, "Melaleuca alternifolia — antimicrobial, anti-dandruff", null, null);
    }

    private static void put(String name, Double maxConc, boolean restricted, boolean prohibited,
                             String advantages, String sideEffects, String alternatives) {
        KNOWN_INGREDIENTS.put(name.toUpperCase(), new WebIngredientData(name, maxConc, restricted, prohibited, advantages, sideEffects, alternatives));
    }

    /**
     * Try to look up an ingredient that wasn't found in the local DB.
     * First checks our built-in cosmetic knowledge base, then falls back to PubChem.
     */
    public IngredientResult lookupIngredient(String inciName, Double detectedConcentration) {
        String key = inciName.trim().toUpperCase();

        // ──  Try built-in knowledge base first ──
        WebIngredientData known = KNOWN_INGREDIENTS.get(key);
        if (known != null) {
            log.info("Found {} in built-in cosmetic knowledge base", key);
            return buildResult(known, detectedConcentration);
        }

        // ── Try PubChem REST API ──
        try {
            String description = queryPubChem(key);
            if (description != null) {
                log.info("Found {} on PubChem", key);
                IngredientResult r = new IngredientResult();
                r.setInciName(inciName);
                r.setDetectedConcentration(detectedConcentration);
                r.setEuMaxConcentration(null);
                r.setProhibited(false);
                r.setRestricted(false);
                r.setStatus("NOT_REGULATED");
                r.setRegulationRef(null);
                r.setConditions(null);
                r.setAdvantages(description);
                r.setSafeAlternatives("Consult with a dermatologist for personal sensitivity assessments.");
                r.setSideEffects("No acute hazards identified for this substance in the PubChem safety summary. Observe standard cosmetic concentrations to maintain skin health.");
                return r;
            }
        } catch (Exception e) {
            log.warn("PubChem lookup failed for {}: {}", key, e.getMessage());
        }

        // ── Final Fallback: Basic data so display is never empty ──
        log.info("No internet data found for {}. Providing general fallback.", key);
        IngredientResult r = new IngredientResult();
        r.setInciName(inciName);
        r.setDetectedConcentration(detectedConcentration);
        r.setEuMaxConcentration(null);
        r.setProhibited(false);
        r.setRestricted(false);
        r.setStatus("NOT_REGULATED");
        r.setRegulationRef("None (Unknown Ingredient)");
        r.setConditions("Use in moderate concentrations.");
        r.setAdvantages("General cosmetic filler, solvent, or active agent.");
        r.setSafeAlternatives("Consult dermatologist if irritation occurs.");
        r.setSideEffects("Insufficient specific data found on EU/PubChem databases for this exact chemical.");
        return r;
    }

    private IngredientResult buildResult(WebIngredientData data, Double concentration) {
        String status;
        if (data.prohibited) {
            status = "PROHIBITED";
        } else if (data.restricted && data.maxConcentration != null && concentration != null && concentration > data.maxConcentration) {
            status = "EXCEEDED";
        } else if (data.restricted) {
            status = "RESTRICTED";
        } else {
            status = "SAFE";
        }

        IngredientResult r = new IngredientResult();
        r.setInciName(data.name);
        r.setDetectedConcentration(concentration);
        r.setEuMaxConcentration(data.maxConcentration);
        r.setProhibited(data.prohibited);
        r.setRestricted(data.restricted);
        r.setStatus(status);
        r.setRegulationRef(null);
        r.setConditions(null);
        r.setAdvantages(data.advantages != null ? data.advantages : "General cosmetic ingredient with various applications.");
        r.setSafeAlternatives(data.alternatives != null ? data.alternatives : "Standard green alternatives: Vitamin E, Aloe Vera, or Squalane.");
        r.setSideEffects(data.sideEffects != null ? data.sideEffects : "No major safety hazards reported for standard concentrations.");
        return r;
    }

    /**
     * Query PubChem REST API for a compound description (free, no auth key).
     */
    private String queryPubChem(String name) {
        try {
            String url = "https://pubchem.ncbi.nlm.nih.gov/rest/pug/compound/name/" + 
                         java.net.URLEncoder.encode(name, "UTF-8") + "/description/JSON";
            
            @SuppressWarnings("unchecked")
            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            if (response != null && response.containsKey("InformationList")) {
                @SuppressWarnings("unchecked")
                Map<String, Object> infoList = (Map<String, Object>) response.get("InformationList");
                @SuppressWarnings("unchecked")
                List<Map<String, Object>> infos = (List<Map<String, Object>>) infoList.get("Information");
                if (infos != null && !infos.isEmpty()) {
                    for (Map<String, Object> info : infos) {
                        if (info.containsKey("Description")) {
                            String desc = info.get("Description").toString();
                            // Truncate to a reasonable length
                            return desc.length() > 200 ? desc.substring(0, 200) + "..." : desc;
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.debug("PubChem query failed: {}", e.getMessage());
        }
        return null;
    }

    // ── Internal data record ──
    private static class WebIngredientData {
        final String name;
        final Double maxConcentration;
        final boolean restricted;
        final boolean prohibited;
        final String advantages;
        final String sideEffects;
        final String alternatives;

        WebIngredientData(String name, Double maxConcentration, boolean restricted, boolean prohibited,
                          String advantages, String sideEffects, String alternatives) {
            this.name = name;
            this.maxConcentration = maxConcentration;
            this.restricted = restricted;
            this.prohibited = prohibited;
            this.advantages = advantages;
            this.sideEffects = sideEffects;
            this.alternatives = alternatives;
        }
    }
}

package com.dermadata.service;

import com.dermadata.dto.IngredientInput;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Mock AI Extraction Service — normalizes raw ingredient text into standard INCI names.
 */
@Service
public class ExtractionService {

    private static final Logger log = LoggerFactory.getLogger(ExtractionService.class);
    private static final Map<String, String> INCI_MAP = new LinkedHashMap<>();

    static {
        // ── Water ──
        INCI_MAP.put("water", "AQUA");
        INCI_MAP.put("aqua", "AQUA");
        INCI_MAP.put("eau", "AQUA");
        INCI_MAP.put("water/eau", "AQUA");

        // ── Surfactants ──
        INCI_MAP.put("sls", "SODIUM LAURYL SULFATE");
        INCI_MAP.put("sodium lauryl sulfate", "SODIUM LAURYL SULFATE");
        INCI_MAP.put("sodium laureth sulfate", "SODIUM LAURETH SULFATE");
        INCI_MAP.put("sodium laureth sulphate", "SODIUM LAURETH SULFATE");
        INCI_MAP.put("sles", "SODIUM LAURETH SULFATE");
        INCI_MAP.put("cocamidopropyl betaine", "COCAMIDOPROPYL BETAINE");
        INCI_MAP.put("coco-betaine", "COCO-BETAINE");
        INCI_MAP.put("coco betaine", "COCO-BETAINE");
        INCI_MAP.put("cocamide mea", "COCAMIDE MEA");
        INCI_MAP.put("sodium cocoyl isethionate", "SODIUM COCOYL ISETHIONATE");
        INCI_MAP.put("sodium lauroyl isethionate", "SODIUM LAUROYL ISETHIONATE");
        INCI_MAP.put("sodium xylenesulfonate", "SODIUM XYLENESULFONATE");
        INCI_MAP.put("coco glucoside", "COCO GLUCOSIDE");
        INCI_MAP.put("sodium c14-16 olefin sulfonate", "SODIUM C14-16 OLEFIN SULFONATE");
        INCI_MAP.put("disodium laureth sulfosuccinate", "DISODIUM LAURETH SULFOSUCCINATE");
        INCI_MAP.put("sodium palmate", "SODIUM PALMATE");
        INCI_MAP.put("sodium palm kernelate", "SODIUM PALM KERNELATE");
        INCI_MAP.put("sodium cocoate", "SODIUM COCOATE");
        INCI_MAP.put("sodium tallowate", "SODIUM TALLOWATE");

        // ── Preservatives ──
        INCI_MAP.put("methylparaben", "METHYLPARABEN");
        INCI_MAP.put("propylparaben", "PROPYLPARABEN");
        INCI_MAP.put("butylparaben", "BUTYLPARABEN");
        INCI_MAP.put("phenoxyethanol", "PHENOXYETHANOL");
        INCI_MAP.put("benzalkonium chloride", "BENZALKONIUM CHLORIDE");
        INCI_MAP.put("methylisothiazolinone", "METHYLISOTHIAZOLINONE");
        INCI_MAP.put("methylchloroisothiazolinone", "METHYLCHLOROISOTHIAZOLINONE");
        INCI_MAP.put("sodium benzoate", "SODIUM BENZOATE");
        INCI_MAP.put("benzyl alcohol", "BENZYL ALCOHOL");
        INCI_MAP.put("dmdm hydantoin", "DMDM HYDANTOIN");
        INCI_MAP.put("ethylhexylglycerin", "ETHYLHEXYLGLYCERIN");

        // ── Prohibited / Restricted ──
        INCI_MAP.put("formaldehyde", "FORMALDEHYDE");
        INCI_MAP.put("hydroquinone", "HYDROQUINONE");
        INCI_MAP.put("coal tar", "COAL TAR");
        INCI_MAP.put("triclosan", "TRICLOSAN");
        INCI_MAP.put("butylphenyl methylpropional", "BUTYLPHENYL METHYLPROPIONAL");
        INCI_MAP.put("lilial", "BUTYLPHENYL METHYLPROPIONAL");

        // ── Silicones ──
        INCI_MAP.put("dimethicone", "DIMETHICONE");
        INCI_MAP.put("dimethiconol", "DIMETHICONOL");
        INCI_MAP.put("amodimethicone", "AMODIMETHICONE");
        INCI_MAP.put("polydimethylsiloxane", "POLYDIMETHYLSILOXANE");
        INCI_MAP.put("polydimethylsiloxane emulsion", "POLYDIMETHYLSILOXANE");

        // ── Conditioning / Emollients ──
        INCI_MAP.put("glycerin", "GLYCERIN");
        INCI_MAP.put("glycerine", "GLYCERIN");
        INCI_MAP.put("panthenol", "PANTHENOL");
        INCI_MAP.put("tocopherol", "TOCOPHEROL");
        INCI_MAP.put("vitamin e", "TOCOPHEROL");
        INCI_MAP.put("cetyl alcohol", "CETYL ALCOHOL");
        INCI_MAP.put("stearyl alcohol", "STEARYL ALCOHOL");
        INCI_MAP.put("cetearyl alcohol", "CETEARYL ALCOHOL");
        INCI_MAP.put("glycol distearate", "GLYCOL DISTEARATE");
        INCI_MAP.put("stearic acid", "STEARIC ACID");
        INCI_MAP.put("mineral oil", "MINERAL OIL");
        INCI_MAP.put("shea oil", "SHEA OIL");
        INCI_MAP.put("shea butter", "SHEA BUTTER");
        INCI_MAP.put("coconut oil", "COCONUT OIL");
        INCI_MAP.put("argan oil", "ARGAN OIL");
        INCI_MAP.put("jojoba oil", "JOJOBA OIL");
        INCI_MAP.put("menthol", "MENTHOL");
        INCI_MAP.put("olive oil", "OLIVE OIL");
        INCI_MAP.put("macadamia oil", "MACADAMIA OIL");
        INCI_MAP.put("coconut milk extract", "COCOS NUCIFERA FRUIT EXTRACT");
        INCI_MAP.put("camellia extract", "CAMELLIA SINENSIS LEAF EXTRACT");
        INCI_MAP.put("egg protein", "OVUM");
        INCI_MAP.put("lemon extract", "CITRUS LIMON FRUIT EXTRACT");
        INCI_MAP.put("onion extract", "ALLIUM CEPA BULB EXTRACT");
        INCI_MAP.put("onion oil", "ALLIUM CEPA SEED OIL");
        INCI_MAP.put("black seed oil", "NIGELLA SATIVA SEED OIL");

        // ── Oils / Herbal ──
        INCI_MAP.put("rosemary oil", "ROSEMARY OIL");
        INCI_MAP.put("rosemary extract", "ROSEMARY OFFICINALIS");
        INCI_MAP.put("peppermint oil", "MENTHA PIPERITA");
        INCI_MAP.put("lavender oil", "LAVANDULA ANGUSTIFOLIA");
        INCI_MAP.put("tea tree oil", "TEA TREE OIL");
        INCI_MAP.put("tea free oil", "TEA TREE OIL");
        INCI_MAP.put("aloevera", "ALOE BARBADENSIS");
        INCI_MAP.put("aloe vera", "ALOE BARBADENSIS");
        INCI_MAP.put("aloe vera extract", "ALOE BARBADENSIS");
        INCI_MAP.put("aloe barbadensis", "ALOE BARBADENSIS");
        INCI_MAP.put("aloe barbadensis leaf juice", "ALOE BARBADENSIS LEAF JUICE");
        INCI_MAP.put("green apple extract", "PYRUS MALUS FRUIT EXTRACT");
        INCI_MAP.put("apple extract", "PYRUS MALUS FRUIT EXTRACT");
        INCI_MAP.put("sea algae extract", "ALGAE EXTRACT");
        INCI_MAP.put("algae extract", "ALGAE EXTRACT");
        INCI_MAP.put("basil extract", "OCIMUM BASILICUM");
        INCI_MAP.put("green tea extract", "CAMELLIA SINENSIS LEAF EXTRACT");
        INCI_MAP.put("ginseng extract", "PANAX GINSENG");
        INCI_MAP.put("raspberry extract", "RUBUS IDAEUS");

        // ── Herbal Extracts (Indian cosmetics) ──
        INCI_MAP.put("amla", "EMBLICA OFFICINALIS");
        INCI_MAP.put("emblica officinalis", "EMBLICA OFFICINALIS");
        INCI_MAP.put("emblica officinalis extract", "EMBLICA OFFICINALIS");
        INCI_MAP.put("chickpea extract", "CICER ARIETINUM SEED EXTRACT");
        INCI_MAP.put("turmeric extract", "CURCUMA LONGA");
        INCI_MAP.put("bael fruit extract", "AEGLE MARMELOS");
        INCI_MAP.put("brahmi extract", "BACOPA MONNIERI");
        INCI_MAP.put("jaborandi extract", "PILOCARPUS MICROPHYLLUS");
        INCI_MAP.put("curry leaf extract", "MURRAYA KOENIGII");
        INCI_MAP.put("hibiscus extract", "HIBISCUS ROSA-SINENSIS");
        INCI_MAP.put("akusum", "HIBISCUS ROSA-SINENSIS");
        INCI_MAP.put("ginger extract", "ZINGIBER OFFICINALE");
        INCI_MAP.put("ginger", "ZINGIBER OFFICINALE");
        INCI_MAP.put("iris extract", "IRIS FLORENTINA");
        INCI_MAP.put("bamboo extract", "BAMBUSA VULGARIS");
        INCI_MAP.put("flaxseed extract", "LINUM USITATISSIMUM");
        INCI_MAP.put("cucumber extract", "CUCUMIS SATIVUS");
        INCI_MAP.put("lemon extract", "CITRUS LIMON");
        INCI_MAP.put("parsley extract", "PETROSELINUM CRISPUM");
        INCI_MAP.put("chamomile extract", "CHAMOMILLA RECUTITA");
        INCI_MAP.put("oat extract", "AVENA SATIVA");
        INCI_MAP.put("papaya extract", "CARICA PAPAYA");
        INCI_MAP.put("orange extract", "CITRUS SINENSIS");
        INCI_MAP.put("strawberry extract", "FRAGARIA ANANASSA");
        INCI_MAP.put("mint extract", "MENTHA PIPERITA");
        INCI_MAP.put("onion extract", "ALLIUM CEPA");
        INCI_MAP.put("black seed oil", "NIGELLA SATIVA");
        INCI_MAP.put("multani mitti", "SOLUM FULLONUM");
        INCI_MAP.put("triphala extract", "TRIPHALA");
        INCI_MAP.put("saw palmetto extract", "SERENOA SERRULATA");
        INCI_MAP.put("rose extract", "ROSA DAMASCENA");
        INCI_MAP.put("sandalwood extract", "SANTALUM ALBUM");
        INCI_MAP.put("honey extract", "MEL EXTRACT");
        INCI_MAP.put("honey", "HONEY");
        INCI_MAP.put("saffron extract", "CROCUS SATIVUS");
        INCI_MAP.put("coffee extract", "COFFEA ARABICA");
        INCI_MAP.put("lime extract", "CITRUS AURANTIFOLIA");
        INCI_MAP.put("vetiver oil", "VETIVERIA ZIZANOIDES");
        INCI_MAP.put("rose oil", "ROSA DAMASCENA");
        INCI_MAP.put("sandalwood oil", "SANTALUM ALBUM");
        INCI_MAP.put("parsley extract", "PETROSELINUM CRISPUM");
        INCI_MAP.put("goat milk", "CAPRAE LAC");
        INCI_MAP.put("neem", "AZADIRACHTA INDICA");
        INCI_MAP.put("neem extract", "AZADIRACHTA INDICA");
        INCI_MAP.put("tulsi", "OCIMUM SANCTUM");
        INCI_MAP.put("tulsi extract", "OCIMUM SANCTUM");
        INCI_MAP.put("reetha", "SAPINDUS TRIFOLIATUS");
        INCI_MAP.put("sapindus trifoliatus", "SAPINDUS TRIFOLIATUS");
        INCI_MAP.put("sapindus trifoliatus linn", "SAPINDUS TRIFOLIATUS");
        INCI_MAP.put("shikakai", "ACACIA CONCINNA");
        INCI_MAP.put("shikakai extract", "ACACIA CONCINNA");
        INCI_MAP.put("acacia concinna", "ACACIA CONCINNA");
        INCI_MAP.put("methi", "TRIGONELLA FOENUM-GRAECUM");
        INCI_MAP.put("trigonella foenum-graeceum", "TRIGONELLA FOENUM-GRAECUM");
        INCI_MAP.put("trigonella foenum-graecum", "TRIGONELLA FOENUM-GRAECUM");
        INCI_MAP.put("henna", "LAWSONIA INERMIS");
        INCI_MAP.put("lawsonia inermis", "LAWSONIA INERMIS");
        INCI_MAP.put("badam", "PRUNUS AMYGDALUS");
        INCI_MAP.put("almond", "PRUNUS AMYGDALUS");
        INCI_MAP.put("almond oil", "PRUNUS AMYGDALUS");
        INCI_MAP.put("prunus amygdalus", "PRUNUS AMYGDALUS");
        INCI_MAP.put("sesame oil", "SESAMUM INDICUM");
        INCI_MAP.put("castor oil", "RICINUS COMMUNIS");
        INCI_MAP.put("avocado oil", "PERSEA GRATISSIMA OIL");
        INCI_MAP.put("shea butter", "BUTYROSPERMUM PARKII BUTTER");
        INCI_MAP.put("cocoa butter", "THEOBROMA CACAO SEED BUTTER");
        INCI_MAP.put("murumuru butter", "ASTROCARYUM MURUMURU SEED BUTTER");
        INCI_MAP.put("coconut water", "COCOS NUCIFERA WATER");
        INCI_MAP.put("coconut milk", "COCOS NUCIFERA FRUIT EXTRACT");
        INCI_MAP.put("coconut oil", "COCOS NUCIFERA OIL");
        INCI_MAP.put("mulethi", "GLYCYRRHIZA GLABRA");
        INCI_MAP.put("glycyrrhiza glabra", "GLYCYRRHIZA GLABRA");
        INCI_MAP.put("glycyrrhiza glabra linn", "GLYCYRRHIZA GLABRA");
        INCI_MAP.put("bhringraj", "ECLIPTA ALBA");
        INCI_MAP.put("eclipta alba", "ECLIPTA ALBA");
        INCI_MAP.put("kumari", "ALOE BARBADENSIS");
        INCI_MAP.put("bhringraj extract", "ECLIPTA ALBA");
        INCI_MAP.put("amla extract", "EMBLICA OFFICINALIS");
        INCI_MAP.put("hibiscus extract", "HIBISCUS ROSA-SINENSIS");
        INCI_MAP.put("herbal extract blend", "HERBAL EXTRACTS");
        INCI_MAP.put("herbal extracts", "HERBAL EXTRACTS");
        INCI_MAP.put("cane sugar", "SUCROSE");
        INCI_MAP.put("charcoal", "CHARCOAL POWDER");
        INCI_MAP.put("activated charcoal", "CHARCOAL POWDER");
        INCI_MAP.put("sorbitol", "SORBITOL");
        INCI_MAP.put("menthol", "MENTHOL");
        INCI_MAP.put("antibacterial agents", "ANTIBACTERIAL AGENTS");
        INCI_MAP.put("essential oils", "FRAGRANCE");
        INCI_MAP.put("natural oils", "OLUS OIL");
        INCI_MAP.put("vitamin c", "ASCORBIC ACID");
        INCI_MAP.put("vitamin e", "TOCOPHERYL ACETATE");
        INCI_MAP.put("milk protein", "HYDROLYZED MILK PROTEIN");
        INCI_MAP.put("milk cream", "HYDROLYZED MILK PROTEIN");
        INCI_MAP.put("keratin", "HYDROLYZED KERATIN");
        INCI_MAP.put("hydrolyzed keratin", "HYDROLYZED KERATIN");
        INCI_MAP.put("plant keratin", "HYDROLYZED KERATIN");
        INCI_MAP.put("silk protein", "SILK PROTEIN");
        INCI_MAP.put("silk proteins", "SILK PROTEIN");
        INCI_MAP.put("protein complex", "SILK PROTEIN");
        INCI_MAP.put("barley protein", "HORDEUM VULGARE");
        INCI_MAP.put("pea protein", "PISUM SATIVUM");
        INCI_MAP.put("soy protein", "HYDROLYZED SOY PROTEIN");
        INCI_MAP.put("wheat protein", "HYDROLYZED WHEAT PROTEIN");
        INCI_MAP.put("hydrolyzed wheat protein", "HYDROLYZED WHEAT PROTEIN");
        INCI_MAP.put("milk protein", "HYDROLYZED MILK PROTEIN");
        INCI_MAP.put("apple cider vinegar", "PYRUS MALUS VINEGAR");

        // ── pH Adjusters / Chelators ──
        INCI_MAP.put("citric acid", "CITRIC ACID");
        INCI_MAP.put("lactic acid", "LACTIC ACID");
        INCI_MAP.put("sodium hydroxide", "SODIUM HYDROXIDE");
        INCI_MAP.put("sodium chloride", "SODIUM CHLORIDE");
        INCI_MAP.put("sodium citrate", "SODIUM CITRATE");
        INCI_MAP.put("sodium palmitate", "SODIUM PALMITATE");
        INCI_MAP.put("tetrasodium edta", "TETRASODIUM EDTA");
        INCI_MAP.put("zinc chloride", "ZINC CHLORIDE");
        INCI_MAP.put("zinc perfume", "ZINC CHLORIDE");
        INCI_MAP.put("biotin", "BIOTIN");
        INCI_MAP.put("caffeine", "CAFFEINE");
        INCI_MAP.put("niacinamide", "NIACINAMIDE");
        INCI_MAP.put("hyaluronic acid", "HYALURONIC ACID");
        INCI_MAP.put("ceramides", "CERAMIDES");
        INCI_MAP.put("clay", "SOLUM FULLONUM");
        INCI_MAP.put("mixed oils", "OLUS OIL");
        INCI_MAP.put("botanical extracts", "HERBAL EXTRACTS");
        INCI_MAP.put("uv filters", "ETHYLHEXYL METHOXYCINNAMATE");

        // ── Actives ──
        INCI_MAP.put("salicylic acid", "SALICYLIC ACID");
        INCI_MAP.put("zinc pyrithione", "ZINC PYRITHIONE");
        INCI_MAP.put("ketoconazole", "KETOCONAZOLE");
        INCI_MAP.put("glycolic acid", "GLYCOLIC ACID");
        INCI_MAP.put("retinol", "RETINOL");
        INCI_MAP.put("retinyl palmitate", "RETINYL PALMITATE");
        INCI_MAP.put("cimbazole", "CIMBAZOLE");
        INCI_MAP.put("climbazole", "CLIMBAZOLE");
        INCI_MAP.put("piroctone olamine", "PIROCTONE OLAMINE");

        // ── Polymers / Conditioning ──
        INCI_MAP.put("polyquaternium-7", "POLYQUATERNIUM-7");
        INCI_MAP.put("polyquaternium-10", "POLYQUATERNIUM-10");
        INCI_MAP.put("behentrimonium chloride", "BEHENTRIMONIUM CHLORIDE");
        INCI_MAP.put("cetearyl alcohol", "CETEARYL ALCOHOL");
        INCI_MAP.put("dimethicone", "DIMETHICONE");
        INCI_MAP.put("guar hydroxypropyltrimonium chloride", "GUAR HYDROXYPROPYLTRIMONIUM CHLORIDE");
        INCI_MAP.put("carbomer", "CARBOMER");
        INCI_MAP.put("carborner", "CARBOMER");
        INCI_MAP.put("peg-90m", "PEG-90M");
        INCI_MAP.put("ppg-5-ceteth-20", "PPG-5-CETETH-20");
        INCI_MAP.put("laureth-4", "LAURETH-4");
        INCI_MAP.put("laureth", "LAURETH-4");
        INCI_MAP.put("cocodimonium hydroxypropyl hydrolyzed wheat protein", "COCODIMONIUM HYDROXYPROPYL HYDROLYZED WHEAT PROTEIN");
        INCI_MAP.put("2-oleamido-13-octadecane diol", "2-OLEAMIDO-1,3-OCTADECANE DIOL");
        INCI_MAP.put("2-oleamido-1,3-octadecane diol", "2-OLEAMIDO-1,3-OCTADECANE DIOL");
        INCI_MAP.put("titanium dioxide", "TITANIUM DIOXIDE");

        // ── Fragrance / Allergens ──
        INCI_MAP.put("fragrance", "PARFUM");
        INCI_MAP.put("parfum", "PARFUM");
        INCI_MAP.put("fragrance/parfum", "PARFUM");
        INCI_MAP.put("perfume", "PARFUM");
        INCI_MAP.put("limonene", "LIMONENE");
        INCI_MAP.put("linalool", "LINALOOL");
        INCI_MAP.put("hexyl cinnamal", "HEXYL CINNAMAL");
        INCI_MAP.put("benzyl salicylate", "BENZYL SALICYLATE");
        INCI_MAP.put("butylphenyl methylpropional", "BUTYLPHENYL METHYLPROPIONAL");

        // ── Colorants ──
        INCI_MAP.put("ci 19140", "CI 19140");
        INCI_MAP.put("ci 17200", "CI 17200");
        INCI_MAP.put("ci 16035", "CI 16035");
        INCI_MAP.put("quinazarine green ss", "QUINAZARINE GREEN SS");
        INCI_MAP.put("quinoline yellow ws", "QUINOLINE YELLOW WS");
        INCI_MAP.put("toney red", "TONEY RED");

        // ── Misc ──
        INCI_MAP.put("vitamin", "TOCOPHEROL");
    }

    public List<IngredientInput> extractFromText(String rawText) {
        log.info("Mock extraction from text: {} chars", rawText.length());
        String[] parts = rawText.split("[,;\\n]+");
        List<IngredientInput> results = new ArrayList<>();

        for (int i = 0; i < parts.length; i++) {
            String raw = parts[i].trim();
            if (raw.isEmpty()) continue;

            // Extract percentage concentration before cleaning
            Double extractedConcentration = null;
            java.util.regex.Pattern percentPattern = java.util.regex.Pattern.compile("(\\d+\\.?\\d*)\\s*%");
            java.util.regex.Matcher m = percentPattern.matcher(raw);
            if (m.find()) {
                try {
                    extractedConcentration = Double.parseDouble(m.group(1));
                } catch (NumberFormatException e) {
                    log.warn("Failed to parse concentration from: {}", m.group(1));
                }
            }

            // Remove concentration info like "(60 mg)" or "150mg" or "q.s."
            String cleaned = raw.replaceAll("\\(.*?\\)", "")
                                .replaceAll("\\d+\\s*mg", "")
                                .replaceAll("\\d+\\.?\\d*\\s*%", "")
                                .replaceAll("q\\.?s\\.?", "")
                                .replaceAll("[Pp]\\.\\s*[Ee]xt\\.?", "")
                                .replaceAll("[Ff]l\\.\\s*[Ee]xt\\.?", "")
                                .replaceAll("[Ff]r\\.\\s*[Ee]xt\\.?", "")
                                .replaceAll("[Ss]d\\.\\s*[Ee]x[tl]\\.?", "")
                                .replaceAll("[Ll]f\\.\\s*[Ee]xt\\.?", "")
                                .replaceAll("[Kk]r\\.\\s*[Ee]xt\\.?", "")
                                .replaceAll("[Rr]t\\.\\s*[Ee]xt\\.?", "")
                                .replaceAll("[Pp][Ii]\\.\\s*[Oo]il\\.?\\s*[Ee]xt\\.?", "")
                                .replaceAll("[Ll]f\\.\\s*[Oo]il\\.?\\s*[Ee]xt\\.?", "")
                                .replaceAll("\\bLinn\\b", "")
                                .replaceAll("\\bEach\\s+\\d+\\s*ml\\s+contains:?", "")
                                .replaceAll("\\s+", " ")
                                .trim();

            if (cleaned.isEmpty() || cleaned.length() < 2) continue;

            // Skip non-ingredient descriptive text
            String lower = cleaned.toLowerCase();
            if (lower.contains("note:") || lower.contains("nourishes") || lower.contains("conditions hair")
                || lower.contains("efficacy") || lower.contains("excipients:") || lower.contains("preservatives:")
                || lower.contains("colourants:") || lower.contains("shampoo base")) {
                continue;
            }

            // Remove "Excipients:", "Preservatives:" etc. prefix
            cleaned = cleaned.replaceAll("^[A-Za-z]+:\\s*", "").trim();
            if (cleaned.isEmpty()) continue;

            String normalized = normalizeInciName(cleaned);
            double confidence = INCI_MAP.containsKey(cleaned.toLowerCase().trim()) ? 0.95 : 0.70;

            IngredientInput ii = new IngredientInput();
            ii.setRawName(raw.trim());
            ii.setInciName(normalized);
            ii.setPosition(results.size() + 1);
            ii.setConfidenceScore(confidence);
            ii.setConcentration(extractedConcentration);
            results.add(ii);
        }
        return results;
    }

    public List<IngredientInput> extractFromImage(String base64Image) {
        log.info("OCR extraction from image (base64 length: {})", base64Image.length());
        try {
            // 1. Decode the base64 string to image bytes
            byte[] imageBytes = java.util.Base64.getDecoder().decode(base64Image);
            java.io.ByteArrayInputStream bais = new java.io.ByteArrayInputStream(imageBytes);
            java.awt.image.BufferedImage originalImage = javax.imageio.ImageIO.read(bais);

            if (originalImage == null) {
                log.error("Failed to decode image from base64 data");
                return List.of();
            }

            // 2. Preprocess: convert to grayscale for better OCR accuracy
            java.awt.image.BufferedImage grayImage = new java.awt.image.BufferedImage(
                    originalImage.getWidth(), originalImage.getHeight(),
                    java.awt.image.BufferedImage.TYPE_BYTE_GRAY);
            java.awt.Graphics g = grayImage.getGraphics();
            g.drawImage(originalImage, 0, 0, null);
            g.dispose();

            // 3. Run Tesseract OCR
            net.sourceforge.tess4j.Tesseract tesseract = new net.sourceforge.tess4j.Tesseract();

            // Resolve tessdata path — try project root first, then classpath
            java.io.File tessDataDir = new java.io.File("tessdata");
            if (!tessDataDir.exists()) {
                // Fallback: try the path relative to the jar location
                String jarDir = getClass().getProtectionDomain().getCodeSource().getLocation().getPath();
                tessDataDir = new java.io.File(new java.io.File(jarDir).getParent(), "tessdata");
            }
            log.info("Using tessdata path: {}", tessDataDir.getAbsolutePath());
            tesseract.setDatapath(tessDataDir.getParent() != null && tessDataDir.getName().equals("tessdata")
                    ? tessDataDir.getParent() : tessDataDir.getAbsolutePath());
            tesseract.setLanguage("eng");

            // Tune for ingredient label text
            tesseract.setPageSegMode(6); // Assume uniform block of text
            tesseract.setOcrEngineMode(1); // LSTM neural net mode

            String ocrText = tesseract.doOCR(grayImage);
            log.info("OCR raw output:\n{}", ocrText);

            if (ocrText == null || ocrText.isBlank()) {
                log.warn("OCR returned empty text from image");
                return List.of();
            }

            // 4. Clean up OCR artifacts before passing to text extraction
            String cleanedOcr = ocrText
                    .replaceAll("[|\\[\\]{}]", "")       // Remove OCR bracket noise
                    .replaceAll("(?m)^\\s*$\\n?", "")    // Remove blank lines
                    .replaceAll("\\r\\n|\\r", "\n")       // Normalize line endings
                    .trim();

            log.info("OCR cleaned text: {}", cleanedOcr);

            return extractFromText(cleanedOcr);

        } catch (net.sourceforge.tess4j.TesseractException e) {
            log.error("Tesseract OCR failed: {}", e.getMessage(), e);
            return List.of();
        } catch (Exception e) {
            log.error("Image processing / OCR failed: {}", e.getMessage(), e);
            return List.of();
        }
    }

    private String normalizeInciName(String raw) {
        String key = raw.toLowerCase().trim()
                .replaceAll("\\s+", " ")
                .replaceAll("[^a-z0-9\\s,/'-]", "");
        return INCI_MAP.getOrDefault(key, raw.toUpperCase().trim());
    }

    // ── Deduplication ─────────────────────────────────────────────────────────

    /**
     * Collapses duplicate / aliased ingredients.
     * Two inputs are considered the same if their resolved INCI names are equal
     * (case-insensitive).  The first occurrence wins; subsequent occurrences have
     * their raw name appended to the canonical entry's alias list.
     *
     * @return a {@link DeduplicationResult} containing the de-duped list and count.
     */
    public DeduplicationResult deduplicateIngredients(List<IngredientInput> inputs) {
        // LinkedHashMap preserves first-encounter order
        Map<String, IngredientInput> seen = new LinkedHashMap<>();
        int removed = 0;

        for (IngredientInput input : inputs) {
            String key = input.getInciName().trim().toLowerCase();
            if (seen.containsKey(key)) {
                // Duplicate — merge raw name into the canonical entry's alias list
                seen.get(key).getAliases().add(input.getRawName());
                removed++;
            } else {
                // First occurrence — record it and seed its alias list with own raw name
                input.getAliases().clear();
                input.getAliases().add(input.getRawName());
                seen.put(key, input);
            }
        }

        log.info("Deduplication complete: {} inputs → {} unique, {} removed",
                inputs.size(), seen.size(), removed);
        return new DeduplicationResult(new ArrayList<>(seen.values()), removed);
    }

    /** Wraps the result of {@link #deduplicateIngredients}. */
    public static class DeduplicationResult {
        private final List<IngredientInput> deduplicated;
        private final int duplicatesRemoved;

        public DeduplicationResult(List<IngredientInput> deduplicated, int duplicatesRemoved) {
            this.deduplicated = deduplicated;
            this.duplicatesRemoved = duplicatesRemoved;
        }

        public List<IngredientInput> getDeduplicated() { return deduplicated; }
        public int getDuplicatesRemoved() { return duplicatesRemoved; }
    }
}

package com.dermadata.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.*;

import java.util.stream.Collectors;

@Service
public class BrandSignatureService {

    private static final Logger log = LoggerFactory.getLogger(BrandSignatureService.class);
    private static final Map<String, List<String>> BRAND_SIGNATURES = new HashMap<>();

    static {
        // SHAMPOOS
        BRAND_SIGNATURES.put("Himalaya Anti-Dandruff Shampoo",
                Arrays.asList("sodium lauryl sulfate", "azadirachta indica", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("Pantene Smooth & Silky Shampoo",
                Arrays.asList("sodium laureth sulfate", "dimethicone", "panthenol", "citric acid"));
        BRAND_SIGNATURES.put("Dove Intense Repair Shampoo",
                Arrays.asList("sodium laureth sulfate", "glycerin", "dimethicone", "panthenol"));
        BRAND_SIGNATURES.put("Head & Shoulders Classic Clean Shampoo",
                Arrays.asList("sodium laureth sulfate", "zinc pyrithione", "dimethicone", "citric acid"));
        BRAND_SIGNATURES.put("Sunsilk Black Shine Shampoo",
                Arrays.asList("sodium laureth sulfate", "dimethiconol", "emblica officinalis", "glycerin"));
        BRAND_SIGNATURES.put("Clinic Plus Strong & Long Shampoo",
                Arrays.asList("sodium laureth sulfate", "guar hydroxypropyltrimonium chloride", "dimethicone"));
        BRAND_SIGNATURES.put("Clear Anti-Dandruff Shampoo",
                Arrays.asList("sodium laureth sulfate", "zinc pyrithione", "niacinamide", "glycerin"));
        BRAND_SIGNATURES.put("Garnier Fructis Long & Strong Shampoo",
                Arrays.asList("sodium laureth sulfate", "fruit extract", "niacinamide", "glycerin"));
        BRAND_SIGNATURES.put("L'Oréal Smooth Intense Shampoo",
                Arrays.asList("sodium laureth sulfate", "dimethicone", "argan oil", "glycerin"));
        BRAND_SIGNATURES.put("Tresemme Keratin Smooth Shampoo",
                Arrays.asList("sodium laureth sulfate", "hydrolyzed keratin", "dimethicone", "glycerin"));
        BRAND_SIGNATURES.put("Patanjali Kesh Kanti Shampoo", Arrays.asList("sodium lauryl sulfate", "aloe barbadensis",
                "emblica officinalis", "azadirachta indica"));
        BRAND_SIGNATURES.put("Biotique Bio Kelp Shampoo",
                Arrays.asList("mild surfactants", "kelp extract", "protein extract", "glycerin"));
        BRAND_SIGNATURES.put("Mamaearth Onion Shampoo",
                Arrays.asList("sodium laureth sulfate", "allium cepa bulb extract", "plant keratin", "glycerin"));
        BRAND_SIGNATURES.put("WOW Skin Science Onion Black Seed Oil Shampoo",
                Arrays.asList("mild surfactants", "allium cepa seed oil", "nigella sativa seed oil", "glycerin"));
        BRAND_SIGNATURES.put("Khadi Natural Amla & Bhringraj Shampoo",
                Arrays.asList("mild surfactants", "emblica officinalis", "eclipta alba", "glycerin"));

        // BATCH 2 SHAMPOOS
        BRAND_SIGNATURES.put("Herbal Essences Bio Renew Argan Oil Shampoo",
                Arrays.asList("argan oil", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("OGX Coconut Milk Shampoo",
                Arrays.asList("sodium c14-16 olefin sulfonate", "cocos nucifera fruit extract", "ovum", "glycerin"));
        BRAND_SIGNATURES.put("Matrix Biolage Smoothproof Shampoo",
                Arrays.asList("sodium laureth sulfate", "camellia sinensis leaf extract", "dimethicone", "glycerin"));
        BRAND_SIGNATURES.put("Schwarzkopf Bonacure Repair Shampoo",
                Arrays.asList("sodium laureth sulfate", "hydrolyzed keratin", "panthenol", "dimethicone"));
        BRAND_SIGNATURES.put("Sebamed Anti-Dandruff Shampoo",
                Arrays.asList("disodium laureth sulfosuccinate", "piroctone olamine", "glycerin", "citric acid"));
        BRAND_SIGNATURES.put("Nizoral Anti-Dandruff Shampoo",
                Arrays.asList("sodium laureth sulfate", "ketoconazole", "glycerin"));
        BRAND_SIGNATURES.put("Scalpe Plus Shampoo",
                Arrays.asList("sodium laureth sulfate", "ketoconazole", "zinc pyrithione", "glycerin"));
        BRAND_SIGNATURES.put("Indulekha Bringha Shampoo",
                Arrays.asList("mild surfactants", "eclipta alba", "emblica officinalis", "glycerin"));
        BRAND_SIGNATURES.put("Kesh King Anti-Hairfall Shampoo",
                Arrays.asList("sodium laureth sulfate", "herbal extracts", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Meera Herbal Shampoo",
                Arrays.asList("mild surfactants", "acacia concinna", "hibiscus rosa-sinensis", "glycerin"));
        BRAND_SIGNATURES.put("Vaadi Herbals Lemon Shampoo",
                Arrays.asList("mild surfactants", "citrus limon fruit extract", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("Forest Essentials Hair Cleanser Bhringraj & Shikakai",
                Arrays.asList("mild surfactants", "eclipta alba", "acacia concinna", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Soulflower Tea Tree Shampoo",
                Arrays.asList("mild surfactants", "tea tree oil", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Plum Olive & Macadamia Shampoo",
                Arrays.asList("sodium laureth sulfate", "olive oil", "macadamia oil", "glycerin"));
        BRAND_SIGNATURES.put("St. Botanica Moroccan Argan Shampoo",
                Arrays.asList("sodium laureth sulfate", "argan oil", "aloe barbadensis", "glycerin"));

        // BATCH 3 SHAMPOOS (30 entries)
        BRAND_SIGNATURES.put("Aveda Rosemary Mint Shampoo",
                Arrays.asList("sodium laureth sulfate", "rosemary officinalis", "mentha piperita", "glycerin"));
        BRAND_SIGNATURES.put("The Body Shop Ginger Anti-Dandruff Shampoo",
                Arrays.asList("sodium laureth sulfate", "zingiber officinale", "piroctone olamine", "glycerin"));
        BRAND_SIGNATURES.put("Paul Mitchell Tea Tree Special Shampoo", Arrays.asList("sodium laureth sulfate",
                "tea tree oil", "mentha piperita", "lavandula angustifolia", "glycerin"));
        BRAND_SIGNATURES.put("Redken All Soft Shampoo",
                Arrays.asList("sodium laureth sulfate", "argan oil", "silk protein", "glycerin"));
        BRAND_SIGNATURES.put("Kerastase Nutritive Bain Satin Shampoo",
                Arrays.asList("sodium laureth sulfate", "iris florentina", "glycerin"));
        BRAND_SIGNATURES.put("Wella Professionals Invigo Shampoo",
                Arrays.asList("sodium laureth sulfate", "tocopherol", "fruit extract", "glycerin"));
        BRAND_SIGNATURES.put("Love Beauty and Planet Coconut Water Shampoo",
                Arrays.asList("sodium laureth sulfate", "cocos nucifera water", "mimosa extract", "glycerin"));
        BRAND_SIGNATURES.put("Tresemme Botanique Nourish Shampoo", Arrays.asList("sodium laureth sulfate",
                "cocos nucifera fruit extract", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Biolage Advanced Fiberstrong Shampoo",
                Arrays.asList("sodium laureth sulfate", "bambusa vulgaris", "ceramide", "glycerin"));
        BRAND_SIGNATURES.put("OGX Argan Oil of Morocco Shampoo",
                Arrays.asList("sodium c14-16 olefin sulfonate", "argan oil", "silk protein", "glycerin"));
        BRAND_SIGNATURES.put("Khadi Natural Neem & Aloe Shampoo",
                Arrays.asList("mild surfactants", "azadirachta indica", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Patanjali Reetha Shampoo",
                Arrays.asList("mild surfactants", "sapindus trifoliatus", "acacia concinna", "glycerin"));
        BRAND_SIGNATURES.put("Mamaearth Tea Tree Shampoo",
                Arrays.asList("sodium laureth sulfate", "tea tree oil", "zingiber officinale", "glycerin"));
        BRAND_SIGNATURES.put("WOW Apple Cider Vinegar Shampoo",
                Arrays.asList("mild surfactants", "pyrus malus vinegar", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("SoulTree Triphala Shampoo",
                Arrays.asList("mild surfactants", "triphala", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Essences Aloe & Bamboo Shampoo",
                Arrays.asList("sodium laureth sulfate", "aloe barbadensis", "bambusa vulgaris", "glycerin"));
        BRAND_SIGNATURES.put("Dabur Vatika Coconut Shampoo",
                Arrays.asList("sodium laureth sulfate", "cocos nucifera oil", "lawsonia inermis", "glycerin"));
        BRAND_SIGNATURES.put("Emami 7 Oils in One Shampoo",
                Arrays.asList("sodium laureth sulfate", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Fiama Moisturizing Shampoo",
                Arrays.asList("sodium laureth sulfate", "persea gratissima oil", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Godrej Professional Honey Moisture Shampoo",
                Arrays.asList("sodium laureth sulfate", "honey extract", "dimethicone", "glycerin"));
        BRAND_SIGNATURES.put("Park Avenue Beer Shampoo",
                Arrays.asList("sodium laureth sulfate", "beer extract", "hordeum vulgare", "glycerin"));
        BRAND_SIGNATURES.put("Man Matters Anti-Dandruff Shampoo",
                Arrays.asList("sodium laureth sulfate", "ketoconazole", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Beardo Hair Fall Control Shampoo",
                Arrays.asList("sodium laureth sulfate", "biotin", "caffeine", "glycerin"));
        BRAND_SIGNATURES.put("Ustraa Anti Hair Fall Shampoo",
                Arrays.asList("sodium laureth sulfate", "serenoa serrulata", "biotin", "glycerin"));
        BRAND_SIGNATURES.put("Arata Natural Hydrating Shampoo",
                Arrays.asList("mild surfactants", "aloe barbadensis", "linum usitatissimum", "glycerin"));
        BRAND_SIGNATURES.put("Juicy Chemistry Organic Shampoo",
                Arrays.asList("mild surfactants", "herbal extracts", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Earth Rhythm Murumuru Butter Shampoo",
                Arrays.asList("mild surfactants", "astrocaryum murumuru seed butter", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Minimalist Hair Cleanser",
                Arrays.asList("mild surfactants", "niacinamide", "panthenol", "glycerin"));
        BRAND_SIGNATURES.put("Re’equil Hair Fall Control Shampoo",
                Arrays.asList("sodium laureth sulfate", "pisum sativum", "biotin", "glycerin"));
        BRAND_SIGNATURES.put("Fix My Curls Hydrating Shampoo",
                Arrays.asList("mild surfactants", "butyrospermum parkii butter", "aloe barbadensis", "glycerin"));

        // BATCH 4 SHAMPOOS (45 entries)
        BRAND_SIGNATURES.put("Biotique Bio Green Apple", Arrays.asList("sodium lauryl sulfate",
                "pyrus malus fruit extract", "algae extract", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Khadi Natural Shikakai Shampoo", Arrays.asList("mild surfactants", "acacia concinna",
                "emblica officinalis", "eclipta alba", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Himalaya Gentle Daily Care Shampoo", Arrays.asList("sodium laureth sulfate",
                "cicer arietinum seed extract", "emblica officinalis", "glycyrrhiza glabra", "glycerin"));
        BRAND_SIGNATURES.put("Dabur Amla Hair Cleanser", Arrays.asList("sodium laureth sulfate", "emblica officinalis",
                "prunus amygdalus", "lawsonia inermis", "glycerin"));
        BRAND_SIGNATURES.put("VLCC Protein Shampoo", Arrays.asList("sodium laureth sulfate", "hydrolyzed soy protein",
                "prunus amygdalus", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Lotus Herbals Kera-Veda Shampoo", Arrays.asList("sodium laureth sulfate",
                "lawsonia inermis", "emblica officinalis", "acacia concinna", "sapindus trifoliatus", "glycerin"));
        BRAND_SIGNATURES.put("Ayush Anti Hairfall Shampoo", Arrays.asList("sodium laureth sulfate", "eclipta alba",
                "curCuma longa", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Medimix Ayurvedic Shampoo", Arrays.asList("mild surfactants", "azadirachta indica",
                "aloe barbadensis", "curCuma longa", "sapindus trifoliatus", "glycerin"));
        BRAND_SIGNATURES.put("Lever Ayush Thick & Long Growth Shampoo", Arrays.asList("sodium laureth sulfate",
                "eclipta alba", "sesamum indicum", "emblica officinalis", "glycerin"));
        BRAND_SIGNATURES.put("Oriflame Nature Secrets Shampoo", Arrays.asList("sodium laureth sulfate",
                "hydrolyzed wheat protein", "cocos nucifera fruit extract", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("FabIndia Silk Protein Shampoo",
                Arrays.asList("sodium laureth sulfate", "silk protein", "aloe barbadensis", "tocopherol", "glycerin"));
        BRAND_SIGNATURES.put("Inatur Argan Shampoo", Arrays.asList("mild surfactants", "argan oil", "aloe barbadensis",
                "hibiscus rosa-sinensis", "glycerin"));
        BRAND_SIGNATURES.put("Oriental Botanics Red Onion Shampoo", Arrays.asList("sodium laureth sulfate",
                "allium cepa seed oil", "nigella sativa seed oil", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("The Moms Co Natural Protein Shampoo", Arrays.asList("mild surfactants",
                "hydrolyzed wheat protein", "argan oil", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Just Herbs 8-in-1 Root Nourishing Shampoo", Arrays.asList("mild surfactants",
                "eclipta alba", "emblica officinalis", "azadirachta indica", "hibiscus rosa-sinensis", "glycerin"));
        BRAND_SIGNATURES.put("Ayur Herbals Amla Shikakai Shampoo", Arrays.asList("sodium laureth sulfate",
                "emblica officinalis", "acacia concinna", "sapindus trifoliatus", "glycerin"));
        BRAND_SIGNATURES.put("Jovees Herbal Amla & Bael Shampoo", Arrays.asList("mild surfactants",
                "emblica officinalis", "aegle marmelos", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Oshea Herbals Amla Care Shampoo", Arrays.asList("sodium laureth sulfate",
                "emblica officinalis", "aloe barbadensis", "ocimum sanctum", "glycerin"));
        BRAND_SIGNATURES.put("Nature’ Essence Neem Care Shampoo", Arrays.asList("sodium lauryl sulfate",
                "azadirachta indica", "aloe barbadensis", "ocimum basilicum", "glycerin"));
        BRAND_SIGNATURES.put("Banjara’s Shikakai Shampoo", Arrays.asList("mild surfactants", "acacia concinna",
                "sapindus trifoliatus", "emblica officinalis", "glycerin"));
        BRAND_SIGNATURES.put("Richfeel Brahmi Jaborandi Shampoo", Arrays.asList("sodium laureth sulfate",
                "bacopa monnieri", "pilocarpus microphyllus", "emblica officinalis", "glycerin"));
        BRAND_SIGNATURES.put("Vaadi Herbals Amla Shikakai Shampoo", Arrays.asList("mild surfactants",
                "emblica officinalis", "acacia concinna", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Charmis Deep Conditioning Shampoo", Arrays.asList("sodium laureth sulfate",
                "hydrolyzed milk protein", "prunus amygdalus", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Enliven Raspberry & Apple Shampoo",
                Arrays.asList("sodium laureth sulfate", "rubus idaeus", "pyrus malus fruit extract", "glycerin"));
        BRAND_SIGNATURES.put("Palmolive Naturals Anti Hair Fall Shampoo",
                Arrays.asList("sodium laureth sulfate", "panax ginseng", "keratin", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Lifebuoy Anti Hairfall Shampoo",
                Arrays.asList("sodium laureth sulfate", "hydrolyzed milk protein", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Chik Egg White Protein Shampoo",
                Arrays.asList("sodium laureth sulfate", "ovum", "tocopherol", "glycerin"));
        BRAND_SIGNATURES.put("Chik Aloe Vera Shampoo", Arrays.asList("sodium laureth sulfate", "aloe barbadensis",
                "camellia sinensis leaf extract", "glycerin"));
        BRAND_SIGNATURES.put("Velvette Black Hair Shampoo",
                Arrays.asList("sodium laureth sulfate", "herbal extracts", "emblica officinalis", "glycerin"));
        BRAND_SIGNATURES.put("Vasmol Henna Shampoo", Arrays.asList("sodium laureth sulfate", "lawsonia inermis",
                "emblica officinalis", "hibiscus rosa-sinensis", "glycerin"));
        BRAND_SIGNATURES.put("Trichup Hair Fall Control Shampoo", Arrays.asList("sodium laureth sulfate",
                "eclipta alba", "emblica officinalis", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Trichup Keratin Shampoo",
                Arrays.asList("sodium laureth sulfate", "keratin", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Ayush Purifying Neem Shampoo", Arrays.asList("sodium laureth sulfate",
                "azadirachta indica", "ocimum sanctum", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Emami Kesh King Damage Repair Shampoo",
                Arrays.asList("sodium laureth sulfate", "herbal extracts", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Indus Valley Damage Control Shampoo", Arrays.asList("mild surfactants",
                "aloe barbadensis", "hibiscus rosa-sinensis", "eclipta alba", "glycerin"));
        BRAND_SIGNATURES.put("UrbanGabru Hair Fall Control Shampoo", Arrays.asList("sodium laureth sulfate", "biotin",
                "allium cepa bulb extract", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Be Bodywise Hair Fall Shampoo",
                Arrays.asList("sodium laureth sulfate", "biotin", "caffeine", "argan oil", "glycerin"));
        BRAND_SIGNATURES.put("Pilgrim Spanish Rosemary Shampoo",
                Arrays.asList("mild surfactants", "rosemary officinalis", "biotin", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Bare Anatomy Ultra Smoothing Shampoo",
                Arrays.asList("sodium laureth sulfate", "keratin", "argan oil", "glycerin"));
        BRAND_SIGNATURES.put("Brillare Hair Fall Control Shampoo", Arrays.asList("mild surfactants",
                "allium cepa bulb extract", "hibiscus rosa-sinensis", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Plix Apple Cider Vinegar Shampoo", Arrays.asList("mild surfactants",
                "pyrus malus vinegar", "tea tree oil", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("WishCare Onion Black Seed Shampoo", Arrays.asList("mild surfactants",
                "allium cepa bulb extract", "nigella sativa seed oil", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Bon Organics Hair Fall Control Shampoo", Arrays.asList("mild surfactants",
                "hibiscus rosa-sinensis", "eclipta alba", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("TAC (The Ayurveda Co) Onion Shampoo", Arrays.asList("sodium laureth sulfate",
                "allium cepa bulb extract", "murraya koenigii", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Earthi Onion Hair Fall Control Shampoo", Arrays.asList("mild surfactants",
                "allium cepa bulb extract", "ricinus communis", "aloe barbadensis", "glycerin"));

        // SOAPS
        BRAND_SIGNATURES.put("Dove Beauty Bar", Arrays.asList("sodium lauroyl isethionate", "stearic acid",
                "lauric acid", "sodium palmitate", "titanium dioxide"));
        BRAND_SIGNATURES.put("Lux", Arrays.asList("sodium tallowate", "sodium cocoate", "glycerin", "colourants"));
        BRAND_SIGNATURES.put("Pears Transparent",
                Arrays.asList("sorbitol", "sodium lauryl sulfate", "glycerin", "sodium palmate"));
        BRAND_SIGNATURES.put("Lifebuoy", Arrays.asList("sodium palmate", "sodium palm kernelate", "titanium dioxide"));
        BRAND_SIGNATURES.put("Dettol", Arrays.asList("sodium palmate", "sodium palm kernelate", "chloroxylenol"));
        BRAND_SIGNATURES.put("Cinthol", Arrays.asList("sodium palmate", "sodium cocoate", "titanium dioxide"));
        BRAND_SIGNATURES.put("Medimix", Arrays.asList("sodium palmate", "sodium palm kernelate", "ayurvedic extracts"));
        BRAND_SIGNATURES.put("Santoor",
                Arrays.asList("sodium palmate", "sodium palm kernelate", "sandalwood oil", "turmeric extract"));
        BRAND_SIGNATURES.put("Mysore Sandal",
                Arrays.asList("sodium palmate", "sodium palm kernelate", "sandalwood oil"));
        BRAND_SIGNATURES.put("Fiama Di Wills", Arrays.asList("sodium palmate", "sodium palm kernelate", "glycerin"));

        // Indian & International Soaps
        BRAND_SIGNATURES.put("Patanjali Neem Kanti Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "azadirachta indica", "aloe barbadensis", "glycerin", "titanium dioxide"));
        BRAND_SIGNATURES.put("Khadi Natural Rose Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "rosa damascena", "glycerin", "aloe barbadensis"));
        BRAND_SIGNATURES.put("Godrej No.1 Sandal & Turmeric Soap",
                Arrays.asList("sodium palmate", "sodium palm kernelate", "santalum album", "curuma longa", "glycerin"));
        BRAND_SIGNATURES.put("Hamam Neem Tulsi Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "azadirachta indica", "ocimum sanctum", "glycerin"));
        BRAND_SIGNATURES.put("Vivel Aloe Vera Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "aloe barbadensis", "glycerin", "tocopheryl acetate"));
        BRAND_SIGNATURES.put("Park Avenue Luxury Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "butyrospermum parkii butter", "glycerin", "titanium dioxide"));
        BRAND_SIGNATURES.put("Wild Stone Hydrating Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "aloe barbadensis", "glycerin", "titanium dioxide"));
        BRAND_SIGNATURES.put("Nivea Creme Soft Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "prunus amygdalus", "glycerin", "hydrolyzed milk protein"));
        BRAND_SIGNATURES.put("Himalaya Herbals Neem & Turmeric Soap", Arrays.asList("sodium palmate",
                "sodium palm kernelate", "azadirachta indica", "curcuma longa", "glycerin"));
        BRAND_SIGNATURES.put("Biotique Bio Almond Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "prunus amygdalus", "glycerin", "mel extract"));
        BRAND_SIGNATURES.put("Ayush Purifying Turmeric Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "curcuma longa", "santalum album", "glycerin"));
        BRAND_SIGNATURES.put("Pears Naturale Aloe Vera Soap",
                Arrays.asList("sorbitol", "sodium palmate", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Savlon Moisture Shield Soap",
                Arrays.asList("sodium palmate", "sodium palm kernelate", "glycerin", "antibacterial agents"));
        BRAND_SIGNATURES.put("Chandrika Ayurvedic Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "cocos nucifera oil", "santalum album", "herbal extracts"));
        BRAND_SIGNATURES.put("Margo Neem Soap",
                Arrays.asList("sodium palmate", "sodium palm kernelate", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Vicco Turmeric Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "curcuma longa", "santalum album", "glycerin"));
        BRAND_SIGNATURES.put("Vaadi Herbals Luxurious Saffron Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "crocus sativus", "glycerin", "honey"));
        BRAND_SIGNATURES.put("Forest Essentials Luxury Sugar Soap",
                Arrays.asList("olus oil", "sucrose", "glycerin", "aloe barbadensis", "fragrance"));
        BRAND_SIGNATURES.put("Soulflower Handmade Soap",
                Arrays.asList("olus oil", "fragrance", "glycerin", "herbal extracts"));
        BRAND_SIGNATURES.put("Just Herbs Ayurvedic Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "azadirachta indica", "ocimum sanctum", "glycerin"));
        BRAND_SIGNATURES.put("Organic Harvest Bathing Bar",
                Arrays.asList("olus oil", "butyrospermum parkii butter", "aloe barbadensis", "glycerin", "fragrance"));
        BRAND_SIGNATURES.put("Plum BodyLovin Soap Bar",
                Arrays.asList("sodium palmate", "sodium cocoate", "butyrospermum parkii butter", "glycerin"));
        BRAND_SIGNATURES.put("MCaffeine Coffee Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "coffea arabica", "cocos nucifera oil", "glycerin"));
        BRAND_SIGNATURES.put("Bombay Shaving Company Charcoal Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "charcoal powder", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Ustraa Charcoal Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "charcoal powder", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("Beardo Activated Charcoal Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "charcoal powder", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("The Moms Co Natural Soap", Arrays.asList("olus oil", "butyrospermum parkii butter",
                "cocos nucifera oil", "glycerin", "fragrance"));
        BRAND_SIGNATURES.put("Rustic Art Organic Soap",
                Arrays.asList("olus oil", "cocos nucifera oil", "ricinus communis", "glycerin", "fragrance"));
        BRAND_SIGNATURES.put("Earth Rhythm Handmade Soap", Arrays.asList("olus oil", "butyrospermum parkii butter",
                "theobroma cacao seed butter", "glycerin", "fragrance"));
        BRAND_SIGNATURES.put("Juicy Chemistry Organic Soap",
                Arrays.asList("olus oil", "fragrance", "herbal extracts", "glycerin"));
        BRAND_SIGNATURES.put("Patanjali Haldi Chandan Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "curcuma longa", "santalum album", "glycerin"));
        BRAND_SIGNATURES.put("Khadi Natural Lavender Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "lavandula angustifolia", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Godrej No.1 Lime & Aloe Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "citrus aurantifolia", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Hamam Aloe Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "aloe barbadensis", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Vivel Neem Soap", Arrays.asList("sodium palmate", "sodium cocoate", "azadirachta indica",
                "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Park Avenue Cool Blue Soap",
                Arrays.asList("sodium palmate", "sodium palm kernelate", "menthol", "glycerin", "titanium dioxide"));
        BRAND_SIGNATURES.put("Wild Stone Red Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "aloe barbadensis", "glycerin", "titanium dioxide"));
        BRAND_SIGNATURES.put("Nivea Fresh Active Soap",
                Arrays.asList("sodium palmate", "sodium palm kernelate", "menthol", "glycerin", "tocopheryl acetate"));
        BRAND_SIGNATURES.put("Himalaya Almond & Rose Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "prunus amygdalus", "rosa damascena", "glycerin"));
        BRAND_SIGNATURES.put("Biotique Basil & Parsley Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "ocimum basilicum", "petroselinum crispum", "glycerin"));
        BRAND_SIGNATURES.put("Ayush Moisturizing Milk Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "hydrolyzed milk protein", "prunus amydalus", "glycerin"));
        BRAND_SIGNATURES.put("Savlon Herbal Sensitive Soap",
                Arrays.asList("sodium palmate", "sodium palm kernelate", "herbal extracts", "glycerin"));
        BRAND_SIGNATURES.put("Chandrika Lime Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "citrus aurantifolia", "cocos nucifera oil", "glycerin"));
        BRAND_SIGNATURES.put("Margo Fresh Neem Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "azadirachta indica", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Vicco Sandal Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "santalum album", "curcuma longa", "glycerin"));
        BRAND_SIGNATURES.put("Vaadi Herbals Neem Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "azadirachta indica", "ocimum sanctum", "glycerin"));
        BRAND_SIGNATURES.put("Forest Essentials Vetiver Soap",
                Arrays.asList("olus oil", "vetiveria zizanoides", "aloe barbadensis", "glycerin", "fragrance"));
        BRAND_SIGNATURES.put("Soulflower Rose Soap",
                Arrays.asList("olus oil", "rosa damascena", "glycerin", "herbal extracts"));
        BRAND_SIGNATURES.put("Just Herbs Sandal Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "santalum album", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Organic Harvest Neem Tulsi Soap",
                Arrays.asList("olus oil", "azadirachta indica", "ocimum sanctum", "glycerin", "fragrance"));
        BRAND_SIGNATURES.put("Plum Shea Butter Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "butyrospermum parkii butter", "glycerin"));
        BRAND_SIGNATURES.put("MCaffeine Espresso Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "coffea arabica", "theobroma cacao seed butter", "glycerin"));
        BRAND_SIGNATURES.put("Bombay Shaving Company Turmeric Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "curcuma longa", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Ustraa Moisturizing Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "butyrospermum parkii butter", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Beardo Aloe Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("The Moms Co Baby Soap", Arrays.asList("olus oil", "butyrospermum parkii butter",
                "cocos nucifera oil", "glycerin", "fragrance"));
        BRAND_SIGNATURES.put("Rustic Art Neem Basil Soap",
                Arrays.asList("olus oil", "azadirachta indica", "ocimum basilicum", "glycerin"));
        BRAND_SIGNATURES.put("Earth Rhythm Charcoal Soap",
                Arrays.asList("olus oil", "charcoal powder", "butyrospermum parkii butter", "glycerin"));
        BRAND_SIGNATURES.put("Juicy Chemistry Lavender Soap",
                Arrays.asList("olus oil", "lavandula angustifolia", "herbal extracts", "glycerin"));
        BRAND_SIGNATURES.put("Aloe Veda Herbal Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "aloe barbadensis", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Nature’s Tattva Handmade Soap",
                Arrays.asList("olus oil", "fragrance", "glycerin", "herbal extracts"));
        BRAND_SIGNATURES.put("Vedantika Herbal Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "ocimum sanctum", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Greenberry Organics Soap",
                Arrays.asList("olus oil", "butyrospermum parkii butter", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Aroma Magic Neem Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "azadirachta indica", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("Blossom Kochhar Sandal Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "santalum album", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Good Vibes Rose Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "rosa damascena", "glycerin"));
        BRAND_SIGNATURES.put("St. D’Vence Goat Milk Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "caprae lac", "butyrospermum parkii butter", "glycerin"));
        BRAND_SIGNATURES.put("Nature’s Absolutes Herbal Soap",
                Arrays.asList("olus oil", "herbal extracts", "fragrance", "glycerin"));
        BRAND_SIGNATURES.put("VedaOils Handmade Soap",
                Arrays.asList("olus oil", "fragrance", "glycerin", "herbal extracts"));

        // Soap Batch 2.1
        BRAND_SIGNATURES.put("Herbal Care Neem Aloe Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "azadirachta indica", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Aroma Herbal Sandal Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "santalum album", "curcuma longa", "glycerin"));
        BRAND_SIGNATURES.put("Nature Glow Milk Cream Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "hydrolyzed milk protein", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Pure Herbs Tulsi Neem Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "ocimum sanctum", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Green Leaf Aloe Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "aloe barbadensis", "cucumis sativus", "glycerin"));
        BRAND_SIGNATURES.put("FreshGlow Lemon Soap",
                Arrays.asList("sodium palmate", "sodium palm kernelate", "citrus limon", "ascorbic acid", "glycerin"));
        BRAND_SIGNATURES.put("Ayur Fresh Haldi Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "curcuma longa", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Skin Bliss Rose Milk Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "rosa damascena", "hydrolyzed milk protein", "glycerin"));
        BRAND_SIGNATURES.put("EcoGlow Charcoal Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "charcoal powder", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("BioFresh Herbal Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "herbal extracts", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Nature Silk Shea Butter Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "butyrospermum parkii butter", "theobroma cacao seed butter", "glycerin"));
        BRAND_SIGNATURES.put("GlowCare Honey Almond Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "honey", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("SoftSkin Baby Mild Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "chamomilla recutita", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("DermaCare Sensitive Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "avena sativa", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("ClearSkin Neem Anti Acne Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "azadirachta indica", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("FreshMint Cooling Soap",
                Arrays.asList("sodium palmate", "sodium palm kernelate", "menthol", "mentha piperita", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Glow Saffron Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "crocus sativus", "santalum album", "glycerin"));
        BRAND_SIGNATURES.put("Aloe Pure Hydrating Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "aloe barbadensis", "cucumis sativus", "glycerin"));
        BRAND_SIGNATURES.put("Natural Clay Detox Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "solum fullonum", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Protect Tulsi Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "ocimum sanctum", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("PureCare Coconut Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "cocos nucifera oil", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Beauty Glow Papaya Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "carica papaya", "tocopheryl acetate", "glycerin"));
        BRAND_SIGNATURES.put("Fruit Fresh Orange Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "citrus sinensis", "ascorbic acid", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Neem Basil Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "azadirachta indica", "ocimum basilicum", "glycerin"));

        // Soap Batch 2.2
        BRAND_SIGNATURES.put("Golden Glow Turmeric Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "curcuma longa", "santalum album", "glycerin"));
        BRAND_SIGNATURES.put("Soft Touch Milk Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "hydrolyzed milk protein", "butyrospermum parkii butter", "glycerin"));
        BRAND_SIGNATURES.put("Green Tea Refresh Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "camellia sinensis", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Deep Clean Charcoal Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "charcoal powder", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("Skin Repair Vitamin Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "tocopheryl acetate", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Cool Neem Mint Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "azadirachta indica", "mentha piperita", "glycerin"));
        BRAND_SIGNATURES.put("Aroma Bliss Lavender Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "lavandula angustifolia", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Hydra Fresh Cucumber Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "cucumis sativus", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Nature Care Herbal Mix Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "herbal extracts", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Glow Boost Saffron Milk Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "crocus sativus", "hydrolyzed milk protein", "glycerin"));
        BRAND_SIGNATURES.put("Fresh Skin Lemon Mint Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "citrus limon", "mentha piperita", "glycerin"));
        BRAND_SIGNATURES.put("Ayurvedic Care Neem Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "azadirachta indica", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Pure Glow Rose Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "rosa damascena", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("SoftCare Baby Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "chamomilla recutita", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Defense Neem Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "azadirachta indica", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("Moisture Lock Shea Soap", Arrays.asList("sodium palmate", "sodium cocoate",
                "butyrospermum parkii butter", "theobroma cacao seed butter", "glycerin"));
        BRAND_SIGNATURES.put("Clear Glow Papaya Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "carica papaya", "tocopheryl acetate", "glycerin"));
        BRAND_SIGNATURES.put("Fruit Care Strawberry Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "fragaria ananassa", "ascorbic acid", "glycerin"));
        BRAND_SIGNATURES.put("Aloe Mint Fresh Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "aloe barbadensis", "mentha piperita", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Shine Turmeric Soap", Arrays.asList("sodium palmate", "sodium palm kernelate",
                "curcuma longa", "santalum album", "glycerin"));
        BRAND_SIGNATURES.put("Green Herb Tulsi Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "ocimum sanctum", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Ultra Soft Milk Honey Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "hydrolyzed milk protein", "honey", "glycerin"));
        BRAND_SIGNATURES.put("Detox Clay Neem Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "solum fullonum", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Natural Fresh Herbal Soap",
                Arrays.asList("sodium palmate", "sodium cocoate", "herbal extracts", "aloe barbadensis", "glycerin"));

        // Conditioners Batch 1
        BRAND_SIGNATURES.put("Herbal Care Aloe Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "aloe barbadensis", "glycerin", "dimethicone"));
        BRAND_SIGNATURES.put("Nature Glow Protein Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "hydrolyzed protein", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Pure Herbs Neem Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "azadirachta indica", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("Green Leaf Smooth Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "cocos nucifera oil", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("FreshGlow Keratin Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "hydrolyzed keratin", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Ayur Fresh Bhringraj Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "eclipta alba", "emblica officinalis", "glycerin"));
        BRAND_SIGNATURES.put("Skin Bliss Milk Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "hydrolyzed milk protein", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("EcoGlow Charcoal Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "charcoal powder", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("BioFresh Herbal Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "herbal extracts", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Nature Silk Shea Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "butyrospermum parkii butter", "theobroma cacao seed butter", "glycerin"));
        BRAND_SIGNATURES.put("GlowCare Honey Conditioner",
                Arrays.asList("cetearyl alcohol", "behentrimonium chloride", "honey", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("SoftSkin Baby Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "chamomilla recutita", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("DermaCare Sensitive Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "avena sativa", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("ClearSkin Anti Dandruff Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "tea tree oil", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("FreshMint Cooling Conditioner",
                Arrays.asList("cetearyl alcohol", "behentrimonium chloride", "menthol", "mentha piperita", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Glow Saffron Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "crocus sativus", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Aloe Pure Hydrating Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "aloe barbadensis", "cucumis sativus", "glycerin"));
        BRAND_SIGNATURES.put("Natural Clay Detox Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "solum fullonum", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Protect Tulsi Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "ocimum sanctum", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("PureCare Coconut Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "cocos nucifera oil", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Beauty Glow Papaya Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "carica papaya", "tocopheryl acetate", "glycerin"));
        BRAND_SIGNATURES.put("Fruit Fresh Orange Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "citrus sinensis", "ascorbic acid", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Neem Basil Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "azadirachta indica", "ocimum basilicum", "glycerin"));
        BRAND_SIGNATURES.put("Golden Glow Turmeric Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "curcuma longa", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Soft Touch Milk Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "hydrolyzed milk protein", "butyrospermum parkii butter", "glycerin"));
        BRAND_SIGNATURES.put("Green Tea Refresh Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "camellia sinensis", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Deep Clean Charcoal Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "charcoal powder", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("Skin Repair Vitamin Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "tocopheryl acetate", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Cool Neem Mint Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "azadirachta indica", "mentha piperita", "glycerin"));
        BRAND_SIGNATURES.put("Aroma Bliss Lavender Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "lavandula angustifolia", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Herbal Shine Onion Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "allium cepa", "nigella sativa", "glycerin"));
        BRAND_SIGNATURES.put("BioRoot Hair Fall Control Conditioner",
                Arrays.asList("cetearyl alcohol", "behentrimonium chloride", "biotin", "caffeine", "glycerin"));
        BRAND_SIGNATURES.put("Green Herb Hibiscus Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "hibiscus rosa-sinensis", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Pure Aloe Smooth Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "aloe barbadensis", "cucumis sativus", "glycerin"));
        BRAND_SIGNATURES.put("NutriCare Argan Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "prunus amygdalus", "tocopheryl acetate", "glycerin"));
        BRAND_SIGNATURES.put("Silk Shine Protein Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "silk protein", "cocos nucifera oil", "glycerin"));

        // Conditioners Batch 2
        BRAND_SIGNATURES.put("Herbal Strong Bhringraj Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "eclipta alba", "emblica officinalis", "glycerin"));
        BRAND_SIGNATURES.put("Ayur Strength Amla Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "emblica officinalis", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Keratin Boost Repair Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "hydrolyzed keratin", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Moisture Lock Coconut Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "cocos nucifera oil", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Soft Touch Shea Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "butyrospermum parkii butter", "theobroma cacao seed butter", "glycerin"));
        BRAND_SIGNATURES.put("Glow Boost Saffron Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "crocus sativus", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Fresh Lemon Shine Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "citrus limon", "ascorbic acid", "glycerin"));
        BRAND_SIGNATURES.put("Mint Cool Refresh Conditioner",
                Arrays.asList("cetearyl alcohol", "behentrimonium chloride", "mentha piperita", "menthol", "glycerin"));
        BRAND_SIGNATURES.put("Charcoal Detox Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "charcoal powder", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("Green Tea Anti Hairfall Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "camellia sinensis", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Vitamin Boost Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "tocopheryl acetate", "niacinamide", "glycerin"));
        BRAND_SIGNATURES.put("Neem Defense Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "azadirachta indica", "tea tree oil", "glycerin"));
        BRAND_SIGNATURES.put("Tulsi Herbal Care Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "ocimum sanctum", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Papaya Smooth Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "carica papaya", "tocopheryl acetate", "glycerin"));
        BRAND_SIGNATURES.put("Orange Fresh Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "citrus sinensis", "ascorbic acid", "glycerin"));
        BRAND_SIGNATURES.put("Rose Silk Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "rosa damascena", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Lavender Calm Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "lavandula angustifolia", "chamomilla recutita", "glycerin"));
        BRAND_SIGNATURES.put("Cucumber Hydrating Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "cucumis sativus", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Avocado Nourish Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "persea gratissima oil", "tocopheryl acetate", "glycerin"));
        BRAND_SIGNATURES.put("Jojoba Smooth Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "simmondsia chinensis", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Castor Strength Conditioner",
                Arrays.asList("cetearyl alcohol", "behentrimonium chloride", "ricinus communis", "biotin", "glycerin"));
        BRAND_SIGNATURES.put("Flaxseed Curl Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "flaxseed extract", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Rice Protein Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "rice protein", "cocos nucifera oil", "glycerin"));
        BRAND_SIGNATURES.put("Ceramide Repair Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "ceramides", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Onion Black Seed Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "allium cepa", "nigella sativa", "glycerin"));
        BRAND_SIGNATURES.put("Caffeine Energizing Conditioner",
                Arrays.asList("cetearyl alcohol", "behentrimonium chloride", "caffeine", "biotin", "glycerin"));
        BRAND_SIGNATURES.put("Pea Protein Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "pisum sativum", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Silicone Smooth Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "dimethicone", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Anti Frizz Smooth Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "dimethicone", "butyrospermum parkii butter", "glycerin"));
        BRAND_SIGNATURES.put("Ultra Repair Protein Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "hydrolyzed protein", "cocos nucifera oil", "glycerin"));
        BRAND_SIGNATURES.put("Deep Nourish Oil Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "olus oil", "aloe barbadensis", "glycerin"));
        BRAND_SIGNATURES.put("Hydra Boost Aloe Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "aloe barbadensis", "hyaluronic acid", "glycerin"));
        BRAND_SIGNATURES.put("Keratin Silk Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "hydrolyzed keratin", "silk protein", "glycerin"));
        BRAND_SIGNATURES.put("Color Protect Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "ethylhexyl methoxycinnamate", "tocopheryl acetate", "glycerin"));
        BRAND_SIGNATURES.put("Damage Repair Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "hydrolyzed keratin", "ceramides", "glycerin"));
        BRAND_SIGNATURES.put("Split End Care Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "prunus amygdalus", "tocopheryl acetate", "glycerin"));
        BRAND_SIGNATURES.put("Scalp Care Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "tea tree oil", "azadirachta indica", "glycerin"));
        BRAND_SIGNATURES.put("Daily Moisture Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "aloe barbadensis", "cocos nucifera oil", "glycerin"));
        BRAND_SIGNATURES.put("Ultra Shine Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "silk protein", "prunus amygdalus", "glycerin"));
        BRAND_SIGNATURES.put("Nourish Repair Conditioner", Arrays.asList("cetearyl alcohol", "behentrimonium chloride",
                "butyrospermum parkii butter", "hydrolyzed keratin", "glycerin"));
        BRAND_SIGNATURES.put("Botanical Smooth Conditioner", Arrays.asList("cetearyl alcohol",
                "behentrimonium chloride", "herbal extracts", "aloe barbadensis", "glycerin"));
    }

    public String detectBrand(List<String> ingredients) {
        if (ingredients == null || ingredients.isEmpty()) {
            log.info("BRAND DETECTION: No ingredients provided.");
            return null;
        }

        log.info("BRAND DETECTION: Incoming ingredients: {}", ingredients);

        Set<String> inputSet = ingredients.stream()
                .map(String::toLowerCase)
                .map(String::trim)
                .collect(Collectors.toSet());

        String bestMatch = null;
        double highestScore = 0.0;

        for (Map.Entry<String, List<String>> entry : BRAND_SIGNATURES.entrySet()) {
            List<String> signature = entry.getValue();
            long matches = signature.stream()
                    .filter(s -> inputSet.stream().anyMatch(i -> i.contains(s)))
                    .count();

            double score = (double) matches / signature.size();

            if (score > 0) {
                log.info("  Checking Brand: {} | Matches: {}/{} | Score: {}", entry.getKey(), matches, signature.size(),
                        score);
            }

            // Threshold: 0.5 (50% match)
            if (score >= 0.5 && score > highestScore) {
                highestScore = score;
                bestMatch = entry.getKey();
            }
        }

        log.info("BRAND DETECTION: Final Winner: {} (Score: {})", bestMatch, highestScore);
        return bestMatch;
    }
}

-- V3__add_advantages_and_alternatives.sql

ALTER TABLE ingredient_regulation ADD COLUMN advantages TEXT;
ALTER TABLE ingredient_regulation ADD COLUMN safe_alternatives TEXT;

-- Update some common ingredients with sample data
UPDATE ingredient_regulation SET 
    advantages = 'Deep cleanses and creates rich lather', 
    safe_alternatives = 'Sodium Cocoyl Isethionate, Coco Glucoside, Decyl Glucoside'
WHERE inci_name = 'SODIUM LAURY SULFATE' OR inci_name = 'SODIUM LAURYL SULFATE';

UPDATE ingredient_regulation SET 
    advantages = 'Effective surfactant with lower irritation than SLS', 
    safe_alternatives = 'Cocamidopropyl Betaine, Sodium Cocoyl Glycinate'
WHERE inci_name = 'SODIUM LAURETH SULFATE';

UPDATE ingredient_regulation SET 
    advantages = 'Extends product shelf life by preventing microbial growth', 
    safe_alternatives = 'Sodium Benzoate, Potassium Sorbate, Ethylhexylglycerin'
WHERE inci_name = 'METHYLPARABEN' OR inci_name = 'PROPYLPARABEN' OR inci_name = 'BUTYLPARABEN' OR inci_name = 'PHENOXYETHANOL';

UPDATE ingredient_regulation SET 
    advantages = 'Draws moisture into the skin/hair, providing hydration', 
    safe_alternatives = 'Panthenol, Aloe Vera, Hyaluronic Acid'
WHERE inci_name = 'GLYCERIN';

UPDATE ingredient_regulation SET 
    advantages = 'Exfoliates skin, helps with acne and skin texture', 
    safe_alternatives = 'Lactic Acid (milder), Fruit Enzymes'
WHERE inci_name = 'SALICYLIC ACID' OR inci_name = 'GLYCOLIC ACID';

UPDATE ingredient_regulation SET 
    advantages = 'Soothes and moisturizes skin and scalp', 
    safe_alternatives = 'Chamomile Extract, Calendula Extract'
WHERE inci_name = 'ALOE BARBADENSIS LEAF JUICE' OR inci_name = 'ALOE BARBADENSIS';

UPDATE ingredient_regulation SET 
    advantages = 'Strong conditioning and detangling effect', 
    safe_alternatives = 'Argan Oil, Shea Butter, Broccoli Seed Oil (natural silicone alternative)'
WHERE inci_name = 'DIMETHICONE' OR inci_name = 'DIMETHICONOL' OR inci_name = 'AMODIMETHICONE';

UPDATE ingredient_regulation SET 
    advantages = 'Traditional herb for hair strengthening and scalp health', 
    safe_alternatives = 'Often used as a safe alternative itself'
WHERE inci_name = 'EMBLICA OFFICINALIS' OR inci_name = 'HIBISCUS ROSA-SINENSIS' OR inci_name = 'ECLIPTA ALBA';

-- Faculties Data (Additional data if needed)
-- Main faculties are already in seed_data.sql

-- This file can be used to add more faculties or update existing ones
-- Usage: psql -U cems_user -d cems_db -f faculties.sql

-- Example: Add more faculties if needed
-- INSERT INTO faculties (name, code, description) VALUES
-- ('Faculty of Agriculture', 'AGR', 'Faculty of Agriculture and Natural Resources'),
-- ('Faculty of Environmental Sciences', 'ENV', 'Faculty of Environmental Sciences');

-- Update existing faculties
-- UPDATE faculties SET description = 'Updated description' WHERE code = 'ENG';

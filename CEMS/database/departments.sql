-- Departments Data (Additional data if needed)
-- Main departments are already in seed_data.sql

-- This file can be used to add more departments or update existing ones
-- Usage: psql -U cems_user -d cems_db -f departments.sql

-- Example: Add more departments if needed
-- INSERT INTO departments (faculty_id, name, code, description) VALUES
-- (1, 'Agricultural Engineering', 'AGE', 'Department of Agricultural Engineering');

-- Note: faculty_id must match an existing faculty ID from the faculties table

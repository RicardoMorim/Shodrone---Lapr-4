-- Migration script to add total_drone_count columns to show_proposal and show tables
-- Run this script against your existing database

-- Add the total_drone_count column to show_proposal table
ALTER TABLE show_proposal ADD COLUMN total_drone_count INTEGER DEFAULT 0;

-- Add the total_drone_count column to show table  
ALTER TABLE show ADD COLUMN total_drone_count INTEGER DEFAULT 0;

-- Update existing show_proposal records with calculated total_drone_count
UPDATE show_proposal 
SET total_drone_count = (
    SELECT COALESCE(SUM(quantity), 0) 
    FROM show_proposal_drone 
    WHERE show_proposal_id = show_proposal.id
);

-- Update existing show records with total_drone_count from their originating proposal
UPDATE show 
SET total_drone_count = (
    SELECT sp.total_drone_count 
    FROM show_proposal sp 
    WHERE sp.id = show.show_proposal_id
);

-- Make the columns NOT NULL after populating them
ALTER TABLE show_proposal ALTER COLUMN total_drone_count SET NOT NULL;
ALTER TABLE show ALTER COLUMN total_drone_count SET NOT NULL;

-- Optional: Add indexes for better query performance
CREATE INDEX idx_show_proposal_total_drone_count ON show_proposal(total_drone_count);
CREATE INDEX idx_show_total_drone_count ON show(total_drone_count);

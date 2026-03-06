-- Add language preference to users
ALTER TABLE users
    ADD COLUMN IF NOT EXISTS language VARCHAR(5) NOT NULL DEFAULT 'en';

-- Optional backfill safety for pre-existing nulls
UPDATE users
SET language = 'en'
WHERE language IS NULL;

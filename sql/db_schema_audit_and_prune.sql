-- FlexNeon schema audit + optional prune
-- Usage:
--   1) Review output from the SELECT sections.
--   2) If results are correct, set apply_changes := true in both DO blocks.

BEGIN;

DROP TABLE IF EXISTS expected_schema;
CREATE TEMP TABLE expected_schema (
  table_name text NOT NULL,
  column_name text NOT NULL,
  PRIMARY KEY (table_name, column_name)
);

INSERT INTO expected_schema (table_name, column_name) VALUES
-- users
('users','id'),('users','email'),('users','password'),('users','name'),('users','provider'),('users','provider_id'),('users','role'),('users','created_at'),('users','updated_at'),
-- portfolio
('portfolio_items','id'),('portfolio_items','title'),('portfolio_items','category'),('portfolio_items','color'),('portfolio_items','image_url'),('portfolio_items','display_order'),('portfolio_items','active'),('portfolio_items','created_at'),('portfolio_items','updated_at'),
-- home/about/rent/contact content
('features','id'),('features','icon'),('features','title'),('features','description'),('features','display_order'),('features','active'),('features','created_at'),('features','updated_at'),
('showcase_items','id'),('showcase_items','title'),('showcase_items','color'),('showcase_items','display_order'),('showcase_items','active'),('showcase_items','created_at'),('showcase_items','updated_at'),
('stats','id'),('stats','number'),('stats','label'),('stats','display_order'),('stats','active'),('stats','created_at'),('stats','updated_at'),
('team_members','id'),('team_members','name'),('team_members','role'),('team_members','emoji'),('team_members','display_order'),('team_members','active'),('team_members','created_at'),('team_members','updated_at'),
('company_values','id'),('company_values','icon'),('company_values','title'),('company_values','description'),('company_values','display_order'),('company_values','active'),('company_values','created_at'),('company_values','updated_at'),
('story_sections','id'),('story_sections','content'),('story_sections','section_order'),('story_sections','active'),('story_sections','created_at'),('story_sections','updated_at'),
('contact_info','id'),('contact_info','icon'),('contact_info','title'),('contact_info','info'),('contact_info','link'),('contact_info','display_order'),('contact_info','active'),('contact_info','created_at'),('contact_info','updated_at'),
('faqs','id'),('faqs','question'),('faqs','answer'),('faqs','display_order'),('faqs','active'),('faqs','created_at'),('faqs','updated_at'),
('rental_packages','id'),('rental_packages','name'),('rental_packages','price'),('rental_packages','duration'),('rental_packages','features'),('rental_packages','color'),('rental_packages','popular'),('rental_packages','display_order'),('rental_packages','active'),('rental_packages','created_at'),('rental_packages','updated_at'),
('occasions','id'),('occasions','icon'),('occasions','name'),('occasions','description'),('occasions','display_order'),('occasions','active'),('occasions','created_at'),('occasions','updated_at'),
('site_settings','id'),('site_settings','setting_key'),('site_settings','value'),('site_settings','type'),('site_settings','created_at'),('site_settings','updated_at');

-- 1) Extra tables in public schema
SELECT t.table_name AS extra_table
FROM information_schema.tables t
WHERE t.table_schema = 'public'
  AND t.table_type = 'BASE TABLE'
  AND t.table_name NOT IN (SELECT DISTINCT table_name FROM expected_schema)
ORDER BY t.table_name;

-- 2) Missing expected columns
SELECT e.table_name, e.column_name AS missing_column
FROM expected_schema e
LEFT JOIN information_schema.columns c
  ON c.table_schema = 'public'
 AND c.table_name = e.table_name
 AND c.column_name = e.column_name
WHERE c.column_name IS NULL
ORDER BY e.table_name, e.column_name;

-- 3) Extra columns on expected tables
SELECT c.table_name, c.column_name AS extra_column
FROM information_schema.columns c
WHERE c.table_schema = 'public'
  AND c.table_name IN (SELECT DISTINCT table_name FROM expected_schema)
  AND (c.table_name, c.column_name) NOT IN (SELECT table_name, column_name FROM expected_schema)
ORDER BY c.table_name, c.column_name;

-- Optional: drop extra tables (set apply_changes := true after review)
DO $$
DECLARE
  rec record;
  apply_changes boolean := false;
BEGIN
  FOR rec IN
    SELECT t.table_name
    FROM information_schema.tables t
    WHERE t.table_schema = 'public'
      AND t.table_type = 'BASE TABLE'
      AND t.table_name NOT IN (SELECT DISTINCT table_name FROM expected_schema)
  LOOP
    IF apply_changes THEN
      EXECUTE format('DROP TABLE IF EXISTS %I CASCADE', rec.table_name);
    ELSE
      RAISE NOTICE 'Would drop table: %', rec.table_name;
    END IF;
  END LOOP;
END$$;

-- Optional: drop extra columns from expected tables (set apply_changes := true after review)
DO $$
DECLARE
  rec record;
  apply_changes boolean := false;
BEGIN
  FOR rec IN
    SELECT c.table_name, c.column_name
    FROM information_schema.columns c
    WHERE c.table_schema = 'public'
      AND c.table_name IN (SELECT DISTINCT table_name FROM expected_schema)
      AND (c.table_name, c.column_name) NOT IN (SELECT table_name, column_name FROM expected_schema)
  LOOP
    IF apply_changes THEN
      EXECUTE format('ALTER TABLE %I DROP COLUMN IF EXISTS %I CASCADE', rec.table_name, rec.column_name);
    ELSE
      RAISE NOTICE 'Would drop column: %.%', rec.table_name, rec.column_name;
    END IF;
  END LOOP;
END$$;

COMMIT;

-- Colonnes utilisées par ClobExemple et BlobExemple (diapos « CLOB et BLOB »).
-- À exécuter dans psql, connecté à app_db.
ALTER TABLE users ADD COLUMN cv text;      -- texte long (CLOB)
ALTER TABLE users ADD COLUMN photo bytea;  -- données binaires (BLOB)

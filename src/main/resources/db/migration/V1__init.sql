-- UUIDs
CREATE EXTENSION IF NOT EXISTS pgcrypto;

-- Tenants table
CREATE TABLE IF NOT EXISTS tenants (
                                       id          uuid PRIMARY KEY DEFAULT gen_random_uuid(),
                                       name        text NOT NULL,
                                       code        text UNIQUE NOT NULL,
                                       timezone    text NOT NULL DEFAULT 'Asia/Kolkata',
                                       created_at  timestamptz NOT NULL DEFAULT now(),
                                       updated_at  timestamptz NOT NULL DEFAULT now()
);

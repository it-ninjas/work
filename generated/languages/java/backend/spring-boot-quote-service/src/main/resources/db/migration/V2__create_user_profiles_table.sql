-- Migration: create user_profiles table and add user_profile_id to quotes table for v5
CREATE TABLE IF NOT EXISTS user_profiles (
  id BIGINT PRIMARY KEY generated always as identity,
  email VARCHAR(255) NOT NULL UNIQUE,
  created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  last_modified TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Add user_profile_id column to quotes table
ALTER TABLE quotes ADD COLUMN user_profile_id BIGINT;

-- Add foreign key constraint
ALTER TABLE quotes ADD CONSTRAINT fk_quotes_user_profile
  FOREIGN KEY (user_profile_id) REFERENCES user_profiles(id);

-- Create index on foreign key for performance
CREATE INDEX idx_quotes_user_profile_id ON quotes(user_profile_id);


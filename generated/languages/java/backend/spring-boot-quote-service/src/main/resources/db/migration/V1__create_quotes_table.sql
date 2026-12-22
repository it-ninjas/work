-- Migration: create quotes table for v4
CREATE TABLE IF NOT EXISTS quotes (
  id BIGINT PRIMARY KEY generated always as identity,
  quote VARCHAR(1024) NOT NULL UNIQUE,
  created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  last_modified TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

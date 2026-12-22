-- Migration: create tags table and quote_tags join table for v5
CREATE TABLE IF NOT EXISTS tags (
  id BIGINT PRIMARY KEY generated always as identity,
  name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS quote_tags (
  quote_id BIGINT NOT NULL,
  tag_id BIGINT NOT NULL,
  PRIMARY KEY (quote_id, tag_id),
  CONSTRAINT fk_quote_tags_quote
    FOREIGN KEY (quote_id) REFERENCES quotes(id),
  CONSTRAINT fk_quote_tags_tag
    FOREIGN KEY (tag_id) REFERENCES tags(id)
);

CREATE INDEX idx_quote_tags_tag_id ON quote_tags(tag_id);


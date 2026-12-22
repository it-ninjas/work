-- Insert test users
-- Password for both users is "password" encoded with BCrypt
-- BCrypt hash: $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy

-- Insert regular user
INSERT INTO users (username, password, enabled)
VALUES ('alice', '$2a$10$1glSgnsjdSoWD36oMR5TKeIrapGgH4YvxAPm7S65ubaEPT13xbY1O', TRUE);

-- Insert regular user
INSERT INTO users (username, password, enabled)
VALUES ('bob', '$2a$10$1glSgnsjdSoWD36oMR5TKeIrapGgH4YvxAPm7S65ubaEPT13xbY1O', TRUE);

-- Insert administrator user
INSERT INTO users (username, password, enabled)
VALUES ('admin', '$2a$10$1glSgnsjdSoWD36oMR5TKeIrapGgH4YvxAPm7S65ubaEPT13xbY1O', TRUE);

-- Grant ROLE_USER authority to regular user
INSERT INTO authorities (username, authority)
VALUES ('alice', 'ROLE_USER');

-- Grant ROLE_USER authority to regular user
INSERT INTO authorities (username, authority)
VALUES ('bob', 'ROLE_USER');

-- Grant ROLE_ADMIN authority to administrator
INSERT INTO authorities (username, authority)
VALUES ('admin', 'ROLE_ADMIN');

-- Create user profiles for the test users
INSERT INTO user_profiles (email, username, created, last_modified)
VALUES ('alice@example.com', 'alice', NOW(), NOW());

-- Create user profiles for the test users
INSERT INTO user_profiles (email, username, created, last_modified)
VALUES ('bob@example.com', 'bob', NOW(), NOW());

INSERT INTO user_profiles (email, username, created, last_modified)
VALUES ('admin@example.com', 'admin', NOW(), NOW());


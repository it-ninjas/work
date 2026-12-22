-- Add user_id column to user_profiles table
ALTER TABLE user_profiles ADD COLUMN username VARCHAR(50);

-- Add foreign key constraint
ALTER TABLE user_profiles ADD CONSTRAINT fk_user_profiles_user
  FOREIGN KEY (username) REFERENCES users(username) ON DELETE CASCADE;

-- Create index on foreign key for performance
CREATE INDEX idx_user_profiles_user_id ON user_profiles(username);
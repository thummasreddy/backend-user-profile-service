-- Create profiles table
CREATE TABLE IF NOT EXISTS profiles (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL UNIQUE,
    handle VARCHAR(30) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    bio VARCHAR(500),
    location VARCHAR(100),
    profile_photo_url VARCHAR(500),
    cover_photo_url VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Create profile_settings table
CREATE TABLE IF NOT EXISTS profile_settings (
    id UUID PRIMARY KEY,
    profile_id UUID NOT NULL,
    field_name VARCHAR(50) NOT NULL,
    visibility VARCHAR(20) NOT NULL DEFAULT 'PUBLIC',
    allowed_layers VARCHAR(1000),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_profile_settings_profile_field UNIQUE (profile_id, field_name),
    CONSTRAINT fk_profile_settings_profile_id FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE
);

-- Create profile_interests table
CREATE TABLE IF NOT EXISTS profile_interests (
    id UUID PRIMARY KEY,
    profile_id UUID NOT NULL,
    interest_type VARCHAR(20) NOT NULL,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_profile_interests_profile_id FOREIGN KEY (profile_id) REFERENCES profiles(id) ON DELETE CASCADE
);

-- Create indexes for better query performance
CREATE INDEX IF NOT EXISTS idx_profiles_user_id ON profiles(user_id);
CREATE INDEX IF NOT EXISTS idx_profiles_handle ON profiles(handle);
CREATE INDEX IF NOT EXISTS idx_profile_settings_profile_id ON profile_settings(profile_id);
CREATE INDEX IF NOT EXISTS idx_profile_interests_profile_id ON profile_interests(profile_id);
CREATE INDEX IF NOT EXISTS idx_profile_interests_type ON profile_interests(interest_type);

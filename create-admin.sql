    -- Create admin user for FlexNeon
-- Password is 'admin123' (BCrypt encoded)
-- This will delete the old admin user and create a new one with the correct password

DELETE FROM users WHERE email = 'admin@flexneon.com';

INSERT INTO users (email, password, name, provider, role, language, created_at, updated_at)
VALUES (
    'admin@flexneon.com',
    '$2a$10$N9qo8uLOickgx2ZMRZoMye1J8JZwFB2LZFLCnb7LU5JGh7FqJ/Jqa', -- BCrypt hash for 'admin123'
    'Admin User',
    'LOCAL',
    'ADMIN',
    'en',
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);

-- Verify the admin user was created
SELECT id, email, name, role, created_at FROM users WHERE email = 'admin@flexneon.com';

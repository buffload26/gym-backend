ALTER TABLE users
    ADD COLUMN username VARCHAR(50);

UPDATE users
SET username = 'user_' || substring(replace(id::text, '-', ''), 1, 12)
WHERE username IS NULL;

ALTER TABLE users
    ADD CONSTRAINT uk_users_username UNIQUE (username);

ALTER TABLE users
    ADD COLUMN plan VARCHAR(20) NOT NULL DEFAULT 'FREE';

ALTER TABLE users
    ADD COLUMN plan_expires_at TIMESTAMP;
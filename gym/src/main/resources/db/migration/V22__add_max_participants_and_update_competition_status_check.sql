-- V22__add_max_participants_and_update_competition_status_check.sql
ALTER TABLE competitions
    DROP CONSTRAINT competitions_status_check;

ALTER TABLE competitions
    ADD CONSTRAINT competitions_status_check
    CHECK (status IN ('PENDING_PAYMENT', 'ACTIVE', 'FINISHED', 'CANCELED'));
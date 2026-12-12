-- Create movie table

CREATE TABLE movie (
    id serial PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    rating NUMERIC,
    release_date DATE,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);
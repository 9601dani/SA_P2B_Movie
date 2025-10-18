CREATE SCHEMA IF NOT EXISTS movie;

CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE movie.category (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(255) NOT NULL UNIQUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE movie.movie (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    title VARCHAR(255) NOT NULL,
    poster_url VARCHAR(255) NOT NULL,
    synopsis TEXT NOT NULL,
    duration_minutes INTEGER NOT NULL,
    director VARCHAR(255) NOT NULL,
    classification VARCHAR(50) NOT NULL,
    release_date DATE NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE movie.movie_category (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    movie_id UUID NOT NULL,
    category_id UUID NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_movie_category_movie FOREIGN KEY (movie_id) REFERENCES movie.movie(id),
    CONSTRAINT fk_movie_category_category FOREIGN KEY (category_id) REFERENCES movie.category(id)
);

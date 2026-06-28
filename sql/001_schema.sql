CREATE TABLE IF NOT EXISTS characters (
    name VARCHAR(255) PRIMARY KEY
);

CREATE TABLE IF NOT EXISTS traits (
    name     VARCHAR(50) PRIMARY KEY,
    question VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS character_traits (
    char_name  VARCHAR(255) NOT NULL REFERENCES characters(name) ON DELETE CASCADE,
    trait_name VARCHAR(50)  NOT NULL REFERENCES traits(name),
    value      DOUBLE PRECISION NOT NULL CHECK (value >= 0.0 AND value <= 1.0),
    PRIMARY KEY (char_name, trait_name)
);

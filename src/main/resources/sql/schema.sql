CREATE SCHEMA IF NOT EXISTS monapp;

SET search_path TO monapp;

CREATE TABLE Association (
    id UUID AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE Adherent (
    id UUID AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    lastName VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    association_id UUID FOREIGN KEY REFERENCES Association(id)
);

CREATE TABLE Files (
    id UUID AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    type VARCHAR(10) NOT NULL CHECK (type IN ('FOLDER', 'FILE')),
    parent_id UUID,
    storage_key VARCHAR(255),
    association_id UUID FOREIGN KEY REFERENCES Association(id)
);

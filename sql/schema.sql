CREATE DATABASE IF NOT EXISTS fightclub_tp CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE fightclub_tp;

CREATE TABLE IF NOT EXISTS utilisateur (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nom_utilisateur VARCHAR(40) NOT NULL UNIQUE,
  mot_de_passe VARCHAR(255) NOT NULL,
  role ENUM('ADMIN','COACH') NOT NULL DEFAULT 'COACH',
  date_creation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS membre (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nom VARCHAR(60) NOT NULL,
  prenom VARCHAR(60) NOT NULL,
  telephone VARCHAR(20) NOT NULL,
  email VARCHAR(120) NOT NULL UNIQUE,
  date_inscription DATE NOT NULL,
  actif TINYINT(1) NOT NULL DEFAULT 1,
  photo VARCHAR(255) NULL
);

CREATE TABLE IF NOT EXISTS abonnement (
  id INT AUTO_INCREMENT PRIMARY KEY,
  membre_id INT NOT NULL,
  type ENUM('Mensuel','Trimestriel','Annuel') NOT NULL,
  date_debut DATE NOT NULL,
  date_fin DATE NOT NULL,
  prix DECIMAL(8,2) NOT NULL CHECK (prix >= 0),
  CONSTRAINT fk_abonnement_membre FOREIGN KEY (membre_id) REFERENCES membre(id) ON DELETE CASCADE,
  CONSTRAINT chk_abonnement_dates CHECK (date_fin >= date_debut)
);

CREATE TABLE IF NOT EXISTS seance (
  id INT AUTO_INCREMENT PRIMARY KEY,
  titre VARCHAR(80) NOT NULL,
  coach VARCHAR(80) NOT NULL,
  date_heure DATETIME NOT NULL,
  capacite INT NOT NULL CHECK (capacite > 0)
);

CREATE TABLE IF NOT EXISTS reservation (
  id INT AUTO_INCREMENT PRIMARY KEY,
  membre_id INT NOT NULL,
  seance_id INT NOT NULL,
  date_reservation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT uq_reservation UNIQUE (membre_id, seance_id),
  CONSTRAINT fk_reservation_membre FOREIGN KEY (membre_id) REFERENCES membre(id) ON DELETE CASCADE,
  CONSTRAINT fk_reservation_seance FOREIGN KEY (seance_id) REFERENCES seance(id) ON DELETE CASCADE
);


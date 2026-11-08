-- Script de création et remplissage des tables
-- Syntaxe MySQL

-- Désactiver les contraintes pour permettre le DROP dans n'importe quel ordre
SET FOREIGN_KEY_CHECKS = 0;

DROP TABLE IF EXISTS Avion;
DROP TABLE IF EXISTS Qualification;
DROP TABLE IF EXISTS TypeAvion;
DROP TABLE IF EXISTS Pilote;
DROP TABLE IF EXISTS Compagnie;

SET FOREIGN_KEY_CHECKS = 1;

-- ---------------------------------------------------------
-- Création des tables
-- ---------------------------------------------------------

CREATE TABLE Compagnie (
    idComp INT PRIMARY KEY,
    nomComp VARCHAR(50),
    pays VARCHAR(50),
    estLowCost TINYINT(1) -- Utilisation de TINYINT pour les booléens (0/1)
) ENGINE=InnoDB;

CREATE TABLE Pilote (
    idPilote INT PRIMARY KEY,
    nomPilote VARCHAR(50),
    nbHVol INT,
    compPil INT,
    CONSTRAINT fk_Pilote_Compagnie FOREIGN KEY (compPil) REFERENCES Compagnie(idComp)
) ENGINE=InnoDB;

CREATE TABLE TypeAvion (
    idTypeAvion VARCHAR(20) PRIMARY KEY,
    nbPassagers INT
) ENGINE=InnoDB;

CREATE TABLE Qualification (
    unPilote INT,
    unTypeAvion VARCHAR(20),
    PRIMARY KEY (unPilote, unTypeAvion),
    CONSTRAINT fk_Qualification_Pilote FOREIGN KEY (unPilote) REFERENCES Pilote(idPilote),
    CONSTRAINT fk_Qualification_TypeAvion FOREIGN KEY (unTypeAvion) REFERENCES TypeAvion(idTypeAvion)
) ENGINE=InnoDB;

CREATE TABLE Avion (
    idAvion INT PRIMARY KEY,
    leTypeAvion VARCHAR(20) NOT NULL,
    compAv INT NOT NULL,
    CONSTRAINT fk_Avion_TypeAvion FOREIGN KEY (leTypeAvion) REFERENCES TypeAvion(idTypeAvion),
    CONSTRAINT fk_Avion_Compagnie FOREIGN KEY (compAv) REFERENCES Compagnie(idComp)
) ENGINE=InnoDB;

-- ---------------------------------------------------------
-- Remplissage des données
-- ---------------------------------------------------------

INSERT INTO Compagnie VALUES (1, 'AirFrance', 'France', 0);
INSERT INTO Compagnie VALUES (2, 'Corsair Internat', 'France', 0);
INSERT INTO Compagnie VALUES (3, 'EasyJet', 'Angleterre', 1);
INSERT INTO Compagnie VALUES (4, 'American Airlines', 'Etat-Unis', 0);
INSERT INTO Compagnie VALUES (5, 'Ryanair', 'Irelande', 1);

INSERT INTO Pilote VALUES (1, 'Ridard', 1500, 1);
INSERT INTO Pilote VALUES (2, 'Naert', 450, 3);
INSERT INTO Pilote VALUES (3, 'Godin', 450, 5);
INSERT INTO Pilote VALUES (4, 'Fleurquin', 3000, 1);
INSERT INTO Pilote VALUES (5, 'Pham', 900, 4);
INSERT INTO Pilote VALUES (6, 'Kerbellec', 900, NULL);
INSERT INTO Pilote VALUES (7, 'Kamp', 3000, 4);

INSERT INTO TypeAvion VALUES ('A320', 174);
INSERT INTO TypeAvion VALUES ('A350', 324);
INSERT INTO TypeAvion VALUES ('B747', 279);

INSERT INTO Qualification VALUES (1, 'A320');
INSERT INTO Qualification VALUES (1, 'A350');
INSERT INTO Qualification VALUES (2, 'A320');
INSERT INTO Qualification VALUES (2, 'B747');
INSERT INTO Qualification VALUES (3, 'A320');
INSERT INTO Qualification VALUES (4, 'A320');
INSERT INTO Qualification VALUES (4, 'A350');
INSERT INTO Qualification VALUES (4, 'B747');
INSERT INTO Qualification VALUES (5, 'A350');
INSERT INTO Qualification VALUES (5, 'A320');
INSERT INTO Qualification VALUES (7, 'A350');
INSERT INTO Qualification VALUES (7, 'B747');

INSERT INTO Avion VALUES (1, 'A320', 1);
INSERT INTO Avion VALUES (2, 'A320', 3);
INSERT INTO Avion VALUES (3, 'A350', 1);
INSERT INTO Avion VALUES (4, 'A320', 2);
INSERT INTO Avion VALUES (5, 'B747', 1);
INSERT INTO Avion VALUES (6, 'A350', 4);
INSERT INTO Avion VALUES (7, 'B747', 4);
INSERT INTO Avion VALUES (8, 'A320', 5);
INSERT INTO Avion VALUES (9, 'A320', 5);

/*
Schéma relationnel :
Quartier(idQuartier(1), nomQuartier, longueurPisteVelo)
Compteur(idCompteur(1), unQuartier = @Quartier.idQuartier, nomCompteur(NN))
DateInfo(date(1), jour, vacances, tempMoy)
Comptage(leCompteur = @Compteur.idCompteur(1), laDate = @DateInfo.date (1), nbVelos, probAnomalie)
*/

CREATE DATABASE bd_velo;
USE bd_velo;


DROP TABLE IF EXISTS Comptage;
DROP TABLE IF EXISTS DateInfo;(SELECT MAX(Compteur_n)
      FROM (SELECT COUNT(idCompteur)
            FROM Compteur
            JOIN Quartier ON unQuartier = idQuartier
            ) AS Compteur_n
    ) AS subquery
DROP TABLE IF EXISTS Compteur;
DROP TABLE IF EXISTS Quartier;

CREATE TABLE Quartier
	(
	idQuartier INT,
	nomQuartier VARCHAR(50),
	longueurPisteVelo FLOAT,

    CONSTRAINT pk_Quartier PRIMARY KEY(idQuartier)
	);
	
CREATE TABLE Compteur
	(
	idCompteur INT,
	unQuartier INT,
    nomCompteur VARCHAR(100) NOT NULL,
    CONSTRAINT pk_Compteur PRIMARY KEY(idCompteur),
    CONSTRAINT fk_Compteur_Quartier FOREIGN KEY(unQuartier) REFERENCES Quartier(idQuartier)
	);
	
CREATE TABLE DateInfo
	(
	date DATETIME,
	jour INT,
	vacances VARCHAR(50),
	tempMoy FLOAT,
    CONSTRAINT pk_DateINFO PRIMARY KEY(date)
	);
	
CREATE TABLE Comptage
	(
	leCompteur INT,
	laDate DATETIME,
	nbVelos INT,
	probAnomalie VARCHAR(30),
    CONSTRAINT fk_Comptage_Compteur FOREIGN KEY(leCompteur) REFERENCES Compteur(idCompteur),
    CONSTRAINT fk_Comptage_DateInfo FOREIGN KEY(laDate) REFERENCES DateInfo(date),
    CONSTRAINT pk_Comptage PRIMARY KEY(leCompteur, laDate)
	);

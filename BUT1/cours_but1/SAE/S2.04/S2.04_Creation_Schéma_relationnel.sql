/*
-schéma relationnel-

      Departement(
            idDep : INTEGER,
            nomDep : VARCHAR(50),
            investissementCulturel2019 : INTEGER
      )

      Aeroport(
            idAeroport : INTEGER,
            nom : VARCHAR(100),
            Adress : VARCHAR(150),
            DepAeroport = @Departement.idDep : INTEGER
      )

      Commune(
            idCommune : INTEGER,
            nomCommune : VARCHAR(100),
            depDeCommune = @Departement.idDep : INTEGER
      )

      EstVoisine(
            idCommune1 = @Commune.idCommune : INTEGER,
            idCommune2 = @Commune.idCommune : INTEGER
      )

      Gare(
            codeGare : VARCHAR(20),
            nomGare : VARCHAR(100),
            estFret : BOOLEAN,
            estVoyageur : BOOLEAN,
            affectation = @Commune.idCommune : INTEGER
      )

      Annee(
            annee : INTEGER(4),
            tauxInflation : FLOAT
      )

      statCommuneAnnee(
            laCommune = @Commune.idCommune : INTEGER,
            lannee = @Annee.annee : INTEGER,
            nbMaison : INTEGER,
            prixMoyen : FLOAT,
            prixM2Moyen : FLOAT,
            surfaceMoy : FLOAT,
            depensesCulturellesTotales : FLOAT,
            budgetTotal : FLOAT,
            population : FLOAT
      )


contrainte textuel : 
- si une commune A est voisine d'une commune B la Commune B est forcément voisine avec la A
- une Commune ne peux pas être voisine de elle même.
*/

USE S204_bd;

DROP TABLE IF EXISTS Aeroport;
DROP TABLE IF EXISTS Gare;
DROP TABLE IF EXISTS statCommuneAnnee;
DROP TABLE IF EXISTS EstVoisine;
DROP TABLE IF EXISTS Commune;
DROP TABLE IF EXISTS Annee;
DROP TABLE IF EXISTS Departement;


CREATE TABLE Departement(
      idDep INTEGER,
      nomDep VARCHAR(50),
      investissementCulturel2019 INTEGER,
      CONSTRAINT pk_Deparement PRIMARY KEY (idDep)
);

CREATE TABLE Aeroport (
      idAeroport INTEGER,
      nom VARCHAR(100),
      Adress VARCHAR(150),
      DepAeroport INTEGER,
      CONSTRAINT pk_Aeroport PRIMARY KEY (idAeroport),
      CONSTRAINT fk_AeroportDep FOREIGN KEY (DepAeroport)
            REFERENCES Departement(idDep)
);

CREATE TABLE Commune(
      idCommune Integer,
      nomCommune VARCHAR(100),
      depDeCommune INTEGER,
      estVoisine INTEGER,
      CONSTRAINT pk_Commune PRIMARY KEY (idCommune),
      CONSTRAINT fk_Commune_dep FOREIGN KEY (DepDeCommune)
            REFERENCES Departement(idDep)
);

CREATE TABLE EstVoisine (
    idCommune1 INT,
    idCommune2 INT,
    PRIMARY KEY (idCommune1, idCommune2),
    FOREIGN KEY (idCommune1) REFERENCES Commune(idCommune) ON DELETE CASCADE,
    FOREIGN KEY (idCommune2) REFERENCES Commune(idCommune) ON DELETE CASCADE
);

CREATE TABLE Gare(
      codeGare VARCHAR(20),
      nomGare VARCHAR(100),
      estFret BOOLEAN,
      estVoyageur BOOLEAN,
      affectation Integer,
      CONSTRAINT pk_Gare PRIMARY KEY (codeGare),
      CONSTRAINT fk_GareCommune FOREIGN KEY (affectation)
            REFERENCES Commune(idCommune)
);

CREATE TABLE Annee(
      annee INTEGER(4),
      tauxInflation FLOAT,
      CONSTRAINT pk_Anne PRIMARY KEY (annee)
);

CREATE TABLE statCommuneAnnee(
      laCommune Integer,
      lannee INTEGER,
      nbMaison INTEGER,
      prixMoyen FLOAT,
      prixM2Moyen FLOAT,
      surfaceMoy FLOAT,
      depensesCulturellesTotales FLOAT,
      budgetTotal FLOAT,
      population FLOAT,
      CONSTRAINT pk_statCommuneAnnee PRIMARY KEY (laCommune,lannee),
      CONSTRAINT fk_statCommune FOREIGN KEY (laCommune)
            REFERENCES Commune(idCommune),
      CONSTRAINT fk_statAnnee FOREIGN KEY (lannee)
            REFERENCES Annee(annee)
);



-- pour vérifier ce qu'il y a dedans après insertion
SELECT * FROM Aeroport;
SELECT * FROM Gare;
SELECT * FROM statCommuneAnnee;
SELECT * FROM EstVoisine;
SELECT * FROM Commune;
SELECT * FROM Annee;
SELECT * FROM  Departement;

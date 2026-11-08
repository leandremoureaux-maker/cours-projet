-- SET SQL_SAFE_UPDATES = 0;

USE bd_r206;
DELETE FROM ATravaillePour;
DELETE FROM Avion;
DELETE FROM Qualification;
DELETE FROM TypeAvion;
DELETE FROM Pilote;
DELETE FROM Compagnie;


--------------------------------------------------------
-- Table Compagnie
--------------------------------------------------------
INSERT INTO Compagnie (idComp, nomComp, pays, estLowCost) VALUES (1, 'Air France', 'France', 0);
INSERT INTO Compagnie (idComp, nomComp, pays, estLowCost) VALUES (2, 'Corsair International', 'France', 0);
INSERT INTO Compagnie (idComp, nomComp, pays, estLowCost) VALUES (3, 'EasyJet', 'Angleterre', 1);
INSERT INTO Compagnie (idComp, nomComp, pays, estLowCost) VALUES (4, 'American Airlines', 'Etats-Unis', 0);
INSERT INTO Compagnie (idComp, nomComp, pays, estLowCost) VALUES (5, 'Ryanair', 'Irelande', 1);

--------------------------------------------------------
-- Table Pilote
--------------------------------------------------------
INSERT INTO Pilote (idPilote, nomPilote, nbhVol, compPil) VALUES (1, 'Ridard', 1500, 1);
INSERT INTO Pilote (idPilote, nomPilote, nbhVol, compPil) VALUES (2, 'Naert', 450, 3);
INSERT INTO Pilote (idPilote, nomPilote, nbhVol, compPil) VALUES (3, 'Godin', 450, 5);
INSERT INTO Pilote (idPilote, nomPilote, nbhVol, compPil) VALUES (4, 'Fleurquin', 3000, 1);
INSERT INTO Pilote (idPilote, nomPilote, nbhVol, compPil) VALUES (5, 'Pham', 900, 4);
INSERT INTO Pilote (idPilote, nomPilote, nbhVol, compPil) VALUES (6, 'Kerbellec', 900, NULL);
INSERT INTO Pilote (idPilote, nomPilote, nbhVol, compPil) VALUES (7, 'Kamp', 3000, 4);

--------------------------------------------------------
-- Table TypeAvion
--------------------------------------------------------
INSERT INTO TypeAvion (idTypeAvion, nbPassagers) VALUES ('A320', 174);
INSERT INTO TypeAvion (idTypeAvion, nbPassagers) VALUES ('A350', 324);
INSERT INTO TypeAvion (idTypeAvion, nbPassagers) VALUES ('B747', 279);

--------------------------------------------------------
-- Table Qualification
--------------------------------------------------------
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (1, 'A320');
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (1, 'A350');
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (2, 'A320');
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (2, 'B747');
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (3, 'A320');
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (4, 'A320');
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (4, 'A350');
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (4, 'B747');
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (5, 'A350');
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (5, 'A320');
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (7, 'A350');
INSERT INTO Qualification (unPilote, unTypeAvion) VALUES (7, 'B747');

--------------------------------------------------------
-- Table Avion
--------------------------------------------------------
INSERT INTO Avion (idAvion, leTypeAvion, compAv) VALUES (1, 'A320', 1);
INSERT INTO Avion (idAvion, leTypeAvion, compAv) VALUES (2, 'A320', 3);
INSERT INTO Avion (idAvion, leTypeAvion, compAv) VALUES (3, 'A350', 1);
INSERT INTO Avion (idAvion, leTypeAvion, compAv) VALUES (4, 'A320', 2);
INSERT INTO Avion (idAvion, leTypeAvion, compAv) VALUES (5, 'B747', 1);
INSERT INTO Avion (idAvion, leTypeAvion, compAv) VALUES (6, 'A350', 4);
INSERT INTO Avion (idAvion, leTypeAvion, compAv) VALUES (7, 'B747', 4);
INSERT INTO Avion (idAvion, leTypeAvion, compAv) VALUES (8, 'A320', 5);
INSERT INTO Avion (idAvion, leTypeAvion, compAv) VALUES (9, 'A320', 5);

--------------------------------------------------------
-- Table AtravaillePour
--------------------------------------------------------
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (4, 1);
INSERT INTO ATravaillePour(lePilote, laComp) VALUES (4, 2);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (4, 3);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (4, 4);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (4, 5);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (1, 1);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (1, 2);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (1, 3);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (1, 5);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (2, 3);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (2, 5);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (3, 5);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (5, 4);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (5, 3);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (7, 4);
INSERT INTO ATravaillePour (lePilote, laComp) VALUES (7, 1);
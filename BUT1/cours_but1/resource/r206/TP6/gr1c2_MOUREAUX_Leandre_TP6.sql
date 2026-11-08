USE bd_r206;

-- Q1

CREATE OR REPLACE VIEW vue_PiloteEtCompagnie
AS
SELECT nomPilote, nomComp
FROM Pilote
	JOIN Compagnie ON compPil = idComp
;

SELECT *
FROM vue_PiloteEtCompagnie;
/*
'Ridard', 'Air France'
'Naert', 'EasyJet'
'Godin', 'Ryanair'
'Fleurquin', 'Air France'
'Pham', 'American Airlines'
'Kamp', 'American Airlines'
*/

CREATE OR REPLACE VIEW vue_Compagnie_sans_Avion
AS 
SELECT idComp
FROM Compagnie
EXCEPT
SELECT compAv
FROM Avion
;

SELECT *
FROM vue_Compagnie_sans_Avion;
/*
aucune ligne sélectionnée
*/

CREATE OR REPLACE VIEW vue_Pilote_Sans_Qualification
AS
SELECT idPilote
FROM Pilote
EXCEPT
SELECT unPilote
FROM Qualification
;

SELECT * 
FROM vue_Pilote_Sans_Qualification;
/*
6
*/


CREATE OR REPLACE VIEW vue_Pilote_Illegitime
AS
SELECT idPilote
FROM Pilote
WHERE compPil IS NOT NULL
EXCEPT
SELECT unPilote
FROM Qualification
	JOIN Pilote ON unPilote = idPilote
		JOIN Avion ON compPil = compAv
WHERE unTypeAvion = leTypeAvion
;

SELECT *
FROM vue_Pilote_Illegitime;
/*
aucune ligne sélectionnée
*/

CREATE OR REPLACE VIEW vue_nbAvion
AS
SELECT idComp, COUNT(idAvion) nb_Avion
FROM Compagnie
	LEFT JOIN Avion ON idComp = compAv
GROUP BY idComp
;

SELECT *
FROM vue_nbAvion;
/*
'1', '3'
'2', '1'
'3', '1'
'4', '2'
'5', '2'
*/

CREATE OR REPLACE VIEW vue_Compagnie_Complete
AS
SELECT Compagnie.idComp, nomComp, pays, estLowCost, nb_Avion
FROM Compagnie
	JOIN vue_nbAvion ON Compagnie.idComp = vue_nbAvion.idComp
;
SELECT idComp, nomComp, nb_Avion
FROM vue_Compagnie_Complete;
/*
'1', 'Air France', '3'
'2', 'Corsair International', '1'
'3', 'EasyJet', '1'
'4', 'American Airlines', '2'
'5', 'Ryanair', '2'
*/

CREATE OR REPLACE VIEW vue_nbQualification
AS
SELECT idPilote, COUNT(unTypeAvion) nb_Qualification
FROM Pilote
	LEFT JOIN Qualification ON idPilote = unPilote
GROUP BY idPilote
;

SELECT * 
FROM vue_nbQualification;
/*
'1', '2'
'2', '2'
'3', '1'
'4', '3'
'5', '2'
'6', '0'
'7', '2'
*/

CREATE OR REPLACE VIEW vue_Pilote_Experimente
AS
SELECT idPilote, 1 est_Experimente
FROM Pilote
WHERE nbHVol >= (650*4)
;

SELECT *
FROM vue_Pilote_Experimente;
/*
'4', '1'
'7', '1'
*/

CREATE OR REPLACE VIEW vue_Pilote_Complete
AS
SELECT P.idPilote, nomPilote, nbHVol, compPil, nb_Qualification, est_Experimente

FROM Pilote P
	JOIN vue_nbQualification vue_Q ON P.idPilote = vue_Q.idPilote
		LEFT JOIN vue_Pilote_Experimente vue_P ON P.idPilote = vue_P.idPilote
;

SELECT idPilote, nomPilote, nb_Qualification, est_Experimente
FROM vue_Pilote_Complete;
/*
'1', 'Ridard', '2', NULL
'2', 'Naert', '2', NULL
'3', 'Godin', '1', NULL
'4', 'Fleurquin', '3', '1'
'5', 'Pham', '2', NULL
'6', 'Kerbellec', '0', NULL
'7', 'Kamp', '2', '1'
*/
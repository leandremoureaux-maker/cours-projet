USE bd_iut;

-- test lecture 
SELECT *
FROM Enseignant;

SELECT *
FROM GroupeInfo1;

SELECT *
FROM Etudiant;

SELECT *
FROM Entreprise;

SELECT *
FROM Stagiaire;

SELECT *
FROM Apprenti;

SELECT *
FROM vue_Etud_Stag_Ent;

SELECT *
FROM vue_Etud_App_Ent;


-- test écriture 
-- Enseignant

DELETE 
FROM Enseignant 
WHERE idEns = 'DP';

INSERT INTO Enseignant 
VALUES ('DP', 'DUPONT', 'Jean');

UPDATE Enseignant
SET prenomEns = 'Janne'
WHERE idEns = 'DP';

-- Goupe info 

DELETE 
FROM GroupeInfo1 
WHERE idGroupe = 'E';

INSERT INTO GroupeInfo1 
VALUES ('E', 'MM');

UPDATE GroupeInfo1
SET tuteurGroupe = 'RF'
WHERE idGroupe = 'E';

-- Etudiant

DELETE 
FROM Etudiant 
WHERE idEtud = 2501295;

INSERT INTO Etudiant 
VALUES(2501295,'MOUREAUX','Leandre','M','STI2D','LYCEE LESAGE','56','C','CYBER',NULL,NULL);

UPDATE Etudiant
SET nomLycee = null
WHERE idEtud = 2501295;

-- Entreprise

DELETE 
FROM Entreprise 
WHERE idEntreprise = 727;

INSERT INTO Entreprise 
VALUES (727, 'JEAN-MICHE.JAVA', 56);

UPDATE Entreprise
SET depEntreprise = 35
WHERE idEntreprise = 727;

-- Stagiaire

DELETE 
FROM Stagiaire 
WHERE etudStagiaire = 21900678;

INSERT INTO Stagiaire 
VALUES (21900678, 1);

UPDATE Stagiaire
SET entrepriseStage = 2
WHERE etudStagiaire = 21900678;


-- Apprenti

DELETE 
FROM Apprenti 
WHERE etudApp = 21905324;

INSERT INTO Apprenti 
VALUES (21905324, 1, 'TG');

UPDATE Apprenti
SET tuteurApp = 'HT'
WHERE etudApp = 21905324;

-- a revoir avec Pham ou lalande
/*
-- vue_Etud_Stag_Ent

DELETE 
FROM vue_Etud_Stag_Ent 
WHERE idEtud = 21900678;

INSERT INTO vue_Etud_Stag_Ent (idEtud, etudStagiaire, entrepriseStage, idEntreprise) 
VALUES (21900678, 21900678, 10, 10);
*/
UPDATE vue_Etud_Stag_Ent
SET poursuiteEtudes = 'Master'
WHERE idEtud = 21900265;
/*
-- vue_Etud_App_Ent

DELETE 
FROM vue_Etud_App_Ent 
WHERE idEtud = 21905324;

INSERT INTO vue_Etud_App_Ent (idEtud, etudApp, entrepriseApp, idEntreprise, tuteurApp) 
VALUES (21905324, 21905324, 5, 5, 'RF');
*/
UPDATE vue_Etud_App_Ent
SET prenomEtud = 'TEST'
WHERE idEtud = 21901680;
/*
*/
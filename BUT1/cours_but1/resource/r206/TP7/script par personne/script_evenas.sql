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
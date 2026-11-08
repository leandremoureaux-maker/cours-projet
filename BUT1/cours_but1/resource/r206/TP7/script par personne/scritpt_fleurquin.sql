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

UPDATE Etudiant 
SET poursuiteEtudes = 'Master animalier' 
WHERE idEtud = 21900754;
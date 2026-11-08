-- Active: 1778506486942@@127.0.0.1@3306@bd_velo
USE bd_velo;
-- Q1)
SELECT * FROM Quartier;
-- 18 row(s)

SELECT * FROM Compteur;
-- 52 row(s)

SELECT * FROM DateInfo;
-- 24 row(s)

SELECT * FROM Comptage;
-- 1200 row(s)

-- Q2)
SELECT idQuartier
FROM Quartier, Compteur
WHERE unQuartier != idQuartier
EXCEPT
SELECT idQuartier
FROM Quartier, Compteur
WHERE unQuartier = idQuartier
;

-- Q3)
SELECT DISTINCT Q.idQuartier
FROM Quartier Q
JOIN Compteur C1 ON Q.idQuartier = C1.unQuartier
JOIN Compteur C2 ON Q.idQuartier = C2.unQuartier
WHERE C1.idCompteur != C2.idCompteur;
/*

*/

-- Q4)
SELECT nomCompteur,COUNT(*) as nbCompteur
FROM Compteur
GROUP BY nomCompteur
ORDER BY nbCompteur DESC;
/*

*/

-- Q5)
SELECT nomCompteur
FROM Compteur
WHERE nomCompteur LIKE UPPER('%VERS NORD');
/*

*/

-- Q6) a revoir 
SELECT MIN(LongueurPisteVelo) AS minPiste, Max(LongueurPisteVelo) AS maxPiste, AVG(LongueurPisteVelo) AS moyPiste
FROM Quartier;


-- Q7)
SELECT nomQuartier,longueurPisteVelo
FROM Compteur, Quartier
WHERE nomCompteur LIKE UPPER('%VERS SUD')
AND unQuartier = idQuartier;


-- Q8)
SELECT c.leCompteur, c.laDate
FROM Comptage c
WHERE c.nbVelos = (SELECT MAX(nbVelos) FROM Comptage);


-- Q9)
SELECT Jour, AVG(nbVelos) AS moyVelos
FROM Comptage
LEFT JOIN DateInfo ON date = laDate
GROUP BY jour
ORDER BY jour DESC;


-- Q10)
SELECT nomQuartier , COUNT(idCompteur) AS nbCompteur
FROM Quartier
LEFT JOIN Compteur ON idQuartier = unQuartier
GROUP BY nomQuartier
ORDER BY(nomQuartier) DESC;
/*

*/

-- Q11)
SELECT IdCompteur, SUM(nbVelos) AS SommeVélos
FROM Compteur
LEFT JOIN Comptage ON leCompteur = idCompteur
GROUP BY idCompteur;

-- Q12)
SELECT nomQuartier, COUNT(*) AS cpt
FROM Quartier
JOIN Compteur ON idQuartier = unQuartier
GROUP BY idQuartier, nomQuartier
HAVING COUNT(*) = (
    SELECT MAX(nb_compteurs)
    FROM (
        SELECT COUNT(*) AS nb_compteurs
        FROM Compteur
        GROUP BY unQuartier
    ) AS subQuery
);

SELECT nomQuartier, COUNT(idCompteur) AS cpt
FROM Quartier
LEFT JOIN Compteur ON idQuartier = unQuartier
GROUP BY nomQuartier
ORDER BY cpt DESC
LIMIT 1;

-- Q13)
SELECT idQuartier, nbCompteur
FROM (
    SELECT idQuartier, COUNT(idCompteur) AS nbCompteur
    FROM Quartier
    LEFT JOIN Compteur ON idQuartier = unQuartier
    GROUP BY idQuartier
) AS total
WHERE nbCompteur > (
    SELECT AVG(nbCompteur) 
    FROM (SELECT COUNT(idCompteur) AS nbCompteur 
          FROM Quartier
          LEFT JOIN Compteur ON idQuartier = unQuartier
          GROUP BY idQuartier
         ) AS moy
);

-- Q14)
SELECT 
    Q.idQuartier, 
    COUNT(Cpt.leCompteur) AS nombre_anomalies_fortes
FROM Quartier Q
LEFT JOIN Compteur C ON Q.idQuartier = C.unQuartier
LEFT JOIN Comptage Cpt ON C.idCompteur = Cpt.leCompteur 
                      AND UPPER(Cpt.probAnomalie) = 'FORTE'
GROUP BY Q.idQuartier

-- Q15)
SELECT vacances, COUNT(date) AS nombre_de_dates
FROM DateInfo
GROUP BY vacances;

-- Q16)
SELECT date, MAX(tempMoy)
FROM DateInfo;

-- Q17) 
SELECT laDate, AVG(nbVelos) AS dateMoy
FROM Comptage
GROUP BY laDate
HAVING AVG(nbVelos) < (SELECT AVG(nbVelos) 
                       FROM Comptage
);

-- Q18)

SELECT idCompteur, nomCompteur
FROM Compteur
WHERE NOT EXISTS (SELECT date 
                  FROM DateInfo
                  WHERE vacances = 'Hors Vacances'
                  AND NOT EXISTS (SELECT * FROM Comptage
                                  WHERE Comptage.leCompteur = Compteur.idCompteur
                                  AND Comptage.laDate = DateInfo.date
                                 )
);

-- Q19)
CREATE VIEW Compteur_a_un_Comptage AS
SELECT idCompteur, nomCompteur, unQuartier
FROM Compteur
LEFT JOIN Comptage ON idCompteur = leCompteur
WHERE leCompteur IS NULL;

SELECT * FROM Compteur_a_un_Comptage;



-- Q20
CREATE VIEW nb_Comptages_réaliser_par_compteur AS
SELECT idCompteur, nomCompteur, COUNT(laDate) AS nbComptages
FROM Compteur
LEFT JOIN Comptage ON idCompteur = leCompteur
GROUP BY idCompteur, nomCompteur;

SELECT * FROM nb_Comptages_réaliser_par_compteur;

-- 3 Administration

-- Q21)

CREATE USER 'user1'@'localhost' IDENTIFIED BY 'mdp_user1';
CREATE USER 'user2'@'localhost' IDENTIFIED BY 'mdp_user2';

-- Q22)
-- création des roles 
DROP ROLE 'lecteur', 'correcteur1', 'correcteur2';
CREATE ROLE 'lecteur', 'correcteur1', 'correcteur2';

-- droit de d'intérrogation sur toutes les tables
GRANT SELECT 
ON bd_velo.*
TO 'lecteur';

-- droit de modification et de suppression sur les tables Compteur et Quartier
GRANT UPDATE, DELETE
ON bd_velo.Quartier
TO 'correcteur1';

GRANT UPDATE, DELETE
ON bd_velo.Compteur
TO 'correcteur1';

-- droits d'écriture sur les colonnes nbVelos de la tables Comptage
GRANT SELECT (nbVelos), INSERT, DELETE, UPDATE
    ON bd_velo.Comptage
	TO 'correcteur2';

-- Q23)
GRANT 'lecteur','correcteur1'
TO 'user1'@'localhost';

GRANT 'correcteur2'
TO 'user2'@'localhost';

-- Q24)
/* commande faite dans le shell

-- user1 --

-- test role lecteur
SELECT * FROM Quartier LIMIT 1;
-- 21548.7  Centre Ville  1

-- test role correcteur
UPDATE Comptage SET nbVelos = 100 WHERE leCompteur = 665;
-- n'a pas marcher car le role correcteur1 donne le droit de d'update et de suppression que sur la tables Compteur et Quartier

-- user2 --
UPDATE Comptage SET nbVelos = 500 WHERE leCompteur = 667 AND laDate = '2023-01-24';

SELECT * FROM Comptage;
-- ne marche pas car user2 n'a pas le role lecteur

UPDATE Comptage SET probAnomalie = 'Forte' WHERE leCompteur = 667;
-- ne marche pas car user2 ne peux pas modifier d'autres colones 
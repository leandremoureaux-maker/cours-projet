USE S204_bd;
-- 1) Jointure interne
SELECT affectation
FROM Gare
INNER JOIN Commune ON affectation = idCommune;
-- 137 rows
/*
22013
22020
22025
22025
22032
...
*/


-- 2) Auto Jointure
SELECT nomCommune, nbMaison
FROM statCommuneAnnee, Commune
WHERE laCommune = idCommune;
-- 4803 rows
/*
ALLINEUC	3
ALLINEUC	8
ALLINEUC	7
ALLINEUC	4
ANDEL	    15
...     ...
*/


-- 3) Jointure externe (1)
SELECT affectation
FROM Gare
RIGHT JOIN Commune ON affectation = idCommune;
-- 1224 rows
/*
(NULL)
(NULL)
(NULL)
(NULL)
(NULL)
...
*/


-- 4) Jointure externe (2)
SELECT nom, idDep 
FROM Departement
LEFT JOIN Aeroport ON idDep = DepAeroport
WHERE nom LIKE(UPPER('%LORIENT%'));
-- 1 row
/*
LORIENT-LANN-BIHOUE     56
*/


-- 5) sous-requête IN 
SELECT nomGare
FROM Gare G
JOIN Commune C ON C.idCommune = G.affectation 
WHERE UPPER(nomCommune) IN ('VANNES', 'RENNES', 'LORIENT');
-- 5 rows
/*
LA POTERIE
RENNES
PONTCHAILLOU
LORIENT
VANNES
*/


-- 6) sous-requête NOT IN 
SELECT nomGare
FROM Gare G
JOIN Commune C ON C.idCommune = G.affectation 
WHERE UPPER(nomCommune) NOT IN ('VANNES', 'RENNES', 'LORIENT')
AND estFret = TRUE;
-- 46 rows
/*
ST-JACQUES-DE-LA-LANDE
L'HERMITAGE-MORDELLES
LA BROHINIERE
MONTAUBAN-DE-BRETAGNE
ST-MEEN
...
*/


-- 7) sous-requête EXISTS
SELECT c.idCommune, c.nomCommune
FROM Commune c
WHERE EXISTS (
    SELECT *
    FROM statCommuneAnnee s
    WHERE s.laCommune = c.idCommune
      AND s.prixMoyen LIKE('80966.7%')
);
-- 1 row
/*
22001	ALLINEUC
*/


-- 8) sous-requête EXISTS
SELECT c.idCommune, c.nomCommune
FROM Commune c
WHERE NOT EXISTS (
    SELECT *
    FROM statCommuneAnnee s
    WHERE s.laCommune = c.idCommune
      AND s.prixMoyen LIKE('1%')
);
-- 164 rows
/*
22005   BELLE-ISLE-EN-TERRE
22016   ILE-DE-BREHAT
22024   CALANHEL
22025   CALLAC
22033   CAUREL
*/


-- 9) regroupement sans fonction de groupe  count()
SELECT COUNT(nomCommune)
FROM Commune;
-- 1 row
/*
1207
*/


-- 10) regroupement sans fonction de groupe MAX()
-- changer si j'utilise workbench
SELECT MAX(prixMoyen)
FROM statCommuneAnnee,Commune
WHERE laCommune = idCommune;
-- 1 row
/*
22001   ALLINEUC    603838
*/


-- 11) regroupement avec fonction de groupe COUNT() ET GROUP BY
SELECT COUNT(nomCommune), depDeCommune
FROM Commune
GROUP BY depDeCommune;
-- 4 rows
/*
348 22
277 29 
333 35
249 56
*/


-- 12) regroupement avec fonction de groupe 
SELECT nomDep,MAX(prixMoyen)
FROM statCommuneAnnee 
JOIN Commune  ON laCommune = idCommune
JOIN Departement  ON depDeCommune = idDep
GROUP BY idDep, nomDep;

-- 4 rows
/*
COTES-D'ARMOR   502136
FINISTERE   365129
ILLE-ET-VILAINE 514077
MORBIHAN    603838
*/


-- 13) regroupement et restriction (avec HAVING) MAX()
SELECT laCommune, nomCommune, MAX(nbMaison)
FROM statCommuneAnnee, Commune
WHERE idCommune = laCommune 
GROUP BY laCommune
HAVING MAX(nbMaison) > 300;
-- 7 rows
/*
22278 SAINT-BRIEUC  525
29019 BREST 784
29232 QUIMPER 668
35238 RENNES  567
35288 SAINT-MALO  396
...
*/


-- 14) regroupement et restriction (avec HAVING) AVG()
SELECT laCommune, nomCommune, AVG(nbMaison) AS Moy_nb_maison_par_Année
FROM statCommuneAnnee, Commune
WHERE idCommune = laCommune 
GROUP BY laCommune
HAVING AVG(nbMaison) > 300;
-- 7 rows
/*
22278 SAINT-BRIEUC  432.7500
29019 BREST 747.0000
29232 QUIMPER 607.0000
35238 RENNES  533.2500
35288 SAINT-MALO  387.7500
...
*/


-- 15) division division normale 
-- uniquement les villes ayant une gare de fret et ayant des statistique pour les années 2018 et 2021
SELECT DISTINCT idCommune, nomCommune
FROM Commune 
JOIN Gare  ON idCommune = affectation
WHERE estFret = TRUE
AND NOT EXISTS (
    SELECT annee 
    FROM Annee 
    WHERE annee IN (2018, 2021)
    EXCEPT
    SELECT lannee 
    FROM statCommuneAnnee 
    WHERE laCommune = idCommune
);
-- 46 rows
/*
35238 RENNES
35281 SAINT-JACQUES-DE-LA-LANDE
35131 L'HERMITAGE
35184 MONTAUBAN-DE-BRETAGNE
35184 MONTAUBAN-DE-BRETAGNE
...
*/


-- 16) division division exacte
-- uniquement les villes n'ayant pas une gare de fret et ayant des statistique pour les années 2018 et 2021
SELECT DISTINCT idCommune, nomCommune
FROM Commune 
JOIN Gare  ON idCommune = affectation
WHERE estFret = FALSE
AND NOT EXISTS (
    SELECT annee 
    FROM Annee 
    WHERE annee IN (2018, 2021)

    EXCEPT
    SELECT lannee 
    FROM statCommuneAnnee 
    WHERE laCommune = idCommune
)
AND EXISTS (
    SELECT lannee 
    FROM statCommuneAnnee 
    WHERE laCommune = idCommune
    EXCEPT
    SELECT annee 
    FROM Annee 
    WHERE annee IN (2018, 2021)
);
-- 76 rows
/*
35047 BRUZ
22233 PLOURIVO
35051 CESSON-SEVIGNE
35238 RENNES
35352 VERN-SUR-SEICHE
...
*/


-- 17) vue permettant de valider cette contraintes textuel : si une commune A est voisine d'une commune B la Commune B est forcément voisine avec la A
DROP VIEW IF EXISTS vue_lignes_symetriques_manquantes;

CREATE VIEW vue_lignes_symetriques_manquantes AS
SELECT idCommune2 AS commune1, idCommune1 AS commune2
FROM EstVoisine v1
WHERE NOT EXISTS (
    SELECT 1 
    FROM EstVoisine v2
    WHERE v2.idCommune1 = v1.idCommune2 
      AND v2.idCommune2 = v1.idCommune1
);
SELECT * FROM vue_lignes_symetriques_manquantes;
-- 3260 rows
-- renvoie tout les voisinnages manquant (car symétrie de voisinnage)


-- 18) pas d'auto voisinage
DROP VIEW IF EXISTS vue_erreur_auto_voisinage;
CREATE VIEW vue_erreur_auto_voisinage AS
SELECT idCommune1, idCommune2
FROM EstVoisine
WHERE idCommune1 = idCommune2;
-- SELECT * FROM vue_erreur_auto_voisinage
-- 0 rows
-- renvoie 0  lignes donc pas d'auto voisinnage



-- 19) vue global des statistique par année (gestion informations dérivables)
DROP VIEW IF EXISTS vue_stat_global_departement_par_ans;

CREATE VIEW vue_stat_global_departement_par_ans AS
SELECT DISTINCT idDep,nomDep,lannee,SUM(nbMaison) AS totalMaisonsDepartement,SUM(population) AS populationTotaleDepartement,AVG(prixM2Moyen), 2 AS prixM2MoyenDepartement
FROM Departement 
JOIN Commune  ON idDep = depDeCommune
JOIN statCommuneAnnee s ON idCommune = laCommune
GROUP BY idDep, nomDep, lannee;

SELECT * FROM vue_stat_global_departement_par_ans;
-- 16 rows
/*
22  COTES-D'ARMOR 2018  7322          1306.45
22  COTES-D'ARMOR 2019  8420  280698  1322.96
22  COTES-D'ARMOR 2020  8697  289858  1418.74
22  COTES-D'ARMOR 2021  10602         1597.17
29  FINISTERE 2018  9826              1418.71
...
*/


-- 20) vue du nombre de voisine par commune (gestion informations dérivables)
DROP VIEW IF EXISTS vue_nombre_voisins_commune;

CREATE VIEW vue_nombre_voisins_commune AS
SELECT idCommune,nomCommune,depDeCommune,COUNT(idCommune2) AS nbCommunesVoisines
FROM Commune 
LEFT JOIN EstVoisine  ON idCommune = idCommune1
GROUP BY idCommune, nomCommune, depDeCommune;

SELECT * FROM vue_nombre_voisins_commune;
-- 1207 ROWS
/*
22001 ALLINEUC  22  4
22002 ANDEL 22  2
22003 AUCALEUC  22  4
22004 BEGARD  22  7
22005 BELLE-ISLE-EN-TERRE 22  5
...
*/


-- BONUS 
-- question d'administration
/*
Dans le cadre d'un projet fictif, le gouvernement français souhaite centraliser les données des communes par région. 
Cette base de données doit recenser le nom et le code postal de chaque commune, 
leurs infrastructures de transport (présence d'une gare ou d'un aéroport), ainsi que des données démographiques (population, etc.).

J'ai été missionné pour concevoir la base de données dédiée aux communes bretonnes. 
L'étape de création des tables et de l'architecture étant terminée, 
je dois à présent définir et implémenter la gestion des rôles et des permissions (RBAC). 
L'objectif est de sécuriser la base de données en appliquant le principe du moindre privilège, 
afin d'éviter que des droits d'administrateur ne soient attribués par défaut à tous les utilisateurs.
*/

-- création des Role de la tables :
DROP ROLE IF EXISTS 'bd_Lecture_tables','bd_gestion_tables','bd_Gestion_Transport', 'bd_lectures_stats', 'admin';
CREATE ROLE 'bd_Lecture_tables','bd_gestion_tables','bd_Gestion_Transport', 'bd_lectures_stats', 'admin';


-- création des user du Scénario :
DROP USER IF EXISTS 'Employer1'@'localhost';
DROP USER IF EXISTS 'Employer2'@'localhost';
DROP USER IF EXISTS 'Employer3'@'localhost';
DROP USER IF EXISTS 'AdminBd'@'localhost';

CREATE USER 'Employer1'@'localhost'
IDENTIFIED BY 'mdp_employer1';

CREATE USER 'Employer2'@'localhost'
IDENTIFIED BY 'mdp_employer2';

CREATE USER 'Employer3'@'localhost'
IDENTIFIED BY 'mdp_employer3';

CREATE USER 'AdminBd'@'localhost'
IDENTIFIED BY 'mdp_admin';


-- initialisations des roels : 
GRANT SELECT 
  ON S204_bd.* 
  TO 'bd_Lecture_tables';

GRANT SELECT, INSERT, UPDATE, DELETE 
  ON S204_bd.* 
  TO 'bd_gestion_tables';

GRANT SELECT,INSERT, UPDATE, DELETE 
  ON S204_bd.Aeroport 
  TO 'bd_Gestion_Transport';

GRANT SELECT, INSERT, UPDATE, DELETE 
  ON S204_bd.Gare 
  TO 'bd_Gestion_Transport';

GRANT ALL PRIVILEGES 
ON S204_bd.* 
TO 'admin';

FLUSH PRIVILEGES;
-- attribution des privvilèges aux USER : 
GRANT 'bd_Lecture_tables' 
  TO 'Employer1'@'localhost';

GRANT 'bd_gestion_tables' 
  TO 'Employer2'@'localhost';

GRANT 'bd_Gestion_Transport' 
  TO 'Employer3'@'localhost';

GRANT 'admin' 
  TO 'AdminBd'@'localhost';

ALTER USER 'Employer1'@'localhost' DEFAULT ROLE 'bd_Lecture_tables';
ALTER USER 'Employer2'@'localhost' DEFAULT ROLE 'bd_gestion_tables';
ALTER USER 'Employer3'@'localhost' DEFAULT ROLE 'bd_Gestion_Transport';
ALTER USER 'AdminBd'@'localhost' DEFAULT ROLE 'admin';


/*
test dans le terminal mysql : 



-- Employer 1 : 

mysql> SELECT * FROM Departement;
+-------+-----------------+----------------------------+
| idDep | nomDep          | investissementCulturel2019 |
+-------+-----------------+----------------------------+
|    22 | COTES-D'ARMOR   |                    6196596 |
|    29 | FINISTERE       |                   13672777 |
|    35 | ILLE-ET-VILAINE |                   26901579 |
|    56 | MORBIHAN        |                    7107993 |
+-------+-----------------+----------------------------+
4 rows in set (0,001 sec)

mysql> SELECT * FROM Departement;
+-------+-----------------+----------------------------+
| idDep | nomDep          | investissementCulturel2019 |
+-------+-----------------+----------------------------+
|    22 | COTES-D'ARMOR   |                    6196596 |
|    29 | FINISTERE       |                   13672777 |
|    35 | ILLE-ET-VILAINE |                   26901579 |
|    56 | MORBIHAN        |                    7107993 |
+-------+-----------------+----------------------------+
4 rows in set (0,001 sec)

mysql> SELECT * FROM Gare;
+----------+----------------------------+---------+-------------+-------------+
| codeGare | nomGare                    | estFret | estVoyageur | affectation |
+----------+----------------------------+---------+-------------+-------------+
| 87159947 | KER-LANN                   |       0 |           1 |       35047 |
| 87322347 | TRAOU-NEZ                  |       0 |           1 |       22233 |
| 87334490 | CESSON-SEVIGNE             |       0 |           1 |       35051 |
| 87334508 | LA POTERIE                 |       0 |           1 |       35238 |
| 87471003 | RENNES                     |       1 |           1 |       35238 |
  ...       ...                           ...         ...             ...
137 rows in set (0,001 sec)

mysql> DROP TABLE Departement;
ERROR 1142 (42000): DROP command denied to user 'Employer1'@'localhost' for table 'Departement'
mysql> 

-- il ne peux que Select toutes les tables



-- Employer2 :

mysql> INSERT INTO Commune (idCommune, nomCommune, depDeCommune, estVoisine) VALUES (9999, 'Tréguier-les-Bains', 22, NULL);
Query OK, 1 row affected (0,005 sec)

mysql> DELETE FROM Commune WHERE idCommune = 9999;
Query OK, 1 row affected (0,005 sec)


-- il ne peux pas lire les tables autres




-- Employer3 : 

mysql> INSERT INTO Gare (codeGare, nomGare, estFret, estVoyageur, affectation) VALUES ('FRBRS02', 'Brest-Maritime', FALSE, TRUE, 29019);
Query OK, 1 row affected (0,003 sec)

mysql> DELETE FROM Gare WHERE codeGare = 'FRBRS02';
Query OK, 1 row affected (0,003 sec)

mysql> SELECT * FROM Gare;
+----------+----------------------------+---------+-------------+-------------+
| codeGare | nomGare                    | estFret | estVoyageur | affectation |
+----------+----------------------------+---------+-------------+-------------+
| 87159947 | KER-LANN                   |       0 |           1 |       35047 |
| 87322347 | TRAOU-NEZ                  |       0 |           1 |       22233 |
| 87334490 | CESSON-SEVIGNE             |       0 |           1 |       35051 |
| 87334508 | LA POTERIE                 |       0 |           1 |       35238 |
| 87471003 | RENNES                     |       1 |           1 |       35238 |
  ...       ...                           ...         ...             ...
137 rows in set (0,001 sec)

mysql> SELECT * FROM Departement;
ERROR 1142 (42000): SELECT command denied to user 'Employer3'@'localhost' for table 'Departement'
mysql> 

-- il n'a l'accès que sur les bases de données de trnasport ici Aéroport et Gare




-- Admin :
-- (tout ceux qui a été fait précédement peux être fait par lui il a tout les droits sur cette base)

mysql> SELECT * FROM Departement;
+-------+-----------------+----------------------------+
| idDep | nomDep          | investissementCulturel2019 |
+-------+-----------------+----------------------------+
|    22 | COTES-D'ARMOR   |                    6196596 |
|    29 | FINISTERE       |                   13672777 |
|    35 | ILLE-ET-VILAINE |                   26901579 |
|    56 | MORBIHAN        |                    7107993 |
+-------+-----------------+----------------------------+
4 rows in set (0,001 sec)

mysql> SELECT * FROM Departement;
+-------+-----------------+----------------------------+
| idDep | nomDep          | investissementCulturel2019 |
+-------+-----------------+----------------------------+
|    22 | COTES-D'ARMOR   |                    6196596 |
|    29 | FINISTERE       |                   13672777 |
|    35 | ILLE-ET-VILAINE |                   26901579 |
|    56 | MORBIHAN        |                    7107993 |
+-------+-----------------+----------------------------+
4 rows in set (0,001 sec)

mysql> SELECT * FROM Gare;
+----------+----------------------------+---------+-------------+-------------+
| codeGare | nomGare                    | estFret | estVoyageur | affectation |
+----------+----------------------------+---------+-------------+-------------+
| 87159947 | KER-LANN                   |       0 |           1 |       35047 |
| 87322347 | TRAOU-NEZ                  |       0 |           1 |       22233 |
| 87334490 | CESSON-SEVIGNE             |       0 |           1 |       35051 |
| 87334508 | LA POTERIE                 |       0 |           1 |       35238 |
| 87471003 | RENNES                     |       1 |           1 |       35238 |
  ...       ...                           ...         ...             ...
137 rows in set (0,001 sec)

mysql> INSERT INTO Commune (idCommune, nomCommune, depDeCommune, estVoisine) VALUES (9999, 'Tréguier-les-Bains', 22, NULL);
Query OK, 1 row affected (0,005 sec)

mysql> DELETE FROM Commune WHERE idCommune = 9999;
Query OK, 1 row affected (0,005 sec)

mysql> INSERT INTO Gare (codeGare, nomGare, estFret, estVoyageur, affectation) VALUES ('FRBRS02', 'Brest-Maritime', FALSE, TRUE, 29019);
Query OK, 1 row affected (0,003 sec)

mysql> DELETE FROM Gare WHERE codeGare = 'FRBRS02';
Query OK, 1 row affected (0,003 sec)


/*
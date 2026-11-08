USE bd_iut;
-- ----------------------------------------------------------------------------------------- --
-- Workbench / pham@localhost (ou tout les utilisateur ayant accès au roles bd_iut_lecture)  --
-- ----------------------------------------------------------------------------------------- --


-- note : l'utilisateur pham a accès a toutes ces requête ci dessous.

-- ------------------------ privillège de lecture ------------------------ --
-- user ayant accès a ces privillèges : Kamp / evenas / baudont / fleurquin

SELECT *
FROM Enseignant;
-- renvoie toute la table Enseignant
-- ce que cela donne quand l'utilisateur a le droit nécessaire
/*
DP	DUPONT	Janne
EL	Lemaitre	Elodie
FL	Lesueur	Francois
FME	Merciol	Francois
GK	Kerbellec	Goulven
...   	...		...
22 row(s) returned
*/

SELECT *
FROM GroupeInfo1;
-- renvoie toute la table GroupeInfo1
/*
B	HT
C	LN
D	PT
E	RF
A	TG
5 row(s) returned
*/

SELECT *
FROM Etudiant;
-- renvoie toute la table Etudiant
/*
2501295	MOUREAUX	Leandre	M	STI2D		56	C	CYBER		
21702527	VIAUD	BENJAMIN	M	S	LYCEE GEN TECH PRIVE NOTRE DAME DU VOEU	29	C	IA	FI	Licence Info Rennes
21802862	JOSSE	ELOUAN	M	S	LPO LYCEE DES METIERS COLBERT	56	D	DA	FI	
21807519	LEBORGNE	AYMERICK	M	S	LYCEE GENERAL ET TECHNOLOGIQUE JOLIOT-CU	56	A	IA	App	Licence info Rennes
21900078	RECOLIN	ANGELE	F	S	LYCEE POLYVALENT LES BOURDONNIERES	44	B	DA	FI	Licence Pro Nantes
...			...				...	...	...									...	...	...	...		....
109 row(s) returned
*/

SELECT *
FROM Entreprise;
-- renvoie toute la table Enseignant
/*
1	ACCENTURE	75
2	ADAPEI56	56
3	ADM	56
4	ALADOM	35
5	ANVERGUR	56
... 	...		...
72 row(s) returned
*/

SELECT *
FROM Stagiaire;
-- renvoie toute la table Stagiaire
/*
21900078	1
21903040	1
21900678	2
21902500	2
21900834	3
...			...
59 row(s) returned
*/

SELECT *
FROM Apprenti;
-- renvoie toute la table Apprenti
/*
21807519	5	RF
21900162	49	MM
21900219	49	MM
21900234	71	MM
21900238	64	MM
...			...	...
25 row(s) returned
*/

SELECT *
FROM vue_Etud_Stag_Ent;
-- renvoie toute la vue Etud_Stag_Ent
/*
21900078	RECOLIN	ANGELE	F	S	LYCEE POLYVALENT LES BOURDONNIERES	44	B	DA	FI	Licence Pro Nantes	21900078	1	1	ACCENTURE	75
21903040	LAGUE	PIERRE	M	S	LYCEE GENERAL FRANCOIS RENE DE CHATEAUBR	35	C	IA	FI	Licence info Vannes	21903040	1	1	ACCENTURE	75
21900678	AJELLO	PAUL	M	S	LYCEE GENERAL PRIVE ST FRANCOIS-XAVIER	56	B				21900678	2	2	ADAPEI56	56
21902500	BERNIER	ALLAN	M	STI2D	LYCEE GENERAL ET TECHNOLOGIQUE JOLIOT-CU	35	C	DA	FI	EPITECH Rennes	21902500	2	2	ADAPEI56	56
...			...				...	...		...											...	...	...	...	...							...	...	...			...
59 row(s) returned
*/

SELECT *
FROM vue_Etud_App_Ent;
-- renvoie toute la vue Etud_Stag_Ent
/*
21807519	LEBORGNE	AYMERICK	M	S	LYCEE GENERAL ET TECHNOLOGIQUE JOLIOT-CU	56	A	IA	App	Licence info Rennes	21807519	5	RF	5	ANVERGUR	56
21900162	MADELAINE	DYLAN	M	S	LYCEE GEN ET TECHNOL PRIVE ST SAUVEUR	35	C	DA	App	Licence info Vannes	21900162	49	MM	49	MENBAT	56
21900219	LE PORS	YANIS	M	S	LYCEE POLYVALENT PAUL SERUSIER	29	A	IA	App	Licence info Brest	21900219	49	MM	49	MENBAT	56
21900234	PLOQUIN	NATHAN	M	S	LY ST JOSEPH VANNES	56	C	IA	App	ENSIBS cyberdéfense	21900234	71	MM	71	YOGOKO	35
...			...				...	...	...						...	...	.. 	...					...			...	...	...	...		...
25 row(s) returned
*/


-- //--------------------------------------------------------------------------------------------------------------------------------------//

-- ------------------------ privillège d'écriture ------------------------ --

-- table Enseignant
-- user ayant accès a ces requêtes : kamp / evenas
DELETE 
FROM Enseignant 
WHERE idEns = 'DP';
-- supprime l'enseignant a l'id DP qui seras notre Enseignant test 
/*
1 row(s) affected
*/

INSERT INTO Enseignant 
VALUES ('DP', 'DUPONT', 'Jean');
-- ajoute un enseignant a l'id DP, le nom DUPONT, le prénom JEAN
/*
1 row(s) affected
*/

UPDATE Enseignant
SET prenomEns = 'Janne'
WHERE idEns = 'DP';
-- modifie le prénom de l'enseignant a l'id DP en Janne.
/*
1 row(s) affected
*/

-- -------------------------

-- table GoupeInfo1 
-- user ayant accès a ces requêtes : kamp / evenas
DELETE 
FROM GroupeInfo1 
WHERE idGroupe = 'E';
-- suprime le groupe info qui nous serivras de test
/*
1 row(s) affected
*/

INSERT INTO GroupeInfo1 
VALUES ('E', 'MM');
-- ajouter un groupe info E avec comme tuteur l'Enseignant avec comme idEns MM
/*
1 row(s) affected
*/

UPDATE GroupeInfo1
SET tuteurGroupe = 'RF'
WHERE idGroupe = 'E';
-- modifie le tuteur du groupeInfo1 a l'id E pour l'enseignant a l'idEns RF
/*
1 row(s) affected
*/

-- -------------------------

-- table Etudiant
-- user ayant accès a ces requêtes : kamp
DELETE 
FROM Etudiant 
WHERE idEtud = 22501295;
-- supprime l'etudiant a l'idEtud 22501295
/*
1 row(s) affected
*/

INSERT INTO Etudiant 
VALUES(22501295,'MOUREAUX','Leandre','M','STI2D','LYCEE LESAGE','56','C','CYBER',NULL,NULL);
-- ajoute un Etudiant a l'idEtud 22501295 avec toutes ces caractéristique
/*
1 row(s) affected
*/

UPDATE Etudiant
SET nomLycee = null
WHERE idEtud = 22501295;
-- modifie nomLycee de l'etudiant a l'idEtud 22501295 et le met a null
/*
1 row(s) affected
*/

-- autre user ayant accès a cette requêtes spécifiquement : fleurquin / kamp
UPDATE Etudiant 
SET poursuiteEtudes = 'Master animalier' 
WHERE idEtud = 21900754;
--  modifie poursuiteEtudes de l'étudiant avec l'idEns a 21900754 et la met a Master animalier
/*
1 row(s) affected
*/

-- -------------------------

-- table Entreprise
-- user ayant accès a ces requêtes : kamp
DELETE 
FROM Entreprise 
WHERE idEntreprise = 727;
-- supprime l'entreprise a l'idEntreprise 727
/*
1 row(s) affected
*/

INSERT INTO Entreprise 
VALUES (727, 'JEAN-MICHE.JAVA', 56);
-- l'ajouter un entreprise a l'idEntreprise 727 avec ces autres charactéristique 
/*
1 row(s) affected
*/

UPDATE Entreprise
SET depEntreprise = 35
WHERE idEntreprise = 727;
-- modifie le depEntreprise de l'entreprise a l'idEntreprise 727 et le met a 35
/*
1 row(s) affected
*/

-- -------------------------

-- table Stagiaire
-- user ayant accès a ces requêtes : kamp
DELETE 
FROM Stagiaire 
WHERE etudStagiaire = 21900678;
-- supprime de la table stagiaire le stagiaire avec l'attribut etudStagiaire 
/*
1 row(s) affected
*/

INSERT INTO Stagiaire 
VALUES (21900678, 1);
-- ajoute un stagiaire avec l'attribut etudStagiaire 21900678 et l'attribut entrepriseStage
/*
1 row(s) affected
*/

UPDATE Stagiaire
SET entrepriseStage = 2
WHERE etudStagiaire = 21900678;
--  modifie l'attbiut entrepriseStage du stagiarie ayant l'attibut etudStagiaire a 21900678
/*
1 row(s) affected
*/

-- -------------------------

-- table Apprenti
-- user ayant accès a ces requêtes : kamp
DELETE 
FROM Apprenti 
WHERE etudApp = 21905324;
-- supprime l'apprenti a l'attribut etudApp 21905324
/*
1 row(s) affected
*/

INSERT INTO Apprenti 
VALUES (21905324, 1, 'TG');
-- ajoute un apprenti a l'attribut etudApp 21900678, l'entrepriseApp 1, et le tuteurApp qui est TG
/*
1 row(s) affected
*/

UPDATE Apprenti
SET tuteurApp = 'HT'
WHERE etudApp = 21905324;
-- modifie le tuteur de l''apprenti pour HT
/*
1 row(s) affected
*/

-- -------------------------

-- vue vue_Etud_Stag_Ent
-- user ayant accès a ces requêtes : kamp / baudont
UPDATE vue_Etud_Stag_Ent
SET poursuiteEtudes = 'Master'
WHERE idEtud = 21900265;
-- modifie la poursuite d'etud en Master du stagiaire a l'idEtud 21900265
/*
1 row(s) affected
*/

-- -------------------------

-- vue vue_Etud_App_Ent
-- user ayant accès a ces requêtes : kamp
UPDATE vue_Etud_App_Ent
SET prenomEtud = 'TEST'
WHERE idEtud = 21901680;
-- modifie la prenomEtud a TEST du stagiaire a l'idEtud 21901680
/*
1 row(s) affected
*/


-- //--------------------------------------------------------------------------------------------------------------------------------------//


-- ------------------------ privillège de création et de suppression de tables ------------------------ --

-- user ayant accès a ces requêtes : lalande
DROP TABLE IF EXISTS EnseignantR206;
-- supprime la table EnseignantR206
/*
0 row(s) affected
*/

CREATE TABLE EnseignantR206(
    idEnsR206 VARCHAR(5),
    ResponsableRessource INTEGER,
    heureDeCoursRessources INTEGER,
    CONSTRAINT pk_EnseignantR206 PRIMARY KEY (idEnsR206)
);
-- crée la table EnseignantR206 avec les attribut idEnsR206 qui est la clée primaire / responsableRessources / heureDeCoursRessources
/*
0 row(s) affected
*/


-- ------------------------------------------------------------------------------------------------ 

-- Q12
-- réponse écrite : crée un role pour chaque privillège autre que bd iut_lecture et bd iut_ecriture

-- supression des roles demander pour bon fonctionnement du script quand on le relance
DROP ROLE IF EXISTS 'bd_iut_rw_all','bd_iut_gestion_etud','bd_iut_rw_vue_app','bd_iut_edit_poursuite','bd_iut_creaDrop_table';
-- supprime les roles que nous avons besoin si ils exists 
/*
0 row(s) affected
*/

-- création des roles demander
CREATE ROLE 'bd_iut_rw_all','bd_iut_gestion_etud','bd_iut_rw_vue_app','bd_iut_edit_poursuite','bd_iut_creaDrop_table';
-- crée les roles que nous avons besoin
/*
0 row(s) affected
*/

-- ------------------------ bd_iut_rw_all ------------------------ --

-- role d'écriture et de lecture
GRANT SELECT, INSERT, DELETE, UPDATE
    ON bd_iut.*
    TO 'bd_iut_rw_all';
-- ajoute les pirvillèges : select / insert / delete / update  sur la base de donnée a ce role
/*
0 row(s) affected
*/


-- ------------------------ bd_iut_gestion_etud ------------------------ --

-- privillège de lecture des tables
GRANT SELECT
    ON bd_iut.*
    TO 'bd_iut_gestion_etud';
-- ajoute le privillège : select sur la base de donnée a ce role
/*
0 row(s) affected
*/

-- privillège écriture sur la table Etudiant 
GRANT INSERT, DELETE, UPDATE
    ON bd_iut.Etudiant 
    TO 'bd_iut_gestion_etud';
-- ajoute les privillèges : insert / delete / update sur la tables étudiant a ce role
/*
0 row(s) affected
*/

-- privillège écriture sur la tables GroupeInfo1
GRANT INSERT, DELETE, UPDATE
    ON bd_iut.GroupeInfo1 
    TO 'bd_iut_gestion_etud';
-- ajoute les privillèges : insert / delete / update sur la tables GroupeInfo1 a ce role
/*
0 row(s) affected
*/
 
-- ------------------------ bd_iut_rw_vue_app ------------------------ --

-- privillège de lecture des tables
GRANT SELECT
    ON bd_iut.*
    TO 'bd_iut_rw_vue_app';
-- ajoute le privillège : select sur la base de donnée a ce role
/*
0 row(s) affected
*/

-- privillège écriture sur la vue vue_Etud_App_Ent
GRANT INSERT, DELETE, UPDATE
    ON bd_iut.vue_Etud_App_Ent
    TO 'bd_iut_rw_vue_app';
-- ajoute les privillège : insert / delete / update sur la vue vue_Etud_App_Ent a ce role
/*
0 row(s) affected
*/


-- ------------------------ bd_iut_edit_poursuite ------------------------ --

-- privillège de lecture
GRANT SELECT
    ON bd_iut.*
    TO 'bd_iut_edit_poursuite';
-- ajoute le privillège : select sur la base de donnée a ce role
/*
0 row(s) affected
*/

-- privillège d'écriture uniquement sur la colone poursuiteEtudes de la tables Etudiant
GRANT SELECT (poursuiteEtudes), INSERT, DELETE, UPDATE
    ON bd_iut.Etudiant
    TO 'bd_iut_edit_poursuite';
-- ajoute les privillège : insert / delete / update uniquement sur la colone poursuiteEtudes dans la tables Etudiant a ce role
/*
0 row(s) affected
*/


-- ------------------------ bd_iut_admin_schema ------------------------ --

GRANT CREATE, DROP 
    ON bd_iut.*
    TO 'bd_iut_creaDrop_table';
-- ajoute les privillèges : create / drop sur la base de donnée a ce role
/*
0 row(s) affected
*/

-- vérification des roles crée
SELECT 
    CONCAT(user, '@', host) AS compte, 
    Db, 
    Select_priv, Insert_priv, Update_priv, Delete_priv, Create_priv, Drop_priv
FROM mysql.db
WHERE Db = 'bd_iut' OR user LIKE 'bd_iut_%';
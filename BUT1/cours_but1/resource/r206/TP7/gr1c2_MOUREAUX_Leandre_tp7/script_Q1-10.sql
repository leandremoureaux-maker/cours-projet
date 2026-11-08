USE bd_r206;

-- -------------------------
-- shell / root@localhost --
-- -------------------------


-- 1 - Administration avec Shell
/*
Q1)
select user FROM mysql.user ;
+-------------------+
| user              |
+-------------------+
| leandre@localhost |
| aSupr             |
| mysql.infoschema  |
| mysql.session     |
| mysql.sys         |
| root              |
+-------------------+
6 rows in set (0.0014 sec)

SHOW DATABASES ;
+--------------------+
| Database           |
+--------------------+
| bd_asupr           |
| bd_r206            |
| information_schema |
| mysql              |
| performance_schema |
| sys                |
+--------------------+
6 rows in set (0.0016 sec)

DROP USER aSupr@localhost;
Query OK, 0 rows affected (0.0037 sec)
DROP DATABASE bd_asupr;
Query OK, 0 rows affected (0.0093 sec)

Q2)
CREATE DATABASE bd_iut;
Query OK, 1 row affected (0.0133 sec)

CREATE USER 'pham'@'localhost' IDENTIFIED BY 'mdp_pham';
Query OK, 0 rows affected (0.0077 sec)

GRANT ALL PRIVILEGES ON *.* TO pham@localhost WITH GRANT OPTION;
Query OK, 0 rows affected (0.0162 sec)

Q3)
\use bd_iut
puis insérer dans le shell le script de création et de remplissage

*/

-- -----------------------------
-- Workbench / Pham@localhost --
-- -----------------------------

-- Q4)
DROP VIEW IF EXISTS vue_Etud_Stag_Ent;
DROP VIEW IF EXISTS vue_Etud_App_Ent;

CREATE VIEW vue_Etud_Stag_Ent AS
	SELECT * 
    FROM Etudiant, Stagiaire, Entreprise
    WHERE idEtud = etudStagiaire
    AND idEntreprise = entrepriseStage
    WITH CHECK OPTION;
    
CREATE VIEW vue_Etud_App_Ent AS
	SELECT * 
    FROM Etudiant, Apprenti, Entreprise
    WHERE idEtud = etudApp
    AND idEntreprise = entrepriseApp
    WITH CHECK OPTION;

SELECT *
FROM vue_Etud_Stag_Ent;

SELECT * 
FROM vue_Etud_App_Ent;

-- Q5)
DROP USER IF EXISTS 'kamp'@'localhost';
DROP USER IF EXISTS 'evenas'@'localhost';
DROP USER IF EXISTS 'baudont'@'localhost';
DROP USER IF EXISTS 'fleurquin'@'localhost';
DROP USER IF EXISTS 'lalande'@'localhost';

-- utilisateur kamp
CREATE USER 'kamp'@'localHost'
IDENTIFIED BY 'mdp_kamp';

-- utilisateur evenas
CREATE USER 'evenas'@'localhost'
IDENTIFIED BY 'mdp_evenas';

-- utilisateur baudont
CREATE USER 'baudont'@'localhost'
IDENTIFIED BY 'mdp_baudont';

-- utilisateur fleurquin
CREATE USER 'fleurquin'@'localhost'
IDENTIFIED BY 'mdp_fleurquin';

-- utilisateur lalande
CREATE USER 'lalande'@'localhost'
IDENTIFIED BY 'mdp_lalande';


-- Q6)
-- changement de mot de passe 
ALTER USER 'lalande'@'localhost'
IDENTIFIED BY 'mdp_lalande_test';
-- remis au mots de passe d'avant 
ALTER USER 'lalande'@'localhost'
IDENTIFIED BY 'mdp_lalande';


-- Q7)
DROP ROLE IF EXISTS 'bd_iut_lecture','bd_iut_ecriture';
CREATE ROLE 'bd_iut_lecture','bd_iut_ecriture';

GRANT SELECT 
	ON bd_iut.*
	TO 'bd_iut_lecture';

GRANT INSERT, DELETE, UPDATE
	ON bd_iut.*
	TO 'bd_iut_ecriture';
    
-- Q8)
-- privilège lecture
GRANT 'bd_iut_lecture'
TO 'kamp'@'localhost','evenas'@'localhost','baudont'@'localhost','fleurquin'@'localhost';

-- privilège kamp
GRANT 'bd_iut_ecriture'
	TO 'kamp'@'localhost';
    
-- privilège evenas
GRANT INSERT, DELETE, UPDATE
	ON bd_iut.Etudiant
    TO 'evenas'@'localhost';
    
GRANT INSERT, DELETE, UPDATE
	ON bd_iut.GroupeInfo1
    TO 'evenas'@'localhost';
    
-- privilège baudont
GRANT INSERT, DELETE, UPDATE
	ON bd_iut.vue_Etud_App_Ent
	TO 'baudont'@'localhost';
    
    
-- privilège fleurquin
GRANT SELECT (poursuiteEtudes), INSERT, DELETE, UPDATE
    ON bd_iut.Etudiant
	TO 'fleurquin'@'localhost';


-- privilège lalande

DROP ROLE IF EXISTS 'bd_iut_creation','bd_iut_suppression';
CREATE ROLE 'bd_iut_creation','bd_iut_suppression';

GRANT CREATE
	ON bd_iut.*
	TO 'bd_iut_creation';
    
GRANT DROP 
	ON bd_iut.*
	TO 'bd_iut_suppression';

GRANT 'bd_iut_creation','bd_iut_suppression'
    TO 'lalande'@'localhost' ;

    
SET DEFAULT ROLE ALL
TO 'kamp'@'localhost','evenas'@'localhost','baudont'@'localhost','fleurquin'@'localhost','lalande'@'localhost';

-- Q9)
REVOKE 'bd_iut_lecture', 'bd_iut_ecriture'
	FROM 'kamp'@'localhost';

GRANT 'bd_iut_lecture', 'bd_iut_ecriture'
	TO 'kamp'@'localhost';
    
    
SET DEFAULT ROLE ALL
TO 'kamp'@'localhost';


-- Q10)
SELECT * FROM mysql.default_roles 
WHERE USER = 'kamp' ;

SELECT * FROM mysql.default_roles 
WHERE USER = 'evenas';

SELECT * FROM mysql.default_roles 
WHERE USER = 'baudont';

SELECT * FROM mysql.default_roles 
WHERE USER = 'fleurquin';

SELECT * FROM mysql.default_roles 
WHERE USER = 'lalande';

SELECT 
    CONCAT(user, '@', 'localhost') AS compte, 
    CONCAT(Db, '.', Table_name) AS objet, 
    Table_priv
FROM mysql.tables_priv
WHERE Db = 'bd_iut';

SELECT 
    CONCAT(user, '@', host) AS compte, 
    CONCAT(Db, '.', Table_name) AS objet, 
    Column_name, 
    Column_priv
FROM mysql.columns_priv
WHERE Db = 'bd_iut';

/*
----------------------------
-- shell / root@localhost --
----------------------------

SHOW GRANTS FOR 'kamp'@'localhost'
+------------------------------------------------------------------------+
| Grants for kamp@localhost                                              |
+------------------------------------------------------------------------+
| GRANT USAGE ON *.* TO `kamp`@`localhost`                               |
| GRANT `bd_iut_ecriture`@`%`,`bd_iut_lecture`@`%` TO `kamp`@`localhost` |
+------------------------------------------------------------------------+


SHOW GRANTS FOR 'evenas'@'localhost' ;
+--------------------------------------------------------------------------------+
| Grants for evenas@localhost                                                    |
+--------------------------------------------------------------------------------+
| GRANT USAGE ON *.* TO `evenas`@`localhost`                                     |
| GRANT INSERT, UPDATE, DELETE ON `bd_iut`.`etudiant` TO `evenas`@`localhost`    |
| GRANT INSERT, UPDATE, DELETE ON `bd_iut`.`groupeinfo1` TO `evenas`@`localhost` |
| GRANT `bd_iut_lecture`@`%` TO `evenas`@`localhost`                             |
+--------------------------------------------------------------------------------+


SHOW GRANTS FOR 'baudont'@'localhost' ;
+--------------------------------------------------------------------------------------+
| Grants for baudont@localhost                                                         |
+--------------------------------------------------------------------------------------+
| GRANT USAGE ON *.* TO `baudont`@`localhost`                                          |
| GRANT INSERT, UPDATE, DELETE ON `bd_iut`.`vue_etud_app_ent` TO `baudont`@`localhost` |
| GRANT `bd_iut_lecture`@`%` TO `baudont`@`localhost`                                  |
+--------------------------------------------------------------------------------------+


SHOW GRANTS FOR 'fleurquin'@'localhost' ;
+------------------------------------------------------------------------------------------------------------+
| Grants for fleurquin@localhost                                                                             |
+------------------------------------------------------------------------------------------------------------+
| GRANT USAGE ON *.* TO `fleurquin`@`localhost`                                                              |
| GRANT SELECT (`poursuiteEtudes`), INSERT, UPDATE, DELETE ON `bd_iut`.`etudiant` TO `fleurquin`@`localhost` |
| GRANT `bd_iut_lecture`@`%` TO `fleurquin`@`localhost`                                                      |
+------------------------------------------------------------------------------------------------------------+


SHOW GRANTS FOR 'lalande'@'localhost' ;
+-------------------------------------------------------------------------------+
| Grants for lalande@localhost                                                  |
+-------------------------------------------------------------------------------+
| GRANT USAGE ON *.* TO `lalande`@`localhost`                                   |
| GRANT `bd_iut_creation`@`%`,`bd_iut_suppression`@`%` TO `lalande`@`localhost` |
+-------------------------------------------------------------------------------+


*/

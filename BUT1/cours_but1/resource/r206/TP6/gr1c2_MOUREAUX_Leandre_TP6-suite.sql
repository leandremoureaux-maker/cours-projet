USE bd_banque;

-- Q4
-- /ageClient
-- /agenceClient
-- 
																														
CREATE OR REPLACE VIEW vue_Comptes_Valides 
AS
SELECT DISTINCT numCompte, solde, typeCompte
FROM Compte
INNER JOIN Appartient a ON numCompte = unCompte;

SELECT *
FROM vue_Comptes_Valides;
/*
'1', '1500', 'COURANT'
*/

CREATE OR REPLACE VIEW vue_agence_avec_un_dir
AS
SELECT DISTINCT numAgence
FROM Agence, Agent
WHERE directeur = 1
AND sonAgence = numAgence;

SELECT *
FROM vue_agence_avec_un_dir;
/*
'1'
'3'
*/


CREATE OR REPLACE VIEW vue_Agents_Salaire_Correct 
AS
SELECT a_agent.*
FROM Agent a_agent
JOIN Agent a_dir ON a_agent.sonAgence = a_dir.sonAgence
WHERE a_dir.directeur = 1 
  AND a_agent.directeur = 0
  AND a_agent.salaire < a_dir.salaire;

SELECT *
FROM Vue_Agents_Salaire_Correct ;
/*
null 
*/


-- Q5
CREATE OR REPLACE VIEW vue_Age_Client
AS
SELECT numClient,nomClient,FLOOR(DATEDIFF(CURRENT_DATE,dateNaissanceClient)/365.25)
FROM Client;

SELECT *
FROM vue_Age_Client;
/*
'1', 'Nanou', '23'
'2', 'Bidule', '28'
'3', 'Bidule', '32'
*/

CREATE OR REPLACE VIEW vue_Agence_Client
AS
SELECT numClient, nomClient, numAgence 
FROM Agence, Agent, Client
WHERE sonAgent = numAgent
AND sonAgence = numAgence;

SELECT *
FROM vue_Agence_Client;
/*
'1', 'Nanou', '1'
'2', 'Bidule', '1'
'3', 'Bidule', '2'
*/



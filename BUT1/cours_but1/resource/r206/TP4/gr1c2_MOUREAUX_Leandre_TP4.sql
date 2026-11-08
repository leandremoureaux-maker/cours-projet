USE bd_r206;

-- Q1
-- afficher le nombre de pilotes
SELECT COUNT(*)
FROM Pilote;
/*
7
*/

-- afficher le nombre de pilotes travaillant pour une compagnie.
SELECT COUNT(compPil)
FROM Pilote;
/*
6
*/

-- afficher le nombre de compagnie employant (au moins) un pilote.
SELECT COUNT(DISTINCT compPil)
FROM Pilote;
/*
4
*/

-- afficher le plus grand nimbre d'hure de vol. 
SELECT MAX(nbHVol)
FROM Pilote;
/*
3000
*/

-- afficher le nombre d'heure de vol
SELECT AVG(nbHVol)
FROM Pilote;
/*
1457.1429
*/

-- afficher l'écrat-type du nombre d'heures de vol. 
SELECT STDDEV(nbHVol)
FROM PILOTE;
/*
1029.0177603036832
*/

-- afficher les pilotes ayant un nombre d'heures de vol supérieur à la moyenne.
SELECT nomPilote
FROM Pilote
WHERE nbHVol > ( SELECT AVG(nbHVol)
				 FROM Pilote
			   )
;
/*
Ridard
Fleurquin
Kamp
*/

-- pour afficher la requête précédentes avec les heures de vol
SELECT nomPilote, nbHVol
FROM Pilote
WHERE nbHVol > ( SELECT AVG(nbHVol)
				 FROM Pilote
			   )
;
/*
Ridard	1500
Fleurquin	3000
Kamp	3000
*/

-- pour chaque compagnie, afficher le nombre d'avions.
SELECT compAv, COUNT(*)
FROM Avion
GROUP BY compAv;
/*
1	3
2	1
3	1
4	2
5	2
*/

-- pour chaque compagnie, afficher le nombre de types d'avion.
SELECT compAv, COUNT(DISTINCT leTypeAvion)
FROM Avion
GROUP BY compAv;
/*
1	3
2	1
3	1
4	2
5	1
*/

-- Pour chaque compagnie désignée par son nom (et triée dans l'ordre alphabétique afficher le nombre de types d'avion
SELECT nomComp, COUNT(DISTINCT leTypeAvion)
FROM Compagnie, Avion
WHERE idComp = compAv
GROUP BY nomComp
ORDER BY nomComp;
/*
Air France	3
American Airlines	2
Corsair Internat	1
EasyJet	1
Ryanair	1
*/

-- pour chaque pilote, afficher le nombre de qualifications (éventuellement 0)
SELECT idPilote, COUNT(unTypeAvion)
FROM Pilote
	LEFT JOIN Qualification ON idPilote = unPilote
GROUP BY idPilote;
/*
1	2
2	2
3	1
4	3
5	2
6	0
7	2
*/

-- pour chaque compagnie, afficher le nombre de pilotes (éventuellements 0)
SELECT idComp, COUNT(idPilote)
FROM Compagnie
	LEFT JOIN Pilote ON idComp = compPil
GROUP BY idComp;
/*
1	2
2	0
3	1
4	2
5	1
*/

-- afficher le plus grand nombres de pilotes dans une compagnie. 
SELECT MAX(nbPilotes)
FROM (SELECT compPil, COUNT(idPilote) AS nbPilotes
	  FROM Pilote
      GROUP BY compPil
	 ) AS subquery
;
/*
2
*/

-- afficher les compagnies ayant 2 pilotes
SELECT compPil, COUNT(idPilote) AS nbPilotes
FROM Pilote
GROUP BY compPil
HAVING COUNT(compPil) = 2;
/*
1	2
4	2
*/

-- afficher les compagnies ayant le plus grand nombre de pilotes.
SELECT compPil
FROM Pilote
GROUP BY compPil
HAVING COUNT(idPilote) = (SELECT MAX(nombre)
						  FROM (SELECT COUNT(idPilote) AS nombre
								FROM Pilote
								GROUP BY compPil
								) AS subquery
								
						 )
;
/*
1
4
*/

-- Q2
SELECT COUNT(idEtud)
FROM Etudiant
WHERE depLycee IN (56,22,35,29);
/*
81
*/

-- Q3
SELECT COUNT(idEtud)
FROM Etudiant
WHERE poursuiteEtudes IS NOT NULL;
/*
74
*/

-- Q4
SELECT DISTINCT COUNT(tuteurApp)
FROM Apprenti;
/*
24
*/

-- Q5
SELECT COUNT(etudApp)
FROM Apprenti, Entreprise
WHERE idEntreprise = EntrepriseApp
AND tuteurApp = "PB"
AND depEntreprise = 56;
/*
4
*/

-- Q6
SELECT (COUNT(parcoursInfo2) / COUNT(leGroupeInfo1)) AS proportionEtudInfo2
FROM Etudiant;
/*
0.7664
*/

-- Q7
SELECT (COUNT(DISTINCT tuteurApp) / COUNT(DISTINCT idEns)) AS propEnsQuiSuiEtud
FROM Apprenti, Enseignant;
/*
0.3333
*/

-- Q8
SELECT nomEns, (COUNT(etudApp)) AS nbAppParEns
FROM Enseignant, Apprenti
WHERE tuteurApp = idEns
GROUP BY nomEns
ORDER BY nomEns ASC;
/*
Baudont	6
Fleurquin	2
Kamp	2
Lefevre	2
Mannevy	7
Tonin	2
Tuffigo	3
*/

-- Q9
SELECT nomEns, (COUNT(etudApp)) AS nbAppParEns
FROM Enseignant
LEFT JOIN apprenti ON tuteurApp = idEns
GROUP BY nomEns
ORDER BY nomEns ASC;
/*
Baudont	6
Borne	0
Fleurquin	2
Godin	0
Joucla	0
Kamp	2
Kerbellec	0
Le Lain	0
Le Sommer	0
Lefevre	2
Lemaitre	0
Lesueur	0
Mannevy	7
Merciol	0
Naert	0
Pham	0
Raut	0
Roirand	0
Tonin	2
Tuffigo	3
Volin	0
*/

-- Q10
SELECT MAX(nbApp)
FROM (SELECT COUNT(EtudApp) AS nbApp
	  FROM Enseignant, Apprenti
      WHERE tuteurApp = idEns
	  GROUP BY nomEns
	  )AS subQuery
;
/*
7
*/

-- Q11
SELECT nomEns
FROM Enseignant, Apprenti
WHERE tuteurApp = idEns
GROUP BY idEns
HAVING COUNT(EtudApp) = (SELECT MAX(nbEtud)
						 FROM (SELECT COUNT(EtudApp) AS nbEtud
							   FROM Apprenti
                               GROUP BY tuteurApp
							  )AS subquery
						)
;
/*
Mannevy
*/

-- Q12

/*
3.4286
*/

-- Q13
SELECT nomEns
FROM Enseignant, Apprenti
WHERE tuteurApp = idEns
GROUP BY idEns
HAVING COUNT(EtudApp) > (SELECT (COUNT(EtudApp) / COUNT(DISTINCT tuteurApp)) AS moyAppParTuteur
						 FROM Apprenti
						)
;
/*
Mannevy
Baudont
*/

-- Q14
SELECT depLycee , COUNT(nomLycee) AS nb
FROM Etudiant
WHERE leGroupeInfo1 IS NOT NULL
AND depLycee IS NOT NULL
GROUP BY depLycee
ORDER BY nb DESC;
/*
16 tuples
*/

-- Q15
SELECT depLycee, COUNT(*) AS nbRecrutes
FROM Etudiant
WHERE depLycee IN (22, 29, 35, 56)
GROUP BY depLycee
HAVING nbRecrutes = (SELECT MIN(recuteParDep)
					 FROM (SELECT COUNT(*) AS recuteParDep
						  FROM Etudiant
						  WHERE depLycee IN (22, 29, 35, 56)
						  GROUP BY depLycee
						 ) AS subQuerry
				   )
;
/*
22	3
*/

-- Q16
SELECT poursuiteEtudes, COUNT(poursuiteEtudes) AS nbPoursuite
FROM Etudiant
GROUP BY poursuiteEtudes
HAVING nbPoursuite >= 5;
/*
ENSIBS cyberdéfense	11
Licence info Vannes	10
Travail	5
Licence Pro Vannes Delice	5
*/

-- Q17
SELECT poursuiteEtudes, COUNT(etudApp) AS nbPoursuite
FROM Etudiant
INNER JOIN Apprenti ON idEtud = etudApp
WHERE poursuiteEtudes IS NOT NULL
GROUP BY poursuiteEtudes
HAVING nbPoursuite = ( SELECT MAX(nbApprenti)
                       FROM ( SELECT COUNT(etudApp) AS nbApprenti
                              FROM Etudiant
                              INNER JOIN Apprenti ON idEtud = etudApp
                              WHERE poursuiteEtudes IS NOT NULL
                              GROUP BY poursuiteEtudes
                            ) AS subQuerry
                     )
;
/*
ENSIBS cyberdéfense	7
*/

-- Q18
SELECT poursuiteEtudes , COUNT(*) AS nbPoursuite
FROM Etudiant
WHERE parcoursInfo2 = "DA"
AND poursuiteEtudes IS NOT NULL
GROUP BY poursuiteEtudes
ORDER BY nbPoursuite DESC
LIMIT 3;
/*
Licence info Vannes	5
Licence Pro Vannes Delice	5
Travail	3
*/


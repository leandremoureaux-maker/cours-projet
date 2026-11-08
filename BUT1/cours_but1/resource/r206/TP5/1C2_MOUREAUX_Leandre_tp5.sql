USE bd_r206;

-- appel fonction

SELECT nomPilote
FROM Pilote
WHERE NOT EXISTS(SELECT idTypeAvion
				 FROM TypeAvion
				 EXCEPT
				 SELECT unTypeAvion
				 FROM Qualification
				 WHERE unPilote = idPilote
);
/*
Fleurquin
*/


SELECT nomPilote
FROM Pilote
WHERE NOT EXISTS(SELECT leTypeAvion
		 FROM Avion
		 WHERE compAv = compPil
		 EXCEPT
		 SELECT unTypeAvion
		 FROM Qualification
		 WHERE unPilote = idPilote
		)
AND compPil IS NOT NULL;
/*
Naert
Godin
Fleurquin
Kamp
*/

SELECT nomPilote
FROM Pilote
WHERE NOT EXISTS(SELECT leTypeAvion
		 FROM Avion
		 WHERE compAv = compPil
		 EXCEPT
		 SELECT unTypeAvion
		 FROM Qualification
		 WHERE unPilote = idPilote
		)
AND NOT EXISTS (SELECT unTypeAvion
		FROM Qualification
		WHERE unPilote = idPilote
		EXCEPT
		SELECT  leTypeAvion
		FROM Avion
		WHERE compAv = compPil
		)
AND compPil IS NOT NULL;

/*
Godin
Fleurquin
Kamp
*/


-- Q2
-- Les noms des pilotes ayant travaill´e pour toutes les compagnies
SELECT nomPilote
FROM Pilote
WHERE NOT EXISTS (SELECT idComp
				  FROM Compagnie
                  EXCEPT
                  SELECT laComp
				  FROM ATravaillePour
                  WHERE lePilote = idPilote
                  );
/*
Fleurquin
*/


-- Q3
-- les noms des pilotes ayant travaill´e pour toutes les compagnies low cost.
SELECT nomPilote
FROM Pilote
WHERE NOT EXISTS (SELECT idComp
				  FROM Compagnie
                  WHERE estLowCost = 1
                  EXCEPT
                  SELECT laComp
				  FROM ATravaillePour
                  WHERE lePilote = idPilote
                  );
/*
'Ridard'
'Naert'
'Fleurquin'
*/


-- Q4
-- Les noms des pilotes ayant travaill´e pour exactement toutes les compagnies low cost
SELECT nomPilote
FROM Pilote
WHERE NOT EXISTS (SELECT idComp
				  FROM Compagnie
                  WHERE estLowCost = 1
                  EXCEPT
                  SELECT laComp
				  FROM ATravaillePour
                  WHERE lePilote = idPilote
                  )
AND NOT EXISTS (SELECT laComp
				  FROM ATravaillePour
                  WHERE lePilote = idPilote
                  EXCEPT
                  SELECT idComp
				  FROM Compagnie
                  WHERE estLowCost = 1
                  );
/*
'Naert'
*/

-- Q5
-- les noms des compagnies poss´edant tous les types d’Airbus.
SELECT nomComp
FROM Compagnie
WHERE NOT EXISTS (SELECT idTypeAvion
				  FROM TypeAvion
                  WHERE idTypeAvion LIKE 'A%'
                  EXCEPT
                  SELECT leTypeAvion
				  FROM Avion
                  WHERE compAv = idCOmp
                  );
/*
'Air France'
*/

-- Q6
-- les noms des compagnies poss´edant exactement tous les types d’Airbus.
SELECT nomComp
FROM Compagnie
WHERE NOT EXISTS (SELECT idTypeAvion
				  FROM TypeAvion
                  WHERE idTypeAvion LIKE 'A%'
                  EXCEPT
                  SELECT leTypeAvion
				  FROM Avion
                  WHERE compAv = idCOmp
                  )
AND NOT EXISTS (SELECT leTypeAvion
				  FROM Avion
                  WHERE compAv = idCOmp
                  EXCEPT
                  SELECT idTypeAvion
				  FROM TypeAvion
                  WHERE idTypeAvion LIKE 'A%'
                  );
/*
no data found
*/

-- Q7
-- Afficher le nombre de compagnies low cost (de deux mani`eres diff´erentes).
SELECT SUM(estLowCost)
FROM Compagnie;
/*
2
*/

SELECT COUNT(estLowCost)
FROM Compagnie
WHERE estLowCost NOT LIKE 0;
/*
2
*/

-- Q8
-- Afficher le nombre d’avions appartenant `a Air France.
SELECT COUNT(idAvion)
FROM Avion, Compagnie
WHERE CompAv = idComp
AND nomComp = 'Air France';
/*
3
*/

-- Q9
-- Afficher le nombre de type d’avions appartenant à Ryanair.
SELECT COUNT(leTypeAvion)
FROM Avion, Compagnie
WHERE CompAv = idComp
AND nomComp = 'Ryanair';
/*
2
*/

-- Q10
-- Afficher le nombre total de passagers que peut transporter Air France.
SELECT SUM(nbPassagers)
FROM TypeAvion, Avion, Compagnie
WHERE leTypeAvion = idTypeAvion
AND CompAv = idComp
AND nomComp = 'Air France';
/*
777
*/

-- Q11
-- Afficher le type d’avion ayant la capacit´e maximale.
SELECT idTypeAvion
FROM TypeAvion
WHERE nbPassagers = (SELECT MAX(nbPassagers)
					 FROM TypeAvion
					);
/*
'A350'
*/

-- Q12
-- Afficher les compagnies (nom) ayant le type d’avion de capacit´e maximale.
SELECT nomComp 
FROM TypeAvion,Avion,Compagnie
WHERE nbPassagers = (SELECT MAX(nbPassagers)
					 FROM TypeAvion
					)
AND leTypeAvion = idTypeAvion
AND CompAv = idComp;
/*
'Air France'
'American Airlines'
*/

-- Q13
-- Afficher le(s) pilote(s) ayant au moins deux qualifications
SELECT DISTINCT unPilote
FROM Qualification
GROUP BY unPilote
HAVING COUNT(*) >= 2;
/*
1
2
4
5
7
*/

-- Q14
-- Afficher le(s) pilote(s) ayant le plus grand nombre de qualifications.
SELECT unPilote
FROM Qualification
GROUP BY unPilote
HAVING COUNT(*) = (SELECT MAX(nb)
				   FROM (SELECT COUNT(*) AS nb
						 FROM Qualification 
                         GROUP BY unPilote
						 ) AS subquery
				   );
/*
4
*/

-- Q15
-- Afficher le(s) pilote(s) ayant le plus petit nombre de qualifications, ´eventuellement 0.
SELECT idPilote
FROM Pilote
LEFT JOIN Qualification ON idPilote = unPilote 
GROUP BY unPilote
HAVING COUNT(unTypeAvion) = (SELECT MIN(nb)
				   FROM (SELECT COUNT(unTypeAvion) AS nb
						 FROM Pilote 
                         LEFT JOIN Qualification ON idPilote = unPilote 
                         GROUP BY unPilote
						 ) AS subquery
				   );
/*
6
*/

-- Q16
-- Pour chaque compagnie d´esign´ee par son nom (tri´ee dans l’ordre alphab´etique), afficher le nombre d’heures de vol moyen des pilotes.
SELECT nomComp , AVG(nbhVol)
FROM Compagnie
JOIN Pilote ON idComp = compPil
GROUP BY idComp, nomComp
ORDER BY nomComp ASC;
/*
'Air France', '2250.0000'
'American Airlines', '1950.0000'
'EasyJet', '450.0000'
'Ryanair', '450.0000'
*/

-- Q17
-- Afficher la compagnie ayant le plus grand nombre de places.
SELECT nomComp
FROM Compagnie
JOIN Avion ON idComp = compAv
JOIN TypeAvion ON leTypeAvion = idTypeAvion
GROUP BY idComp, nomComp
HAVING SUM(nbPassagers) =(SELECT MAX(totalPlace)
						  FROM (SELECT SUM(nbPassagers) AS totalPlace
								FROM Avion
                                JOIN TypeAvion ON leTypeAvion = idTypeAvion
                                GROUP BY compAv
                                ) AS subquery
						  );
/*
'Air France'
*/

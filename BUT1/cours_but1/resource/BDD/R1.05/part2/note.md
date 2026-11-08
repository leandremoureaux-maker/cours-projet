Q1: 

Maison(
	code(1),
	type,
	adresse,
	prix
)

personne(
	id(1),
	nom,
	prenom,
	âge,
	ètrangère2 = @maison.code (NN)(UQ)
)


b) 

personne(
	nom(1),
	adresse,
	âge
)

chat(
	idChat(1),
	nom,
	couleur,
	propriétaire = @personne.nom(NN)
)

c)
personne (
	nom(1),
	prenom,
	dateNaissance
)

dimplôme (
	intitulé(1),
	niveau
)

Obtention(
	[nomP =  @personne.nom,
	didplôme = @diplôme.intitulé](1)
)

personne(
	nom(1),
	âge,
	poste,
	salaire,
	responsable = @personne.nom
)

q2)

Enseignant (
	nomEns(1),
	prenomEns,
	adresse,
	statut
)

Cycle(
	num(1),
	leResponsable = @Enseignant.nomEns(UQ)(NN)	
)

cours(
	nomCours(1),
	volumeett,
	Enseignant = @Enseignant.nomEns(NN),
	cycle = @cycle.num(NN)
)

CRequiest (
	[1= @cours.nomCours,
	c2 = @Cours.nomCours](1)
)

contraintes textuelles: 
-un enseignant doit assurer au moins un cours
-Il y a minimum 3 cours dans un cycle




TD-TP2)

Q1)

crée dans l'odre :
1) vEnseignant(nomEns(1), prenomEns, adresse, statut) 
2) Cycle(num(1), enseignantResponsable = @Enseignant.nomEns(UQ)(NN) ) 
3) Cours(nomCours(1), volumeH, lEnseignant=@Enseignant.nomEns(NN), leCycle=@Cycle.num(NN) ) 
4) Requiert([cours=@Cours.nomCours, coursRequis=@Cours.nomCours](1) )

détruire dans l'ordre invese:

Q2)
CREATE TABLE Enseignant (
	nomEns VARCHAR2(50)
		CONSTRAINT pk_Enseignant PRIMARY KEY,
		prenomEns VARCHAR2(50),
		adresse VARCHAR2(50),
		statut VARCHAR2(50)
);

CREATE TABLE Cycle(
	num NUMBER
	CONSTRAINT pk_Cycle PRIMARY KEY,
	enseignant_Responsable VARCHAR2(50)
		CONSTRANT fk_Cycle_Enseignant REFERENCES Enseignant (nomEns)
		CONSTRAINT nn_enseignant_Responsable NOT NULL
		CONSTRAINT uq_enseignant_rESPONSABLE UNIQUE
);

CREATE TABLE Cours(
	nomCours VARCHAR2(40)
		CONSTRAINT pk_Cours PRIMARY KEY,
	volumeH NUMBER,
	lEnseignant VARCHAR2(50)
		CONSTRAINT fk_Cours_Enseignant REFERENCES enseignant(nomEns)
		CONSTRAINT nn_lEnseignant NOT NULL,
	leCycle NUMBER
	CONSTRAINT fk_cours_Cycle
		REFFERENCES Cycle(num)
	CONSTRAIN nn_leCycle NOT NULL
);

CREATE TABLE Requiet (
	cours VARCHAR2(50)
		CONSTRAINT fk_Requiert_cours REFERENCES cours(nomCours),
	coursRequis VARCHAR(50)
		CONSTRAINT fk_Requiert_cours REFERENCES cours(nomCours),
	CONSTRAINT pk_Requiet
		PRIMARY KEY (cours,Requis)
);


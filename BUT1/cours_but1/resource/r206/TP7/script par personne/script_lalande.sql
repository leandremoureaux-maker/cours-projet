USE bd_iut;

-- création de table

DROP TABLE IF EXISTS EnseignantR206;

CREATE TABLE EnseignantR206(
    idEnsR206 VARCHAR(5),
    ResponsableRessource INTEGER,
    heureDeCoursRessources INTEGER,
    CONSTRAINT pk_EnseignantR206 PRIMARY KEY (idEnsR206)
    -- CONSTRAINT fk_EnseignantR206_Enseignant FOREIGN KEY(idEnsR206) REFERENCES Enseignant(idEns)
);
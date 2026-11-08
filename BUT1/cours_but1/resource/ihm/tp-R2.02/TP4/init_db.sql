DROP DATABASE IF EXISTS ihm_demo;
CREATE DATABASE IF NOT EXISTS ihm_demo;
USE ihm_demo;

DROP TABLE IF EXISTS User;
CREATE TABLE IF NOT EXISTS User (
    email VARCHAR(50),
    motDePasse VARCHAR(50) NOT NULL,
    CONSTRAINT pk_Utilisateur PRIMARY KEY (email),
    -- Contrainte de CHEK
    CONSTRAINT ck_email CHECK (email LIKE '%_@%_.%_')
);

INSERT INTO User VALUES ('test@ubs.fr', '1234');

DROP TABLE IF EXISTS Student;
CREATE TABLE Student (
	ID INT AUTO_INCREMENT,
    lastname VARCHAR(50),
    firstname VARCHAR(50),
    CONSTRAINT pk_Etudiant PRIMARY KEY (ID)
);

DROP TABLE IF EXISTS Evaluation;
CREATE TABLE Evaluation (
    ID INT AUTO_INCREMENT,
    score DECIMAL(4,2),
    coeff INT,
    student INT,
    CONSTRAINT pk_Evaluation PRIMARY KEY (ID),
    -- Contraintes FOREIGN KEY
    CONSTRAINT fk_EvaluationStudent FOREIGN KEY (student)
        REFERENCES Student (ID)
);

-- Students
INSERT INTO Student (lastname, firstname) VALUES
('Dupont', 'Jean'),
('Martin', 'Claire'),
('Bernard', 'Lucas'),
('Petit', 'Emma');

-- Evaluations
INSERT INTO Evaluation (score, coeff, student) VALUES 
(15.50, 2, 1), -- Jean Dupont
(12.00, 1, 1),
(18.25, 3, 2), -- Claire Martin
(14.75, 2, 2),
(09.50, 1, 3), -- Lucas Bernard
(11.00, 2, 3),
(16.00, 2, 4), -- Emma Petit
(19.50, 4, 4);

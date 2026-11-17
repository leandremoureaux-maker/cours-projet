-- Base app_db des exemples du chapitre 1 (diapos « Exécuter des requêtes en ligne de commande sur PSQL »).
-- Avec Docker, ce script est exécuté automatiquement au premier démarrage du conteneur
-- s'il est monté dans /docker-entrypoint-initdb.d/ (voir README.md).

CREATE TABLE users(
    user_id serial NOT NULL PRIMARY KEY,
    first_name varchar(30) NOT NULL,
    last_name varchar(30) NOT NULL,
    email varchar(80) NOT NULL,
    phone_number varchar(20) NOT NULL,
    password varchar(100) NOT NULL
);

-- Extension pgcrypto : hachage du mot de passe (algorithme Blowfish, avec un sel)
CREATE EXTENSION pgcrypto;

INSERT INTO users(first_name, last_name, email, phone_number, password)
VALUES ('Harry', 'Potter', 'harry.potter@gmail.com', '+44 123456789', crypt('1234', gen_salt('bf', 8)));

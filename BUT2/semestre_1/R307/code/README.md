# Exemples JDBC du chapitre 1

Projet Maven qui reprend les exemples des diapos du chapitre 1 et de ses annexes.

```
pom.xml                          dépendance PostgreSQL + plugin Shade (JAR exécutable)
Dockerfile                       image Docker de l'application
db/init.sql                      table users et un premier utilisateur
db/clob_blob.sql                 colonnes cv (CLOB) et photo (BLOB)
photo.png                        image utilisée par BlobExemple
src/main/java/fr/iut/vannes/info/
  Connexion.java                 ouverture de la connexion (URL, utilisateur, mot de passe)
  UserManager.java               SELECT et UPDATE avec PreparedStatement (main du JAR)
  ClobExemple.java               écrire et lire un texte long (CLOB)
  BlobExemple.java               écrire et lire une image (BLOB)
  RowSetExemple.java             CachedRowSet
  ApplicationLegataire.java      ancien code avec Class.forName
src/main/resources/cv.html       CV utilisé par ClobExemple
```

Prérequis : Docker, Java 17 ou plus, Maven.

## 1. Démarrer PostgreSQL

Depuis ce dossier, le script `db/init.sql` crée la base au premier démarrage :

```
docker run --name postgres-db --rm -p 127.0.0.1:5432:5432 \
  -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=app_db \
  -v ./db/init.sql:/docker-entrypoint-initdb.d/init.sql -d postgres
```

Vérifier avec `docker ps`, puis ouvrir un shell `psql` :

```
docker exec -it postgres-db psql -U postgres -d app_db
```

Dans `psql` : `\d` liste les tables, `\d users` affiche le schéma, `SELECT * FROM users;`, `\q` pour quitter.

Pour garder les données après l'arrêt du conteneur, ajouter un volume :
`docker volume create app_vol`, puis l'option `-v app_vol:/var/lib/postgresql` au `docker run`.

Pour arrêter le serveur : `docker stop postgres-db` (avec `--rm`, le conteneur est alors supprimé).

## 2. Compiler et lancer les exemples

```
mvn package
java -jar target/jdbc-exemple.jar
```

Les autres exemples se lancent en nommant leur classe :

```
java -cp target/jdbc-exemple.jar fr.iut.vannes.info.RowSetExemple
java -cp target/jdbc-exemple.jar fr.iut.vannes.info.ApplicationLegataire
```

Pour les CLOB et BLOB, ajouter d'abord les colonnes `cv` et `photo` :

```
docker exec -i postgres-db psql -U postgres -d app_db < db/clob_blob.sql
java -cp target/jdbc-exemple.jar fr.iut.vannes.info.ClobExemple
java -cp target/jdbc-exemple.jar fr.iut.vannes.info.BlobExemple
```

`BlobExemple` enregistre `photo.png`, la relit depuis la base et l'écrit dans `photo_lue.png`.

Dans IntelliJ, ouvrir ce dossier comme projet Maven et lancer le `main` de chaque classe.

## 3. Conteneuriser l'application

```
docker build -t example_jdbc .
docker run --rm example_jdbc
```

Cette exécution échoue : le conteneur de l'application ne voit pas le serveur PostgreSQL,
car `localhost` désigne le conteneur lui-même.

On relie les deux conteneurs par un réseau Docker, et on donne à l'application l'adresse
du serveur par son nom de conteneur, dans la variable d'environnement `DB_URL` :

```
docker stop postgres-db
docker network create app_net
docker run --name postgres-db --rm --network app_net \
  -e POSTGRES_USER=postgres -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=app_db \
  -v ./db/init.sql:/docker-entrypoint-initdb.d/init.sql -d postgres
docker run --rm --network app_net \
  -e DB_URL=jdbc:postgresql://postgres-db:5432/app_db example_jdbc
```

Sur le réseau `app_net`, l'option `-p` n'est plus utile : l'application joint directement
le port 5432 du conteneur `postgres-db`.

## Paramètres de connexion

`Connexion.java` lit trois variables d'environnement, avec des valeurs par défaut :

| Variable | Valeur par défaut |
|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/app_db` |
| `DB_USER` | `postgres` |
| `DB_PASSWORD` | `postgres` |

Ces identifiants ne servent qu'à ces exemples en local. Dans un vrai projet, on ne met jamais
de mot de passe dans le code (voir le chapitre 2 et le fichier `.env`).

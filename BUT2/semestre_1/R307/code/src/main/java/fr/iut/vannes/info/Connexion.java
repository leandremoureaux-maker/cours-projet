package fr.iut.vannes.info;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Ouvre une connexion à la base app_db.
 *
 * Les paramètres sont lus dans des variables d'environnement, avec des valeurs par défaut
 * pour un serveur PostgreSQL lancé sur la machine (voir commandes.sh) :
 *   DB_URL      (défaut : jdbc:postgresql://localhost:5432/app_db)
 *   DB_USER     (défaut : postgres)
 *   DB_PASSWORD (défaut : postgres)
 *
 * Dans un conteneur Docker relié au serveur par un réseau, on remplace localhost
 * par le nom du conteneur PostgreSQL :
 *   docker run --network app_net -e DB_URL=jdbc:postgresql://postgres-db:5432/app_db example_jdbc
 */
public final class Connexion {

    public static final String URL = env("DB_URL", "jdbc:postgresql://localhost:5432/app_db");
    public static final String USER = env("DB_USER", "postgres");
    public static final String PASSWORD = env("DB_PASSWORD", "postgres");

    private Connexion() {
    }

    public static Connection ouvrir() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String env(String nom, String defaut) {
        String valeur = System.getenv(nom);
        return (valeur == null || valeur.isBlank()) ? defaut : valeur;
    }
}

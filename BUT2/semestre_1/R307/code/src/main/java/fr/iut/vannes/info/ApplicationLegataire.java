package fr.iut.vannes.info;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Exemple de la diapo « Applications légataires » : code écrit avant Java 6.
 * Class.forName charge la classe du pilote, qui s'enregistre alors auprès du DriverManager.
 * Depuis Java 6, cette ligne est inutile : le pilote est trouvé automatiquement grâce au
 * fichier META-INF/services/java.sql.Driver contenu dans son JAR.
 * Lancement : java -cp target/jdbc-exemple.jar fr.iut.vannes.info.ApplicationLegataire
 */
public class ApplicationLegataire {

    public static void main(String... args) throws Exception {
        Class.forName("org.postgresql.Driver"); // inutile aujourd'hui, mais sans effet néfaste
        try (Connection connection = DriverManager.getConnection(
                Connexion.URL, Connexion.USER, Connexion.PASSWORD)) {
            System.out.println("Connecté à " + connection.getMetaData().getDatabaseProductName()
                + " " + connection.getMetaData().getDatabaseProductVersion());
        }
    }
}

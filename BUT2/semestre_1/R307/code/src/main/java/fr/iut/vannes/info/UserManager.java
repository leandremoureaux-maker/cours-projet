package fr.iut.vannes.info;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Exemples des diapos « Exemple plus complet » et « Mise à jour des données ».
 * Lancement : java -jar target/jdbc-exemple.jar
 */
public class UserManager {

    /** Affiche l'email de l'utilisateur 1 ; renvoie true si la connexion est valide. */
    public boolean printUser() throws SQLException {
        boolean isValid = false;
        try (Connection connection = Connexion.ouvrir()) {
            isValid = connection.isValid(2);
            try (PreparedStatement statement =
                     connection.prepareStatement("SELECT * FROM users WHERE user_id=?;")) {
                statement.setInt(1, 1);
                try (ResultSet resultSet = statement.executeQuery()) {
                    while (resultSet.next()) {
                        System.out.println(resultSet.getString("email"));
                    }
                }
            }
        }
        return isValid;
    }

    /** Change l'email d'un utilisateur ; renvoie le nombre de lignes modifiées. */
    public int updateEmail(int userId, String email) throws SQLException {
        try (Connection connection = Connexion.ouvrir()) {
            String query = "UPDATE users SET email=? WHERE user_id=?;";
            try (PreparedStatement statement = connection.prepareStatement(query)) {
                statement.setString(1, email);
                statement.setInt(2, userId);
                return statement.executeUpdate(); // nombre de lignes mises à jour
            }
        }
    }

    public static void main(String... args) throws Exception {
        UserManager manager = new UserManager();
        System.out.println("Connexion à " + Connexion.URL);
        System.out.println("Connexion valide : " + manager.printUser());
        int n = manager.updateEmail(1, "harry.potter@univ-ubs.fr");
        System.out.println(n + " ligne(s) mise(s) à jour");
        manager.printUser();
    }
}

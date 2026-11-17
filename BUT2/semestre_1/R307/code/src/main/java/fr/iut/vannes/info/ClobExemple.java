package fr.iut.vannes.info;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Exemple des diapos « Écrire un CLOB dans une BdD » et « Exemple précédent ».
 * Prérequis (dans psql) : ALTER TABLE users ADD COLUMN cv text;   (voir db/clob_blob.sql)
 * Lancement : java -cp target/jdbc-exemple.jar fr.iut.vannes.info.ClobExemple
 */
public class ClobExemple {

    public static void main(String... args) throws Exception {
        try (Connection connection = Connexion.ouvrir()) {

            // Écriture : le texte de cv.html (dans src/main/resources) est envoyé comme un flux
            String query = "UPDATE users SET cv=? WHERE user_id=?;";
            try (PreparedStatement statement = connection.prepareStatement(query);
                 InputStreamReader inputStreamReader = new InputStreamReader(
                     ClobExemple.class.getClassLoader().getResourceAsStream("cv.html"),
                     StandardCharsets.UTF_8)) {
                statement.setCharacterStream(1, inputStreamReader);
                statement.setInt(2, 1);
                System.out.println(statement.executeUpdate() + " CV enregistré");
            }

            // Lecture : getCharacterStream() renvoie le texte comme un flux
            try (PreparedStatement statement =
                     connection.prepareStatement("SELECT cv FROM users WHERE user_id=?;")) {
                statement.setInt(1, 1);
                try (ResultSet resultSet = statement.executeQuery()) {
                    while (resultSet.next()) {
                        try (Reader reader = resultSet.getCharacterStream("cv");
                             BufferedReader lignes = new BufferedReader(reader)) {
                            lignes.lines().forEach(System.out::println);
                        }
                    }
                }
            }
        }
    }
}

package fr.iut.vannes.info;

import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Exemple de la diapo « Lire et écrire des BLOB » : la photo d'un utilisateur.
 * Prérequis (dans psql) : ALTER TABLE users ADD COLUMN photo bytea;   (voir db/clob_blob.sql)
 * Lancement : java -cp target/jdbc-exemple.jar fr.iut.vannes.info.BlobExemple [fichier image]
 *   (sans argument : photo.png du dossier courant ; la copie relue est écrite dans photo_lue.png)
 */
public class BlobExemple {

    public static void main(String... args) throws Exception {
        Path photo = Path.of(args.length > 0 ? args[0] : "photo.png");
        Path copie = Path.of("photo_lue.png");

        try (Connection connection = Connexion.ouvrir()) {

            // Écriture : FileInputStream + setBinaryStream (au lieu de InputStreamReader + setCharacterStream)
            try (PreparedStatement statement =
                     connection.prepareStatement("UPDATE users SET photo=? WHERE user_id=?;");
                 FileInputStream fichier = new FileInputStream(photo.toFile())) {
                statement.setBinaryStream(1, fichier);
                statement.setInt(2, 1);
                System.out.println(statement.executeUpdate() + " photo enregistrée ("
                    + Files.size(photo) + " octets)");
            }

            // Lecture : getBinaryStream (au lieu de getCharacterStream)
            try (PreparedStatement statement =
                     connection.prepareStatement("SELECT photo FROM users WHERE user_id=?;")) {
                statement.setInt(1, 1);
                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        try (InputStream flux = resultSet.getBinaryStream("photo")) {
                            Files.copy(flux, copie, StandardCopyOption.REPLACE_EXISTING);
                        }
                        System.out.println("Photo relue dans " + copie + " (" + Files.size(copie) + " octets)");
                    }
                }
            }
        }
    }
}

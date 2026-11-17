package fr.iut.vannes.info;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

/**
 * Exemple de la diapo « Les objets RowSet -suite- ».
 * Un CachedRowSet ouvre la connexion, copie le résultat en mémoire, puis ferme la connexion :
 * on parcourt ensuite les lignes sans connexion ouverte.
 * Lancement : java -cp target/jdbc-exemple.jar fr.iut.vannes.info.RowSetExemple
 */
public class RowSetExemple {

    public static void main(String... args) throws Exception {
        String query = "SELECT * FROM users;";
        RowSetFactory factory = RowSetProvider.newFactory();
        try (CachedRowSet rowSet = factory.createCachedRowSet()) {
            rowSet.setUrl(Connexion.URL);
            rowSet.setUsername(Connexion.USER);
            rowSet.setPassword(Connexion.PASSWORD);
            rowSet.setCommand(query);
            rowSet.execute(); // connexion, requête, copie en mémoire, déconnexion

            while (rowSet.next()) { // méthodes héritées de ResultSet
                System.out.println(rowSet.getInt("user_id") + " " + rowSet.getString("first_name")
                    + " " + rowSet.getString("last_name") + " " + rowSet.getString("email"));
            }
        }
    }
}

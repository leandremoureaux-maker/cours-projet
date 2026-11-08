package application;
//import java.util.ArrayList;

import notification.Server;
//import utilitaire.RFile;
/**
* Cette classe ne contient qu’un main démonstrateur du bon fonctionnement
* du service d’alerte.
*/
public class TestServer{
    public static void main(String[] args) {
        Server serveur = new Server();
        // Inscription
        serveur.adherer("Alice", "SMS", "0633343536");
        serveur.adherer("Bob", "MAIL","bob@orange.fr");
        // Envoi d'une alerte
        serveur.alerter("Bonjour, voici une alerte importante!");
        // Désinscription de Bob
        serveur.retirer("Bob");
        // Ajout d'un nouveau client
        serveur.adherer("Charlie", "MAIL", "charlie@orange.fr");
        // Envoi d'une autre alerte
        serveur.alerter("Deuxieme alerte!");
        // Affichage des inscrits
        String[] inscrits = serveur.getListeInscrits();
        System.out.println("Liste des inscrits : Nom Adresse (mode)");
        for(String ins : inscrits){
            System.out.println(ins);
        }


        // Nouveau Serveur d'alerte : partie bonus : 
        /*Server serveurFromFile = new Server();
        ArrayList<String> annuaire = RFile.readFile("../data/Annuaire.txt");
        serveurFromFile.abonnesFromList(annuaire);
        serveurFromFile.alerter("Alerte Generale !");
        */

    }
}
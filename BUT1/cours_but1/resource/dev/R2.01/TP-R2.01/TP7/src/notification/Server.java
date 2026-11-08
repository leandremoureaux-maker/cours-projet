package notification;

import java.util.HashMap;

public class Server {
    private  HashMap<String,Subscriber> abonnes = new HashMap<String, Subscriber>();

    public Server(){

    }

    public void adherer(String clientName, String mode, String adr){
        if(this.abonnes.containsKey(clientName)){
            System.err.println("adherer erreur : client déjà présent. Client non ajouté.");
        }else{
            Subscriber adherant = new Subscriber(clientName, mode, adr);
            if(adherant.getNom() == null){
                System.err.println("adherer erreur : informations client non valides. Client non ajouté.");
            }else{
                this.abonnes.put(clientName, adherant);
            }
        }
    }

    public void retirer (String clientName){
        if(!this.abonnes.containsKey(clientName)){
            System.err.println("retirer erreur - la client n'est pas présent.");
        }else{
            this.abonnes.remove(clientName);
        }
    }

    public void alerter(String message){
        if (message == null){
            System.out.println("alerter erreur - message doit être non null");
        }else{
            for (String nom : this.abonnes.keySet()){
                Subscriber abo = this.abonnes.get(nom);
                ICommStrategy msg = CommFactory.createComm(abo.getMode());
                msg.envoyer(abo.getNom(), abo.getAdresse(), message);
            }
        }
    } 
    public String[] getListeInscrits(){
        String [] liste = new String [this.abonnes.size()];
        int i = 0;

        for(Subscriber abo : this.abonnes.values()){
            liste[i] = abo.getNom()+ " " + abo.getAdresse() + " (" + abo.getMode() + ")";
            i++;
        }
        return liste;
    }
}
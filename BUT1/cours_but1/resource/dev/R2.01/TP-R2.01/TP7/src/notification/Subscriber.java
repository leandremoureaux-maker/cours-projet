package notification;

class Subscriber {
    
    private String nom;
    private String mode;
    private String adresse;

    public Subscriber(String nom_n, String mode_n,String adresse_n){
        if(nom_n.equals(null) || nom_n.equals("") || adresse_n.equals(null) || adresse_n.equals("") || !mode_n.equals("SMS") && !mode_n.equals("MAIL")){
            System.out.println("erreur constructeur Subscriber - attribut non null ou non vide");
        }else{
            this.nom = nom_n;
            this.mode = mode_n;
            this.adresse = adresse_n;
        }
    }

    public String getNom(){
        return this.nom;
    }

    public String getMode(){
        return this.mode;
    }

    public String getAdresse(){
        return this.adresse;
    }
}

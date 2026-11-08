/**
 * abastract class for an User object
 */
abstract class Utilisateur {
    /** User's name. */
    private String nom;
    /** User's first name. */
    private String prenom;
    /** User's email. */
    private String email;
    /** User's password */
    private String mdp;


    /**
     * constructor for an object Utilisateur
     * @param nom_n value for the name of the user
     * @param prenom_n value for the first name of the user
     * @param email_n value for the email of the user
     * @param mdp_n value for the password of the user
     */
    public Utilisateur(String nom_n,String prenom_n,String email_n, String mdp_n){
        if (nom_n == null||nom_n.equals("")||prenom_n == null||prenom_n.equals("")||email_n == null||email_n.equals("")||mdp_n == null||mdp_n.equals("")){
            System.err.println("Erreur : Valeurs null ou vide detectee");
        }else{
            this.nom = nom_n;
            this.prenom = prenom_n;
            this.email = email_n;
            this.mdp = mdp_n;
        }
        
    }


    /**
     * overriding toString method
     * @return res result of the print of an user object
     */
    @Override
    public String toString(){
        String res = "\n****************************";
        res += "\n****nom : "+getNom()+" \n****prénom : "+getPrenom()+" \n****email : "+getEmail()+" \n****mdp : "+getMdp()+"\n";
        return res;
    }

    /**
     * getter of nom
     * @return this.mdp the name of the current User
     */
    public String getNom(){
        return this.nom;
    }
    

    /**
     * getter of prenom
     * @return this.mdp the first name of the current User
     */
    public String getPrenom(){
        return this.prenom;
    }


    /**
     * getter of email
     * @return this.mdp the email of the current User
     */
    public String getEmail(){
        return this.email;
    }


    /**
     * getter of mdp
     * @return this.mdp the pasword of the current User
     */
    public String getMdp(){
        // a voir si on peux pas faire une forme de cryptage celon le roles qui fait cette commande.
        return this.mdp;
    }


    /**
     * setter for the name
     * @param newVal new value for the name
     */
    public void setNom(String newVal){
        if(newVal == null || newVal.equals("")){
            System.err.println("Erreur : aucun changement");
        }else{
            this.nom = newVal;
        }
    }


    /**
     * setter for the first name
     * @param newVal new value for the first name 
     */
    public void setPrenom(String newVal){
        if(newVal == null || newVal.equals("")){
            System.err.println("Erreur : aucun changement");
        }else{
            this.prenom = newVal;
        }
    }


    /**
     * setter for the email
     * @param newVal new value for the email
     */
    public void setEmail(String newVal){
        if(newVal == null || newVal.equals("")){
            System.err.println("Erreur : aucun changement");
        }else{
            this.email = newVal;
        }
    }


    /**
     * setter for the password
     * @param newVal new value for the password
     */
    public void setMdp(String newVal){
        if(newVal == null || newVal.equals("")){
            System.err.println("Erreur : aucun changement");
        }else{
            this.mdp = newVal;
        }
    }

}

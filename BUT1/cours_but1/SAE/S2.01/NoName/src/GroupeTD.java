
import java.util.ArrayList;

/**
 * GroupeTD's Class.
 * @version 1.0
 */
public class GroupeTD {
    
    /** Name of the group. */
    private String nom;
    /** Promotion of the group. */
    private Promotion promotion;
    /** Students in this group. */
    private ArrayList<Etudiant> etudiants;
    /** Modules learnt in thins group. */
    private ArrayList<Module> modulesSuivis;

    /**
     * GroupeTD's constructor. Creates a new tutorial group.
     * @param nom Name of the group.
     * @param promo Promotion of the group.
     */
    public GroupeTD(String nom, Promotion promo){
        if(nom == null || nom.equals("") || promo == null){
            System.err.println("GroupeTD - Constructor ERROR : name or promotion null or empty.");
        }else{
            this.nom = nom;
            this.promotion = promo;
            this.etudiants = new ArrayList<>();
            this.modulesSuivis = new ArrayList<>();
            promo.ajouterGroupe(this);
        }
    }

    /**
     * Custom toString.
     * @return Name of the group, promotion, modules learnt, students.
     */
    @Override
    public String toString(){
        String txt = "\n****************************";
        txt += ("**** GroupeTD : " + this.nom + " ****\n");
        txt += ("****Promotion : " + this.promotion + "\n");
        txt += ("****Modules learnt : \n");
        for (Module mod : this.modulesSuivis) {
            txt += ("\t " + mod.getIntitule() + "\n");
        }
        txt += ("****Students in this group : \n");
        for (Etudiant etud : this.etudiants) {
            txt += "- "+etud.toString() + "\n";
            // txt += ("-" + etud.getNom().toUpperCase() + " " + etud.getPrenom() + "\n");
        }
        txt += "****************************\n";
        return txt;
    }

    /**
     * Adds a new student to the group.
     * @param e The student to add.
     */
    public void ajouterEtudiant(Etudiant e){
        if(e == null){
            System.err.println("GroupeTD - ajouterEtudiant ERROR : Student null.");
        }else{
            if(this.etudiants.size() < 28){
                this.etudiants.add(e);
            }else{
                System.err.println("GroupeTD - ajouterEtudiant ERROR : Group already full.");
            }
        }
        
    }

    /**
     * Adds a new module to the group
     * @param m The module to add.
     */
    public void ajouterModule(Module m){
        if(m != null){
            this.modulesSuivis.add(m);
        }else{
            System.err.println("GroupeTD - ajouterModule ERROR : Module null.");
        }
    }

    /**
     * Check if the group in parameter is the same as the local one.
     * @param gr The group to compare.
     * @return True if these two groups are the same.
     */
    public boolean equals(GroupeTD gr){
        return (this.nom.equalsIgnoreCase(gr.getNom()) && this.promotion.equals(gr.getPromotion()));
    }

    /**
     * Returns the promotion of the group.
     * @return The promotion of the group. 
     */
    public Promotion getPromotion() {
        return this.promotion;
    }

    /**
     * Returns the name of the group.
     * @return The name of the group.
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * Returns a copy of the students of the group.
     * @return A copy of the students of the group.
     */
    public ArrayList<Etudiant> getEtudiants(){
        ArrayList<Etudiant> copy = new ArrayList<>();
        for (Etudiant etud : this.etudiants) {
            copy.add(etud);
        }
        return copy;
    }

    /**
     * Returns a copy of the modules of the group.
     * @return A copy of the modules of the group.
     */
    public ArrayList<Module> getModules(){
        ArrayList<Module> copy = new ArrayList<>();
        for (Module module : this.modulesSuivis) {
            copy.add(module);
        }
        return copy;
    }

    /**
     * Edits the promotion of the group.
     * @param newPromo The new promotion of the group.
     */
    public void setPromotion(Promotion newPromo){
        if(newPromo == null){
            System.err.println("GroupeTD - setPromotion ERROR : Promotion null.");
        }else{
            this.promotion = newPromo;
        }
    }

    /**
     * Edits the name of the group.
     * @param newNom The new group's name
     */
    public void setNom(String newNom){
        if(newNom == null || newNom.equals("")){
            System.err.println("GroupeTD - setNom ERROR : name null.");
        }else{
            this.nom = newNom;
        }
    }
}

import java.util.ArrayList;

/**
 * Promotion class
 */
public class Promotion {
    /** Promotion's name. */
    private EnumPromo nomPromo;
    /** Promotion's groups */
    private ArrayList<GroupeTD> groupes;
    /** Promotion's modules. */
    private ArrayList<Module> modules; 

    /**
     * Constructor of the class
     * @param nom the name
     */
    public Promotion(EnumPromo nom) {
        if(nom == EnumPromo.BUT1 || nom == EnumPromo.BUT2 || nom == EnumPromo.BUT3){
            this.nomPromo = nom;
            this.groupes = new ArrayList<>();
            this.modules = new ArrayList<>();
        }else{
            System.err.println("Erreur : Promo n'existe pas");
        }
    }

    /**
     * Add a group
     * @param gr the group
     */
    public void ajouterGroupe(GroupeTD gr) {
        if(gr != null){
            this.groupes.add(gr);
        }
    }

    /**
     * Add a module
     * @param m the module
     */
    public void ajouterModule(Module m) {
        if(m != null){
            this.modules.add(m);
        }
    }

    /**
     * Print the class
     * @return the display
     */
    @Override
    public String toString() {
        String ret = "\n****************************";
        ret += "***Promotion : "+this.nomPromo+"****";
        ret += "****************************\n";
        return ret;
    }

    /**
     * Get nomPromo
     * @return the name
     */
    public EnumPromo getNomPromo() {
        return nomPromo;
    }

    /**
     * Get the group list
     * @return the list
     */
    public ArrayList<GroupeTD> getGroupes(){
        return groupes;
    }

    /**
     * Get the list of modules
     * @return the list
     */
    public ArrayList<Module> getModules(){
        return modules;
    }

    /**
     * Set nomPromo
     * @param nomPromo Updates the promotion's name.
     */
    public void setNomPromo(EnumPromo nomPromo) {
        if(nomPromo == EnumPromo.BUT1 || nomPromo == EnumPromo.BUT2 || nomPromo == EnumPromo.BUT3){
            this.nomPromo = nomPromo;
        }else{
            System.err.println("Erreur : Promotion incorrecte");
        }
    }
}

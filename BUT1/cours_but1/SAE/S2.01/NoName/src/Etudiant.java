import java.util.ArrayList;
import java.util.HashMap;
/**
 * Student class
 */
public class Etudiant extends Utilisateur{
    /** Student's identifier. */
    private int numEtudiant;
    /** Student's group. */
    private GroupeTD groupe; 
    /**
     * Constructor of Etudiant
     * @param nom value for the name of the user
     * @param prenom value for the first name of the user
     * @param mail value for the email of the user
     * @param mdp value for the password of the user
     * @param num value for the id of the student
     * @param groupe group of the student
     */
    public Etudiant(String nom, String prenom, String mail, String mdp, int num, GroupeTD groupe){
        super(nom, prenom, mail, mdp);
        if(num == 0){
            System.err.println("Erreur : Valeurs incorrecte detectee");
        }else{
            this.numEtudiant = num;
            this.groupe = groupe;
        }
    }

    /**
     * Print the class
     * @return the display
     */
    @Override
    public String toString(){
        String ret =super.toString()+"\n";
        ret += "***numero etudiant : "+this.numEtudiant+"***";
        ret += "\n****************************\n";
        return ret;
    }

    /**
     * calculates the student's grade average for a Module
     * @param m the Module
     * @return the average, -1 if m is null
     */
    public double calculerMoyenne(Module m){
        double moyenne = -1.0;
        if(moduleValide(m)){
            int somme = 0;
            int div = 0;
            for(int i = 0; i<m.getListesEval().size(); i++){
                somme += (m.getListesEval().get(i).getNote(this) * m.getListesEval().get(i).getCoeff());
                div += m.getListesEval().get(i).getCoeff();
            }
            moyenne = somme / div;
        }else{
            System.err.println("Erreur : renvoie -1");
            moyenne = -1;
        }
        return moyenne;
    }

    /**
     * calculates the student's grade average for all Module
     * @return the average
     */
    public double calculerMoyenneGenerale(){
        ArrayList<Module> modules = this.groupe.getModules();
        int taille = modules.size();
        if (taille == 0) {
            return 0.0; 
        }

        double somme = 0.0;
        for (int i = 0; i < taille; i++) {
            somme += calculerMoyenne(modules.get(i));
        }

        return somme / taille;
    }

    /**
     * list of sessions attended by the student group
     * @return the list
     */
    public ArrayList<Seance> seancesSuivies(){
        ArrayList<Seance> seances = new ArrayList<>();
        for(Module m : this.groupe.getModules()){
            for(Seance s : m.getSeances()){
                seances.add(s);
            }
        }
        return seances;
    }

    /**
     * checks whether the module is valid or not
     * @param m the module
     * @return True if and only if the module is valid
     */
    public boolean moduleValide(Module m){
        boolean ret = true;
        if(m == null){
            ret = false;
        }
        return ret;
    }

    /**
     * returns a dictionary mapping the 
     * classes attended by the student to 
     * their attendance status for those classes.
     * @param m the module
     * @return the dictionnary
     */
    public HashMap<Seance,EnumPresence> recupererPresence(Module m){
        HashMap<Seance,EnumPresence> presences = new HashMap<>();
        if(moduleValide(m)){
            for(Seance s : seancesSuivies()){
                for(Etudiant key : s.getAppel().keySet()){
                    if(key.getNumEtudiant() == this.numEtudiant){
                        presences.put(s, s.getAppel().get(key));
                    }
                }
            }
        }
        return presences;
    }

    /**
     * Getter of numEtudiant
     * @return numEtudiant
     */
    public int getNumEtudiant(){
        return this.numEtudiant;
    }

    /**
     * Getter of groupe
     * @return the group
     */
    public GroupeTD getGroupe(){
        return this.groupe;
    }

    /**
     * Setter of numEtudiant
     * @param num the new number
     */
    public void setNumEtudiant(int num){
        if(num != 0){
            this.numEtudiant = num;
        }
    }

    /**
     * Setter of the group
     * @param gr the new group
     */
    public void setGroupe(GroupeTD gr){
        if(gr != null){
            this.groupe = gr;
        }
    }
}
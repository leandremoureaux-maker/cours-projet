
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;


/**
 * Teacher's class.
* @version V1.0
 */
public class Enseignant extends Utilisateur{
    /** Teacher's identifier */
    private String ident;
    /** List of modules */
    private ArrayList<Module> modules;

    /**
     * Teacher's Constructor. Creates a new teacher.
     * @param nom Teacher's name.
     * @param prenom Teacher's first name.
     * @param email Teacher's email.
     * @param mdp Teacher's password.
     * @param ident Teacher's identifier.
     */
    public Enseignant(String nom, String prenom, String email, String mdp, String ident) {
        super(nom,prenom,email,mdp);
        if(ident == null || ident.equals("")){
            System.err.println("Enseignant - Constructeur ERROR : identifier null or empty.");
        }else{
            this.ident = ident;
            this.modules = new ArrayList<>();
        }
    }

    /**
     * Overrides default's toString.
     * @return Custom tostring.
     */
    @Override
    public String toString() {
        String res = super.toString();
        res += "****************************\n";
        return res;
    }

    /**
     * Adds a module to the teacher.
     * @param m The module to add.
     */
    public void ajouterModule(Module m){
        if(m == null){
            System.err.println("Enseignant - ajouterModule ERROR : module null.");
        }else{
            this.modules.add(m);
            
        }
    }

    /**
     * Removes a module from the teacher.
     * @param m The module to remove.
     */
    public void retirerModule(Module m){
        boolean suppr = this.modules.remove(m);
        if(suppr){
            System.out.println("Module supprimé du professeur.");
        }else{
            System.err.println("Module non trouvé.");
        }
    }

    /**
     * Creates a Test.
     * @param codeModule The module tested.
     * @param typeEval The Test's type.
     * @param coeffEval The test's coefficient.
     * @return The new test.
     */
    public Evaluation creerEval(String codeModule, String typeEval, double coeffEval){
        Evaluation eval;
        Module mdle = Module.chercherModuleParCode(codeModule,this.modules);
        if(mdle != null){
            eval = new Evaluation(typeEval,coeffEval,mdle);
            mdle.ajouterEvaluation(eval);
        }else{
            System.err.println("Enseignant - creerEval ERROR : Teacher not responsible of this module.");
            eval = null;
        }
        return eval;
    }

    /**
     * Searches a test.
     * @param codeModule The module where the test is.
     * @param identEval The test's identifier.
     * @return The test.
     */
    public Evaluation chercherEval(String codeModule, String identEval){
        Evaluation eval = null;
        Module mdle = Module.chercherModuleParCode(codeModule,this.modules);
        if(mdle != null){
            boolean found = false;
            int i = 0;
            ArrayList<Evaluation> evals = mdle.getListesEval();
            while(!found && i < evals.size()){
                eval = evals.get(i);
                if(eval.getIdentifier().equalsIgnoreCase(identEval)){
                    found = true;
                }else{
                    i++;
                }
            }
            if(found){
                System.err.println("Enseignant - chercherEval : Test found.");
            }else{
                System.err.println("Enseignant - chercherEval ERROR 404 : Test not found.");
                eval = null;
            }
        }else{
            System.err.println("Enseignant - chercherEval ERROR : Teacher not responsible of this module.");
            eval = null;
        }
        return eval;
    }

    /**
     * Deletes a test.
     * @param e The test to delete.
     */
    public void supprimerEval(Evaluation e){
        Module mdle = Module.chercherModuleParCode(e.getModule().getCode(), modules);
        if(mdle != null){
            mdle.retirerEvaluation(e);
            System.out.println("Enseignant - supprimerEval : Test deleted.");
        }else{
            System.err.println("Enseignant - supprimerEval ERROR : Teacher not responsible of this module.");
        }
    }

    /**
     * Edits a test's type.
     * @param e The test to edit.
     * @param nvType The new type of the test.
     */
    public void modifierTypeEval(Evaluation e, String nvType){
        Module mdle = Module.chercherModuleParCode(e.getModule().getCode(), modules);
        if(mdle != null){
            chercherEval(e.getModule().getCode(),e.getIdentifier()).setIdentifier(nvType);
            System.out.println("Enseignant - modifierTypeEval : Type edited.");
        }else{
            System.err.println("Enseignant - modifierTypeEval ERROR : Teacher not responsible of this module.");
        }
    }

    /**
     * Edits a test's coefficient. 
     * @param e The test to edit.
     * @param nvCoeff The new coefficient of the test.
     */
    public void modifierCoeffEval(Evaluation e, double nvCoeff){
        Module mdle = Module.chercherModuleParCode(e.getModule().getCode(), modules);
        if(mdle != null){
            chercherEval(e.getModule().getCode(),e.getIdentifier()).setCoefficient(nvCoeff);
            System.err.println("Enseignant - modifierCoeffEval : Coefficient edited.");
        }else{
            System.err.println("Enseignant - modifierCoeffEval ERROR : Teacher not responsible of this module.");
        }
    }

    /**
     * Adds a new note.
     * @param e The test of the note.
     * @param etud The student who have the note.
     * @param valeur The note.
     */
    public void saisirNote(Evaluation e, Etudiant etud, double valeur){
        Module mdle = Module.chercherModuleParCode(e.getModule().getCode(), modules);
        if(mdle != null){
            chercherEval(e.getModule().getCode(),e.getIdentifier()).ajouterNote(etud, valeur);
            System.err.println("Enseignant - saisirNote : Result added.");
        }else{
            System.err.println("Enseignant - saisirNote ERROR : Teacher not responsible of this module.");
        }
    }

    /**
     * Calculates the average of a module.
     * @param m The module for the calcualtion.
     * @return The calculated average.
     */
    public double calculerMoyenne(Module m){
        double moyenne;
        if(m == null){
            System.err.println("Enseignant - calculerMoyenne ERROR : module null.");
            moyenne = -1;
        }else{
            moyenne = m.calculerMoyenne();
        }
        return moyenne;
    }

    /**
     * Adds a seance.
     * @param m The module of the seance.
     * @param date The date of the seance.
     * @param heureDeb The start's hour of the seance.
     * @param heureFin The end's hour of the seance.
     * @param gr The group of the seance.
     */
    public void ajouterSeance(Module m, Date date, LocalTime heureDeb, LocalTime heureFin, GroupeTD gr){
        if(this.modules.contains(m)){
            m.ajouterSeance(date, heureDeb, heureFin, gr);
            System.out.println("Enseignant - ajouterSeance : Seance added.");
        }else{
            System.err.println("Enseignant - ajouterSeance ERROR : Teacher not responsible of this module.");
        }
    }

    /**
     * Marks a student as present for a seance.
     * @param e The student to mark present.
     * @param s The seance from the presence.
     * @param pres The presence type to choose.
     */
    public void marquerPresence(Etudiant e, Seance s, EnumPresence pres){
        if(e == null || s == null || pres == null){
            System.err.println("Enseignant - marquerPresence ERROR : Invalid parameters.");
        }else{
            s.ajouterPresence(e, pres);
            System.out.println("Enseignant - marquerPresence : Presence updated. ");
        }
    }

    /**
     * Marks all student as present of a seance.
     * @param s The seance to edit.
     */
    public void tousPresents(Seance s){
        if(s == null){
            System.err.println("Enseignant - tousPresents ERROR : Invalid seance.");
        }else{
            for (Etudiant etud : s.getGroupe().getEtudiants()) {
                s.ajouterPresence(etud, EnumPresence.PRESENT);
            }
            System.out.println("Enseignant - tousPresents : Presence updated. ");
        }
    }

    /**
     * Prints students presence in a seance.
     * @param codeModule the module to print presence.
     */
    public void afficherPresenceModule(String codeModule){
    if(codeModule == null || codeModule.isEmpty()){
        System.err.println("Enseignant - afficherPresenceModule ERROR : Invalid codeModule.");
    }else{
        Module m = Module.chercherModuleParCode(codeModule, this.modules);
        if(m != null){
            System.out.println("\t \t ****** Presence state : ******\n");
            for (Seance seance : m.getSeances()) {
                System.out.println(seance.toString());
                System.out.println();
            }
        }
    }
}

    /**
     * Edits the identifier..
     * @return New dentifier.
     */
    public String getIdent(){
        return this.ident;
    }

    /**
     * Modules Getter.
     * @return Modules.
     */
    public ArrayList<Module> getModules(){
        ArrayList<Module> copy = new ArrayList<>();
        for (Module mod : this.modules) {
            copy.add(mod);
        }
        return copy;
    }
}

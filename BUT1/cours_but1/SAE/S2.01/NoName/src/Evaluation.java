import java.util.HashMap;
/**
 * Evaluation's class.
 * @version V1.1
 */
public class Evaluation {
    /** Test's identifier. */
    private String ident;
    /** Test's coefficient. */
    private double coeff;
    /** Test's module. */
    private Module module;
    /** Test's results. */
    private HashMap<Etudiant, Double> notes;

    /**
     * Evaluation's constructor. Creates a new test.
     * @param type Type of test (also the identifier).
     * @param coeff Test's coefficient.
     * @param m Test's module.
     */
    public Evaluation(String type, double coeff, Module m){
        if(type == null || type.equals("") || coeff < 0 || m == null){
            System.err.println("Evaluation - constructor ERROR : invalid parameters.");
        }else{
            this.ident = type;
            this.coeff = coeff;
            this.module = m;
            this.notes = new HashMap<>();
        }
    }

    /**
     * Custom toString.
     * @return Test's type, coefficient, module and results.
     */
    @Override
    public String toString() {
        String txt = "\n****************************";
        txt += ("**** Test " + this.ident + "**** \n");
        txt += ("****Module : " + (this.module != null ? this.module.getIntitule() : "Aucun") + "\n");
        txt += ("****Coeff : " + this.coeff + "\n");
        txt += ("****Results : \n");
        if (this.notes != null) {
            for (Etudiant etud : this.notes.keySet()) {
                txt += "- "+etud.toString() + "\n";
                // txt += ("\t " + etud.getNom().toUpperCase() + " " + etud.getPrenom() + " : " + this.notes.get(etud) + "\n");
            }
        }
        txt += "****************************\n";
        return txt;
    }

    /**
     * Adds a new result to the test.
     * @param e This result's student.
     * @param valeur The student's test result.
     */
    public void ajouterNote(Etudiant e, double valeur){
        if(e == null || valeur < 0){
            System.err.println("Evaluation - ajouterNote ERROR : invalid parameters.");
        }else{
            notes.put(e, valeur);
        }
    }

    /**
     * Gets a result of a specified student.
     * @param e The student to check.
     * @return The student's result.
     */
    public double getNote(Etudiant e){
        double note;
        if(e == null){
            System.err.println("Evaluation - getNote ERROR : Student null.");
            note = -1;
        }else if(!notes.containsKey(e)){
            System.err.println("Evaluation - getNote ERROR 404 : Student not found.");
            note = -1;
        }else{
            note = this.notes.get(e);
        }
        return note;
    }

    /**
     * Calculates the average of the test.
     * @return The average of the test.
     */
    public double calculerMoyenne(){
        int i = 0;
        double sum = 0;
        for (double note : notes.values()) {
            sum += note;
            i ++;
        }
        return sum / i;
    }

    /**
     * Identifier's getter.
     * @return The test's identifier.
     */
    public String getIdentifier(){
        return this.ident;
    }

    /**
     * Coefficient's getter.
     * @return The test's coefficient.
     */
    public double getCoeff(){
        return this.coeff;
    }

    /**
     * Module's getter.
     * @return The test's module.
     */
    public Module getModule(){
        return this.module;
    }

    /**
     * Result's getter.
     * @return The test's getter.
     */
    public HashMap<Etudiant, Double> getNotes(){
        HashMap<Etudiant, Double> copy = new HashMap<>();
        for (Etudiant etud : this.notes.keySet()) {
            copy.put(etud, this.notes.get(etud));
        }
        return copy;
    }

    /**
     * Edits the test's identifier.
     * @param nvId New Identifier.
     */
    public void setIdentifier(String nvId){
        if(nvId == null || nvId.equals("")){
            System.err.println("Evaluation - setIdentifier ERROR : Invalid new identifier/type.");
        }else{
            this.ident = nvId;
        }
    }

    /**
     * Edits the test's coefficient.
     * @param newCoeff New Coefficient.
     */
    public void setCoefficient(double newCoeff){
        if(newCoeff < 0){
            System.err.println("Evaluation - setCoefficient ERROR : Invalid new coefficient.");
        }else{
            this.coeff = newCoeff;
        }
    }

    /**
     * Edits the test's module.
     * @param newMod New Module.
     */
    public void setModule(Module newMod){
        if(newMod == null){
            System.err.println("Evaluation - setModule ERROR : Incorrect new module.");
        }else{
            this.module = newMod;
        }
    }
}

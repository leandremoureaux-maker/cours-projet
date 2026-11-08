import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/**
 * Module's class.
 * @version V1.0
 */
public class Module {
    /** Module's code. */
    private String code;
    /** Module's title. */
    private String intitule;
    /** Module's type. */
    private EnumModule type;
    /** Module's promotion. */
    private Promotion promo;
    /** Module's evaluation list. */
    private ArrayList<Evaluation> listesEval;
    /** Module's responsible teachers. */
    private ArrayList<Enseignant> responsables;
    /** Module's sessions. */
    private ArrayList<Seance> seances;


    /**
     * Module's constructor. Creates a new module.
     * @param code Module's code.
     * @param intitule Module's title.
     * @param type Module's type.
     * @param promo Module's promotion.
     */
    public Module(String code, String intitule, EnumModule type, Promotion promo){
        if(code == null || code.equals("") || intitule == null || intitule.equals("") || type != EnumModule.RESSOURCE || type == EnumModule.SAE || promo == null){
            System.err.println("Erreur : incorrect values");
        }else{
            this.code = code;
            this.intitule = intitule;
            this.type = type;
            this.promo = promo;
            this.listesEval = new ArrayList<>();
            this.responsables = new ArrayList<>();
            this.seances = new ArrayList<>();
        }
    }

    /**
     * Custom toString.
     * @return Module's details including title, code, type, promotion, evaluations, responsibles and sessions.
     */
    @Override
    public String toString() {
        String ret = "\n****************************";
        ret += "****Module " + this.intitule + " : \n";
        ret += "****Code  : " + this.code + "\n";
        ret += "****Type  : " + this.type + "\n";
        ret += "****Promotion  : " + this.promo + "\n";
        ret += "****Listes d'eval (IDs) : [";
        if (this.listesEval != null) {
            for (Evaluation eval : this.listesEval) {
                ret += eval.getIdentifier() + " / ";
            }
        }
        ret += "]\n";
        ret += "***Responsables  : " + this.responsables + "\n";
        ret += "****Seances  : " + this.seances + "\n";
        ret += "****************************\n";
        return ret;
    }

    /**
     * Adds a new session to the module.
     * @param date The session's date.
     * @param heureDeb The session's start time.
     * @param heureFin The session's end time.
     * @param gr The group attending the session.
     */
    public void ajouterSeance (Date date, LocalTime heureDeb,LocalTime heureFin, GroupeTD gr){
        ArrayList<GroupeTD> GroupeList = this.promo.getGroupes();
        boolean valid = false;
        
        for (int i = 0 ; i < GroupeList.size(); i++){
            if (gr.getNom().equals(GroupeList.get(i).getNom())){
                valid = true;
            }
        }
        
        if (valid){
            this.seances.add(new Seance(date, heureDeb, heureFin, this, gr));
            System.out.println("Module - ajouterSeance : Séance added succesfully");
        } else {
            System.err.println("Module - ajouterSeance ERROR : groupe does not belong to promotion");
        }
    }


    /**
     * Adds a responsible teacher to the module.
     * @param e The teacher to add.
     */
    public void ajouterResponsable(Enseignant e){
        ArrayList<Enseignant> respList = getResponsables();
        boolean valid = true;
        for (int i = 0 ; i<respList.size(); i++){
            if (e == respList.get(i)){
                System.err.println("Enseignant is already in responsables");
                valid = false;
            }
        }
        if(e == null){
            System.err.println("Enseignant must not be null");
            valid = false;
        }
        if (valid){
            this.responsables.add(e);
        }
        

    }


    /**
     * Removes a responsible teacher from the module.
     * @param e The teacher to remove.
     */
    public void retirerResponsable(Enseignant e){
        ArrayList<Enseignant> respList = getResponsables();
        boolean valid = true;
        for (int i = 0 ; i<respList.size(); i++){
            if (e == respList.get(i)){
                System.err.println("Enseignant is already in responsables");
                valid = false;
            }
        }
        if(e == null){
            System.err.println("Enseignant must not be null");
            valid = false;
        }
        if (valid){
            this.responsables.remove(e);
        }
    }

    
    /**
     * Adds a new evaluation to the module.
     * @param e The evaluation to add.
     */
    public void ajouterEvaluation(Evaluation e){
        ArrayList<Evaluation> evalList = getListesEval();
        boolean valid = true;
        for (int i = 0 ; i<evalList.size(); i++){
            if (e == evalList.get(i)){
                System.err.println("Evaluation is already in the list");
                valid = false;
            }
        }
        if(e == null){
            System.err.println("Evaluation must not be null");
            valid = false;
        }
        if (valid){
            this.listesEval.add(e);
        }
    }


    /**
     * Removes an evaluation from the module.
     * @param e The evaluation to remove.
     */
    public void retirerEvaluation(Evaluation e){
        ArrayList<Evaluation> evalList = getListesEval();
        boolean valid = false;
        for (int i = 0 ; i<evalList.size(); i++){
            if (e != evalList.get(i)){
                valid = true;
            }
        }
        if(e == null){
            System.err.println("Evaluation must not be null");
            valid = false;
        }
        if (valid){
            this.listesEval.remove(e);
        }
    }
    
    /**
     * Calculates the module's average grade.
     * @return The average grade of the module.
     */
    public double calculerMoyenne(){
        ArrayList<Evaluation> evalList = getListesEval();
        double sommeNotes = 0;
        double sommeCoeffs = 0;
        double moyenne;
        for (int i =  0; i<evalList.size(); i++){
           Evaluation eval = evalList.get(i);
            double coeff = eval.getCoeff();
            HashMap<Etudiant, Double> notesMap = eval.getNotes();
            ArrayList<Double> listeNotes = new ArrayList<>(notesMap.values());
            for (int j = 0 ; j< notesMap.size(); j++){
                double noteIndividuelle = listeNotes.get(j);
            
            sommeNotes += (noteIndividuelle * coeff);
            sommeCoeffs += coeff;
            }
        }
        if (sommeCoeffs == 0) {
            moyenne = 0;
        }else{
            moyenne = sommeNotes / sommeCoeffs;
        }
        return moyenne;
    }

    /**
     * Searches for a module by its code within a list.
     * @param code The module code to search for.
     * @param list The list of modules to search in.
     * @return The found module, or null if not found.
     */
    public static Module chercherModuleParCode(String code, ArrayList<Module> list){
        Module res = null;
        for (int i = 0; i < list.size(); i++ ){
            if (list.get(i).getCode().equalsIgnoreCase(code)){
                res = list.get(i);
            }
        }
        return res;
    }


    /**
     * Code's getter.
     * @return The module's code.
     */
    public String getCode(){
        return this.code;
    }


    /**
     * Code's setter.
     * @param val The new module's code.
     */
    public void setCode(String val){
        this.code = val;
    }


    /**
     * Title's getter.
     * @return The module's title.
     */
    public String getIntitule(){
        return this.intitule;
    }


    /**
     * Title's setter.
     * @param val The new module's title.
     */
    public void setIntitle(String val){
        this.intitule = val;
    }


    /**
     * Type's getter.
     * @return The module's type.
     */
    public EnumModule getType(){
        return this.type;
    }


    /**
     * Type's setter.
     * @param val The new module's type.
     */
    public void setType(EnumModule val){
        this.type = val;
    }


    /**
     * Promotion's getter.
     * @return The module's promotion.
     */
    public Promotion getPromo(){
        return this.promo;
    }


    /**
     * Promotion's setter.
     * @param val The new module's promotion.
     */
    public void setPromo(Promotion val){
        this.promo = val;
    }


    /**
     * Evaluation list's getter.
     * @return The module's evaluation list.
     */
    public ArrayList<Evaluation> getListesEval(){
        return this.listesEval;
    }


    /**
     * Evaluation list's setter.
     * @param val The new evaluation list.
     */
    public void setListesEval(ArrayList<Evaluation> val){
        for (int i = 0 ; i<this.listesEval.size();i++) {
            this.listesEval.add(i,val.get(i));
        }
    }


    /**
     * Responsible teachers' getter.
     * @return The list of responsible teachers.
     */
    public ArrayList<Enseignant> getResponsables(){
        return this.responsables;
    }


    /**
     * Responsible teachers' setter.
     * @param val The new list of responsible teachers.
     */
    public void setResponsables(ArrayList<Enseignant> val){
        for (int i = 0 ; i<this.responsables.size();i++) {
            this.responsables.add(i,val.get(i));
        }
    }


    /**
     * Sessions' getter.
     * @return The module's sessions.
     */
    public ArrayList<Seance> getSeances(){
        return this.seances;
    }
}
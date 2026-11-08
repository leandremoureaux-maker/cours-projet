
import java.time.LocalTime;
import java.util.Date;
import java.util.HashMap;
/**
 * Seance's class.
 * @version V1.0
 */
public class Seance {
    /** Date of the seance. */
    private Date date;
    /** Beginning time of the seance. */
    private LocalTime heureDeb;
    /** Ending time of the seance.  */
    private LocalTime heureFin;
    /** Calling state of the seance. */
    private HashMap<Etudiant, EnumPresence> appel;
    /** Module of the seance.  */
    private Module module;
    /** Group of the seance.  */
    private GroupeTD groupe;

    /**
     * Seance Constructor. Creates a new seance.
     * @param date Date of the seance.
     * @param hDeb Beginning time of the seance.
     * @param hFin Ending time of the seance.
     * @param m Module of the seance.
     * @param gr Group of the seance.
     */
    public Seance(Date date, LocalTime hDeb, LocalTime hFin, Module m, GroupeTD gr){
        if(date == null || hDeb == null || hFin == null || m == null || gr == null || hFin.isBefore(hDeb)){
            System.err.println("Seance - Constructor ERROR : Incorrect parameters.");
        }else{
            this.date = date;
            this.heureDeb = hDeb;
            this.heureFin = hFin;
            this.module = m;
            this.groupe = gr;
            this.appel = new HashMap<>();
        }
    }

    /**
     * Custom toString.
     * @return the new toString.
     */
    @Override
    public String toString(){
        String txt = "\n****************************";
        txt += ("**** Sceance : \n" + this.module.getCode() + " : " + this.module.getIntitule() + " for " + this.groupe.getNom() + "****\n");
        txt += ("****The " + this.date.toString() + " from " + this.heureDeb.toString() + " to " + this.heureFin.toString() + "****\n");
        txt += ("****Presence state : ****\n");
        for (Etudiant etud : this.appel.keySet()) {
            txt += ("****" + etud.getNom().toUpperCase() + " " + etud.getPrenom() + " : " + this.appel.get(etud) + "****\n");
        }
        txt += "****************************\n";
        return txt;
    }

    /**
     * Sets a student state of presence
     * @param e The student to mark.
     * @param pres The state of presence of the student.
     */
    public void ajouterPresence(Etudiant e, EnumPresence pres){
        if(e == null || pres == null){
            System.err.println("Seance - ajouterPresence ERROR : Incorrect parameters.");
        }else{
            appel.put(e, pres);
            System.out.println("Seance - ajouterPresence : Presence added.");
        }
    }

    /**
     * Returns the date of the seance.
     * @return the date of the seance.
     */
    public Date getDate(){
        return (Date) this.date.clone();
    }

    /**
     * Returns the beginning time of the seance.
     * @return The beginning time of the seance.
     */
    public LocalTime getHeureDeb(){
        return this.heureDeb;
    }

    /**
     * Returns the ending time of the seance.
     * @return The ending time of the seance.
     */
    public LocalTime getHeureFin(){
        return this.heureFin;
    }

    /**
     * Returns the module of the seance.
     * @return the module of the seance.
     */
    public Module getModule(){
        return this.module;
    }

    /**
     * Returns the group of the seance.
     * @return The group of the seance.
     */
    public GroupeTD getGroupe(){
        return this.groupe;
    }

    /**
     * Returns a copy of the calling state of the seance. 
     * @return The copy of the calling state of the seance. 
     */
    public HashMap<Etudiant, EnumPresence> getAppel(){
        HashMap<Etudiant, EnumPresence> copy = new HashMap<>();
        for (Etudiant etud : this.appel.keySet()) {
            copy.put(etud, this.appel.get(etud));
        }
        return copy;
    }

    /**
     * Edits the date of the seance.
     * @param newDate The new date of the seance.
     */
    public void setDate(Date newDate){
        if(newDate == null){
            System.err.println("Seance - setDate ERROR : Incorrect new date.");
        }else{
            this.date = newDate;
        }
    }

    /**
     * Edits the beginning time of the seance.
     * @param newHeureDeb The new beginning time of the seance.
     */
    public void setHeureDeb(LocalTime newHeureDeb){
        if(newHeureDeb == null){
            System.err.println("Seance - setHeureDeb ERROR : Incorrect new beginning hour.");
        }else{
            this.heureDeb = newHeureDeb;
        }
    }

    /**
     * Edits the ending time of the seance.
     * @param newHeureFin The new ending time of the seance.
     */
    public void setHeureFin(LocalTime newHeureFin){
        if(newHeureFin == null){
            System.err.println("Seance - setHeureFin ERROR : Incorrect new ending hour.");
        }else{
            this.heureFin = newHeureFin;
        }
    }

    /**
     * Edits the module of the seance.
     * @param newModule The new module of the seance.
     */
    public void setModule(Module newModule){
        if(newModule == null){
            System.err.println("Seance - setModule ERROR : Incorrect new module.");
        }else{
            this.module = newModule;
        }
    }

    /**
     * Edits the group of the seance
     * @param newGr The new group of the seance.
     */
    public void setGroupe(GroupeTD newGr){
        if(newGr == null){
            System.err.println("Seance - setGroupe ERROR : Incorrect new group.");
        }else{
            this.groupe = newGr;
        }
    }
}

/**
 * DirecteurEtudes's class.
 * @version 1.0
 */
public class DirecteurEtudes extends Enseignant{
    
    /**
     * DirecteurEtudes's constructor. Creates a new Director of Studies
     * @param nom Director of Studies's name.
     * @param prenom Director of Studies's surname.
     * @param email Director of Studies's email.
     * @param mdp Director of Studies's password.
     * @param ident Director of Studies's identifier.
     */
    public DirecteurEtudes(String nom, String prenom, String email, String mdp,String ident){
        super(nom, prenom, email, mdp, ident);
    }

    /**
     * Creates a new teacher.
     * @param nom Teacher's name.
     * @param prenom Teacher's first name.
     * @param email Teacher's email.
     * @param mdp Teacher's password.
     * @param ident Teacher's identifier.
     * @return The new Teacher.
     */
    public Enseignant creerEnseignant(String nom, String prenom, String email, String mdp,String ident){
        return new Enseignant(nom, prenom, email, mdp, ident);
    }

    /**
     * Creates a new Etudiant.
     * @param nom Student's name.
     * @param prenom Student's first name.
     * @param email Student's email.
     * @param mdp Student's password.
     * @param ident Student's id.
     * @param groupe Student's group
     * @return The new Student.
     */
    public Etudiant creerEtudiant(String nom, String prenom, String email, String mdp,int ident, GroupeTD groupe){
        return new Etudiant(nom, prenom, email, mdp, ident, groupe);
    }

    /**
     * Creates a new Module.
     * @param code Module's code.
     * @param intitule Module's name.
     * @param type Module's type.
     * @param promo Module's promotion (what year wiil it be learnt)
     * @return The new Module.
     */
    public Module creerModule(String code, String intitule, EnumModule type, Promotion promo){
        return new Module(code, intitule, type, promo);
    }

    /**
     * Creates a new promotion.
     * @param promotion The level (year) of the promotion.
     * @return The new promotion.
     */
    public Promotion creerPromotion(EnumPromo promotion){
        return new Promotion(promotion);
    }

    /**
     * Creates a new tutorials group.
     * @param nom Name of the group.
     * @param promo Promotion of the group.
     * @return The new group.
     */
    public GroupeTD creerGroupeTD(String nom, Promotion promo){
        return new GroupeTD(nom,promo);
    }

    /**
     * Defines a new responsable for a Module.
     * @param m The module to edit.
     * @param e The module's new supervisor.
     */
    public void definirResponsable(Module m, Enseignant e){
        if(m == null || e == null){
            System.err.println("DirecteurEtudes - definirResponsable ERROR : module or teacher null.");
        }else{
            m.ajouterResponsable(e);
        }
    }

    /**
     * Adds a new student to a group.
     * @param gr The group to edit.
     * @param e The student to add.
     */
    public void ajouterEtudiantGroupe(GroupeTD gr, Etudiant e){
        if(gr == null || e == null){
            System.err.println("DirecteurEtudes - ajouterEtudiantGroupe ERROR : group or student null.");
        }else{
            gr.ajouterEtudiant(e);
        }
    }

    /**
     * Calculates a student's average.
     * @param e The student.
     * @return The student's average.
     */
    public double calculerMoyenneEtudiant(Etudiant e){
        double moyenne;
        if(e == null){
            System.err.println("DirecteurEtudes - calculerMoyenneEtudiant ERROR : student null.");
            moyenne = 0;
        }else{
            moyenne = e.calculerMoyenneGenerale();
        }
        return moyenne;
    }

    /**
     * Deliberates if a student have its year or not
     * @param e The student to deliberate.
     * @return If the student pass.
     */
    public boolean deliberer(Etudiant e){
        boolean passage = (calculerMoyenneEtudiant(e) >= 10);
        return passage;
    }

}

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/**
 * Scenario 
 */
public class Scenario {

        /**
         * Scenario for showing the fonctionality of our codes
         * @param args argument
         */
        public static void main(String[] args) {

                // === SETUP: Creating the BUT1 promotion and its groups ===
                EnumPromo Enum1 = EnumPromo.BUT1;
                Promotion prom = new Promotion(Enum1);

                GroupeTD gA = new GroupeTD("A", prom);
                GroupeTD gB = new GroupeTD("B", prom);
                GroupeTD gC = new GroupeTD("C", prom);
                GroupeTD gD = new GroupeTD("D", prom);

                // The Director of Studies initializes the system
                DirecteurEtudes DE = new DirecteurEtudes("Tonin", "Philipe",
                        "Philipe.Tonin@univ-ubs.fr", "mdpTèsSécuriserPourDE*-1985", "TP");

                System.out.println("-------------------------------------------------------");
                System.out.println("        ACADEMIC MANAGEMENT SYSTEM - BUT1");
                System.out.println("-------------------------------------------------------\n");


                // -------------------------------------------------------
                // ACT 1 : The DE structures the academic year
                // -------------------------------------------------------
                System.out.println("--- [ACT 1] The DE structures the academic year ---\n");

                // Creating teachers
                Enseignant p1 = DE.creerEnseignant("Kamp", "Jean-François",
                        "Kamp@univ-ubs.fr", "mdp_Kamp", "JFK");
                System.out.println("[DE] Teacher created: " + p1 + "\n");

                // Creating students, both initially assigned to group C
                Etudiant etud1 = DE.creerEtudiant("Deplechin", "Zoran",
                        "Zoran@univ-ubs.fr", "zoran_mdp", 1, gC);
                Etudiant etud2 = DE.creerEtudiant("Moureaux", "Léandre",
                        "Moureaux@univ-ubs.fr", "mdp_Leandre", 2, gC);
                System.out.println("[DE] Students created:\n -> " + etud1 + "\n -> " + etud2 + "\n");

                // Creating module r2.06
                Module r206 = DE.creerModule("r2.06", "Database Exploitation",EnumModule.RESSOURCE, prom);
                gB.ajouterModule(r206);
                gC.ajouterModule(r206);
                System.out.println("[DE] Module created: " + r206 + "\n");

                // Assigning the module manager
                DE.definirResponsable(r206, p1);
                System.out.println("[DE] " + p1.getNom() + " assigned as manager for " + r206.getCode() + "\n");

                // Zoran is reassigned to group B (administrative correction)
                DE.ajouterEtudiantGroupe(gB, etud1);
                System.out.println("[DE] " + etud1.getNom() + " transferred to group " + gB.getNom() + "\n");

                // Preparing the next academic year in advance
                Promotion prom3 = DE.creerPromotion(EnumPromo.BUT3);
                GroupeTD g3A = DE.creerGroupeTD("A", prom3);
                GroupeTD g3B = DE.creerGroupeTD("B", prom3);
                System.out.println("[DE] BUT3 promotion prepared: " + prom3 + "\n");


                // -------------------------------------------------------
                // ACT 2 : Mr. Kamp prepares and delivers his course
                // -------------------------------------------------------
                System.out.println("--- [ACT 2] Mr. Kamp prepares and delivers his course ---\n");

                // Kamp takes charge of module r2.06
                p1.ajouterModule(r206);
                System.out.println("[Kamp] Assigned modules: " + p1.getModules() + "\n");

                // Kamp creates his assessments for the module
                Evaluation ev1 = p1.creerEval("r2.06", "Quiz", 1);
                Evaluation ev2 = p1.creerEval("r2.06", "Lab Session 3", 2);
                Evaluation evFinal = p1.creerEval("r2.06", "Final Exam", 3);
                System.out.println("[Kamp] Assessments created:\n -> " + ev1 + "\n -> " + ev2 + "\n -> " + evFinal + "\n");

                // Kamp notices a mistake on the Quiz and corrects it
                p1.modifierTypeEval(ev1, "Quiz - Chapter 1");
                p1.modifierCoeffEval(ev1, 1.5);
                System.out.println("[Kamp] Assessment updated: " + ev1 + "\n");

                // Lab Session 3 is cancelled
                p1.supprimerEval(ev2);
                System.out.println("[Kamp] Lab Session 3 deleted (cancelled)\n");

                // Kamp schedules two sessions: one for gB (Zoran), one for gC (Léandre)
                p1.ajouterSeance(r206, new Date(), LocalTime.of(8, 30), LocalTime.of(10, 0), gB);
                System.out.println("[Kamp] Session scheduled for group " + gB.getNom() + "\n");

                p1.ajouterSeance(r206, new Date(), LocalTime.of(10, 30), LocalTime.of(12, 0), gC);
                System.out.println("[Kamp] Session scheduled for group " + gC.getNom() + "\n");

                // Attendance: Zoran is late, Léandre is present
                p1.marquerPresence(etud1, r206.getSeances().get(0), EnumPresence.RETARD);
                System.out.println("[Kamp] " + etud1.getNom() + " marked as LATE for group B session\n");

                p1.marquerPresence(etud2, r206.getSeances().get(1), EnumPresence.PRESENT);
                System.out.println("[Kamp] " + etud2.getNom() + " marked as PRESENT for group C session\n");

                // Kamp grades his students
                p1.saisirNote(ev1, etud1, 15);
                p1.saisirNote(ev1, etud2, 9);
                System.out.println("[Kamp] Grades submitted for Quiz: Zoran=15, Léandre=9\n");

                p1.saisirNote(evFinal, etud1, 14.5);
                p1.saisirNote(evFinal, etud2, 7);
                System.out.println("[Kamp] Grades submitted for Final Exam: Zoran=14.5, Léandre=7\n");

                // Kamp reviews the attendance history for the module
                System.out.println("[Kamp] Attendance history for " + r206.getCode() + ":");
                p1.afficherPresenceModule("r2.06");
                System.out.println();

                // Security reminder: Kamp cannot perform DE-level actions
                System.out.println("[Security] Kamp does NOT have access to: creerEnseignant(), creerPromotion(), deliberer()\n");


                // -------------------------------------------------------
                // ACT 3 : Students check their results
                // -------------------------------------------------------
                System.out.println("--- [ACT 3] Students check their results ---\n");

                // Zoran calculates his average for r2.06
                double moyZoranR206 = etud1.calculerMoyenne(r206);
                System.out.println("[Zoran] Average for " + r206.getCode() + ": " + moyZoranR206 + "/20\n");

                // Zoran checks his overall general average
                double moyGeneraleZoran = etud1.calculerMoyenneGenerale();
                System.out.println("[Zoran] Overall general average: " + moyGeneraleZoran + "/20\n");

                // Zoran retrieves his scheduled sessions and attendance record
                ArrayList<Seance> sessionsZoran = etud1.seancesSuivies();
                System.out.println("[Zoran] Scheduled sessions: " + sessionsZoran.size() + " session(s)\n");

                HashMap<Seance, EnumPresence> presenceZoran = etud1.recupererPresence(r206);
                System.out.println("[Zoran] Attendance record for " + r206.getCode()+ ":\n -> " + presenceZoran + "\n");

                // Security reminder: students only have read access within their own scope
                System.out.println("[Security] " + etud1.getNom()+ " does NOT have access to: saisirNote(), creerEval(), deliberer()\n");

                // -------------------------------------------------------
                // ACT 4 : The DE closes the year — final deliberations
                // -------------------------------------------------------
                System.out.println("--- [ACT 4] The DE closes the year - Final Deliberations ---\n");

                // The DE assigns himself to r2.06 to supervise
                DE.ajouterModule(r206);

                // The DE computes the official module average
                Double moyModule = DE.calculerMoyenne(r206);
                System.out.println("[DE] Module average for " + r206.getCode()+ " (all students): " + moyModule + "\n");

                // The DE deliberates for each student
                boolean zoranPasse = DE.deliberer(etud1);
                System.out.println("[Jury] Does " + etud1.getNom() + " move on to the next year? -> "+ (zoranPasse) + "\n");

                boolean leandrePasse = DE.deliberer(etud2);
                System.out.println("[Jury] Does " + etud2.getNom() + " move on to the next year? -> "+ (leandrePasse) + "\n");

                System.out.println("-------------------------------------------------------");
                System.out.println("                END OF SCENARIO");
                System.out.println("-------------------------------------------------------");
        }

        /**
         * constructor for not having warnig when you generate the javadoc
         */
        public Scenario(){

        }
}
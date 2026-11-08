/**
  * Jeu de la roulette : le joueur parie sur 1 case de la roulette de Casino.
  * Ensuite la roulette tourne et si la bille tombe sur la case choisie par le joueur, le jeu s'arrête.
  * @author MOUREAUX.L
  */
public class JeuRoulette {



	/**
     * Constructeur par défaut pour éviter les warning a la génération de la javadoc.
     */
    public JeuRoulette() {
        // Constructeur explicite pour satisfaire la Javadoc
    }

    // Usage : java JeuRoulette <nomJou> <nbCases>
	/**
	 * main
	 * @param args arguement que l'on donne
	 */
    public static void main ( String[] args ) {

        // variables locales
        int choix, hasard, nbEssais, nbCases;
        double reel;
        Roulette roul = null;
        String nomJou = null;

        try{
            // nom du joueur
            nomJou = args[0];

            // nombre de cases de la roulette
            nbCases = Integer.parseInt ( args[1] );

            // ToDo : modifier le code pour capturer les exceptions lancées par le constructeur de Roulette.
            // Ces exceptions détectent les cas d'erreurs (nomJou erroné ou nbCases erroné).
            roul = new Roulette ( nomJou, nbCases );
            boolean gagne = false;

            // le pari du joueur
            reel = Math.random() * nbCases;
            reel++;
            choix = (int) reel;
            System.out.println ( "\nLe joueur " + roul.getNomJou() + " a parie sur le : " +  choix );
            hasard = 0;
            nbEssais = 0;
            do{
                nbEssais ++;
                try{
                    roul.tournerRoulette();
                }
                catch(Aleatoire nb){
                    hasard = nb.getAleat();
                }
                if(choix == hasard){
                    gagne = true;
                    System.out.println("Joueur " + nomJou + " GAGNE en " + nbEssais + " tentative(s)");
                }else{
                    System.out.println("Joueur " + nomJou + " PERDU...");
                }
            }while(!gagne);
        } 
        catch(ArrayIndexOutOfBoundsException e){
            System.err.println(e.getMessage());
        }
        catch(RuntimeException e){
            System.err.println(e.getMessage());
        }
    }
}
		

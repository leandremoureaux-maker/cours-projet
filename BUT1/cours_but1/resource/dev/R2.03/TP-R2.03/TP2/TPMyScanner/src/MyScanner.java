import java.io.*;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;


/**
 * class MyScanner recréée la class Scanner de l'API Java
 * 
 * @author MOUREAUX.L
 */
public class MyScanner {
    /** 
     * Lecteur bufferisé utilisé pour lire le texte de manière efficace.
     */
    private BufferedReader br;
    /** 
     * Indique si le scanner a été fermé.
     */
    private boolean isClosed = false;
    /** 
     * Le flux d'entrée d'origine (utilisé pour vérifier la disponibilité des données).
     */
    private InputStream input;

    /**
     * Construit un scanner qui lit à partir d'un fichier.
     * 
     * @param fileSource Le fichier à lire.
     * @throws FileNotFoundException Si le fichier est nul ou introuvable.
     */
    public MyScanner(File fileSource) throws FileNotFoundException {
        if (fileSource == null){
            throw new FileNotFoundException("fichier non trouver");
        }
        else{
            this.br = new BufferedReader(new FileReader(fileSource));
        }
        
    }

    /**
     * Construit un scanner qui lit à partir d'un flux d'entrée (ex: System.in).
     * 
     * @param in Le flux d'entrée à utiliser.
     * @throws IllegalArgumentException Si le flux fourni est nul.
     */
    public MyScanner(InputStream in) throws IllegalArgumentException{
        if (in == null){
            throw new IllegalArgumentException("argument invalide : le flux est introuvable ou inexistant.");
        }
        else{
            this.input = in;
            this.br = new BufferedReader(new InputStreamReader(in));
        }
    }


    /**
     * Ferme le scanner et libère les ressources associées.
     */
    public void close(){
        try{
            if (this.br != null){
                this.br.close();
                this.isClosed = true;
            }
        } catch (IOException e){
            System.err.println("Erreur lors de la fermeture : " + e.getMessage());
            this.isClosed = true;
        }
        
    }


    /**
     * Lit et retourne la ligne suivante de texte.
     * 
     * @return La ligne lue sous forme de String.
     * @throws IllegalStateException Si le scanner est déjà fermé.
     * @throws NoSuchElementException Si aucune ligne n'est trouvée ou en cas d'erreur de lecture.
     */
    public String nextLine() throws IllegalStateException, NoSuchElementException{
        String res = "";
        if (this.isClosed){
            throw new IllegalStateException("scanner fermé");
        }
        try {
             res = this.br.readLine();

            if (res == null){
                throw new NoSuchElementException("pas de ligne suivante");
            }

        } catch (IOException e){
            throw new NoSuchElementException("erreur de lecture");
        }
        return res;
    }


    /**
     * Vérifie s'il reste une ligne ou des données à lire dans le flux.
     * 
     * @return true s'il existe une ligne suivante, false sinon.
     * @throws IllegalStateException Si le scanner est fermé.
     */
    public Boolean hasNextLine() throws IllegalStateException{
        if (this.isClosed) {
            throw new IllegalStateException("Scanner fermé");
        }

        boolean exists = false; 
        try {

            this.br.mark(100); 
            int charLu = this.br.read();
            this.br.reset();
            

            if (charLu != -1) {
                exists = true;
            }
        } catch (IOException e) {

            exists = false; 
        }

        return exists; 
    }


    /**
     * Lit la ligne suivante et tente de la convertir en entier (int).
     * 
     * @return L'entier lu.
     * @throws InputMismatchException Si le texte lu ne peut pas être converti en entier.
     * @throws NoSuchElementException Si le flux est vide ou inaccessible.
     * @throws IllegalStateException Si le scanner est fermé.
     */
    public int nextInt() throws InputMismatchException, NoSuchElementException, IllegalStateException{
        if (this.isClosed) {
            throw new IllegalStateException("Scanner fermé");
        }
        int resultat = 0;
        try {
        if (this.input.available() == 0 && !this.hasNextLine()) {
             throw new NoSuchElementException(); 
        }
        String s = this.nextLine();
        resultat = Integer.parseInt(s.trim()); 

        } catch (NumberFormatException e) {
            throw new InputMismatchException("ne peux pas être convertie en Integer"); 
        } catch (IOException e) {
            throw new NoSuchElementException("élément null");
        }
        return resultat; 
    }


// --------------------------------------------------------
// pas nécessaire mais utiles

    /**
     * return la valeur du Scanner
     * 
     * @return true si le scanner est fermé, false sinon.
     */
    public boolean getIsClosed(){
        return this.isClosed;
    }

}

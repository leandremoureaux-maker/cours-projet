/**
 * Exception non contrôlée (Exception non controller).
 * @author MOUREAUX.L
 */
public class My2Exception extends RuntimeException {

    /**
     * constructeur de My2Exception
     * @param s Le message d'erreur.
     */
    public My2Exception(String s) {
        super(s);
    }
}
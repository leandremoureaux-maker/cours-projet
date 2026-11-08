/**
 * Exception contrôlée.
 */
public class BadCurrencyException extends Exception {
    
    /**
     * constructeur
     * @param mess Le message d'erreur
     */
    public BadCurrencyException(String mess){
        super(mess);
    }
    
}

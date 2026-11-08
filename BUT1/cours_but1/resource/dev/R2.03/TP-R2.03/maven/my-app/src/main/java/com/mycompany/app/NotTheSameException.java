/**
 * Exception non-contrôlée.
 */
public class NotTheSameException extends RuntimeException {
    
    /**
     * constructeur
     * @param mess Le message d'erreur
     */
    public NotTheSameException(String mess){
        super(mess);
    }
}
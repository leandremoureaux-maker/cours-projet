/**
 * interface IMoney
 */
public interface IMoney {
    /**
     * Ajoute une somme d'argent (Money) à l'instance courante.
     * @param m La monnaie à ajouter
     * @return Une instance de IMoney (Money ou MoneyBag)
     */
    public abstract IMoney add(Money m);
}
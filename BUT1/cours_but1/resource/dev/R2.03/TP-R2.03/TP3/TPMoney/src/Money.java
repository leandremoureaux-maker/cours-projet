/**
 * class Money
 * @author MOUREAUX.L
 */
public class Money implements IMoney {
    /** 
     * Le montant de la somme d'argent sous forme d'entier. 
     */
    private int amount;
    
    /** 
     * Le code de la devise (ex: "EUR", "USD") de cette somme d'argent. 
     */
    private String currency;
    
    /** 
     * Le tableau contenant la liste de toutes les devises autorisées par le système. 
     */
    private String[] currencies = {"EUR", "USD", "CHF", "GBP", "CZK", "CAD", "MAD", "JPY", "CDF", "AUD"};

    /**
     * Vérifie la validité de l'état interne de l'objet (Contrat Invariant).
     * @return vrai si la devise courante fait partie de la liste autorisée, faux sinon.
     */
    private boolean invariant() {
        boolean valid = false;
        int i = 0;
        while (i < currencies.length && !valid) {
            if (this.currency != null && this.currency.equals(currencies[i])) {
                valid = true;
            }
            i++;
        }
        return valid;
    }

    /**
     * Constructeur de la classe Money avec contrat de pré-condition et invariant.
     * @param theAmnt Le montant de la somme d'argent
     * @param theCur Le code de la devise (ex: "EUR", "USD")
     * @throws BadCurrencyException Si la devise spécifiée n'est pas supportée
     * @throws IllegalArgumentException Si la pré-condition sur la devise n'est pas respectée
     */
    public Money(int theAmnt, String theCur) throws BadCurrencyException {
        boolean checkPre = false;
        int index = 0;
        while (index < currencies.length && !checkPre) {
            if (theCur != null && theCur.equals(currencies[index])) {
                checkPre = true;
            }
            index++;
        }
        if (!checkPre) {
            throw new IllegalArgumentException("Pré-condition violée : Devise incorrecte fournie au constructeur.");
        }

        boolean valid = false;
        int i = 0;
        while (i < currencies.length && !valid) {
            if (theCur.equals(currencies[i])) {
                valid = true;
            }
            i++;
        }
        if (!valid) {
            throw new BadCurrencyException("mauvaise currency");
        } else {
            amount = theAmnt;
            currency = theCur;
        }

        assert this.invariant() : "Invariant violé !";
    }

    /**
     * Retourne le montant de cette somme d'argent.
     * @return Le montant sous forme d'entier
     */
    public int getAmount() {
        return this.amount;
    }

    /**
     * Retourne le code de la devise de cette somme d'argent.
     * @return La chaîne de caractères représentant la devise
     */
    public String getCurrency() {
        return this.currency;
    }

    /**
     * Ajoute une autre somme d'argent à l'instance courante avec contrats de post-condition et invariant.
     * @param theM La somme d'argent à ajouter
     * @return Une instance de IMoney (Money ou MoneyBag) résultant de l'ajout
     */
    @Override
    public IMoney add(Money theM) {
        IMoney result = null;

        if (theM != null) {
            if (this.currency.equals(theM.getCurrency())) {
                try {
                    result = new Money(this.amount + theM.getAmount(), this.currency);
                } catch (BadCurrencyException e) {
                    System.out.println(e.getMessage());
                }
            } else {
                MoneyBag bag = new MoneyBag();
                bag.appendMoney(this);
                bag.appendMoney(theM);
                result = bag;
            }
        }

        assert (theM == null || result != null) : "Post-condition violée : L'addition a échoué.";
        assert this.invariant() : "Invariant violé !";

        return result;
    }

    /**
     * Compare l'objet courant avec l'objet passé en paramètre.
     * @param otherM L'objet à comparer avec l'instance courante
     * @return true si les objets sont égaux, false sinon
     */
    @Override
    public boolean equals(Object otherM) {
        boolean valid = false;
        if (otherM instanceof Money) {
            Money maM = (Money) otherM;
            if (maM.getCurrency().equals(this.getCurrency()) && maM.getAmount() == this.getAmount()) {
                valid = true;
            }
        }
        return valid;
    }

    /**
     * Retourne une représentation textuelle de la somme d'argent.
     * @return Une chaîne de caractères décrivant l'objet Money
     */
    @Override
    public String toString() {
        String res = "montant : \n" + this.getAmount() + "\n\ndevise : \n" + this.getCurrency();
        return res;
    }
}
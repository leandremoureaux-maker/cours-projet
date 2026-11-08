import java.util.ArrayList;

/**
 * Représente un sac contenant plusieurs sommes d'argent de devises différentes.
 * @author MOUREAUX.L
 */
public class MoneyBag implements IMoney {
    
    /** 
     * La liste dynamique contenant les différentes instances de Money présentes dans le sac. 
     */
    ArrayList<Money> monies;

    /**
     * Constructeur par défaut initialisant un sac vide.
     */
    public MoneyBag(){
        monies = new ArrayList<Money>();
    }

    /**
     * Constructeur initialisant le sac à partir d'un tableau de Money.
     * @param bag Le tableau initial de sommes d'argent
     */
    public MoneyBag(Money[] bag){
        monies = new ArrayList<Money>();
        for(int i = 0 ; i < bag.length; i++){
            monies.add(bag[i]);
        }
    }

    /**
     * Ajoute une somme d'argent dans le sac en appliquant les règles de fusion.
     * @param theM La somme d'argent à ajouter
     */
    public void appendMoney(Money theM){
        if (theM != null) {
            boolean found = false;
            int index = 0;
            int targetIndex = -1;

            while (index < monies.size() && !found) {
                if (monies.get(index).getCurrency().equals(theM.getCurrency())) {
                    found = true;
                    targetIndex = index;
                }
                index++;
            }

            if (found) {
                Money currentMoney = monies.get(targetIndex);
                IMoney updatedIMoney = currentMoney.add(theM);

                if (updatedIMoney instanceof Money) {
                    Money updatedMoney = (Money) updatedIMoney;

                    if (updatedMoney.getAmount() == 0) {
                        monies.remove(targetIndex);
                    } else {
                        monies.set(targetIndex, updatedMoney);
                    }
                }
            } else {
                monies.add(theM);
            }
        }
    }

    /**
     * Ajoute une somme d'argent au sac courant et retourne ce dernier.
     * @param m La somme d'argent à ajouter au sac
     * @return L'instance de IMoney (le sac courant) après l'ajout
     */
    @Override
    public IMoney add(Money m) {
        this.appendMoney(m);
        return this;
    }

    /**
     * Vérifie si le sac spécifié est strictement identique au sac courant.
     * @param otherBag Le sac à comparer avec l'instance courante
     * @throws NotTheSameException Si les deux sacs ne contiennent pas les mêmes valeurs
     */
    public void theSame ( MoneyBag otherBag ) throws NotTheSameException {
        boolean identical = true;

        if (otherBag == null || this.monies.size() != otherBag.monies.size()) {
            identical = false;
        } else {
            int i = 0;
            while (i < this.monies.size() && identical) {
                Money myMoney = this.monies.get(i);
                boolean elementFound = false;
                int j = 0;

                while (j < otherBag.monies.size() && !elementFound) {
                    Money otherMoney = otherBag.monies.get(j);
                    if (myMoney.equals(otherMoney)) {
                        elementFound = true;
                    }
                    j++;
                }

                if (!elementFound) {
                    identical = false;
                }
                i++;
            }
        }

        if (!identical) {
            throw new NotTheSameException("Les deux MoneyBag ne sont pas strictement égaux.");
        }
    }

    /**
     * Retourne une représentation textuelle du contenu du sac.
     * @return Une chaîne de caractères listant les monnaies présentes
     */
    @Override
    public String toString(){
        String res = "";
        return res;
    }
}
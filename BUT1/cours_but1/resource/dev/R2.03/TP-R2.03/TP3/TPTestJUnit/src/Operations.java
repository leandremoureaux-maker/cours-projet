import java.lang.Math;
/**
 * 
 */
public class Operations {

    /**
     * 
     */
    public Operations(){

    }

    /**
     * 
     * @param ParamUn
     * @param ParamDeux
     * @return
     */
    public int additionne(int ParamUn, int ParamDeux){
        int res = ParamUn+ParamDeux;
        return res;
    } 

    public double calculeRacineCarree(double param)throws ArithmeticException {
        if (param < 0) {
            throw new ArithmeticException("Impossible de calculer la racine carrée d'un nombre négatif");
        }
        return Math.sqrt(param);
    }
}
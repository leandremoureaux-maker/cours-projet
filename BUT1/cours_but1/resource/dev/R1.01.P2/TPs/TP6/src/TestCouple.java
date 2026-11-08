public class TestCouple {

    public static void main(String[] args) {
        // 5a et 5b
        Couple<Integer,String> e = new Couple<>(1, "c");
        
        // 5c
        System.out.println("geteur : "+e.getLeft());

        // 5d
        //e.setLeft('A');
        // le compilateur m'avertie
        
        // ex 2.1
        Couple<String,Integer> e2 = CreerCouple("chocolat",2);
        System.out.println(e2);
        
        // ex2.4
        Couple<String,Integer> e3 = e2.withNewLeft("pc portable");
        System.out.println(e3);

        // ex3.3
        CoupleNum<Integer, Double> e4 = new CoupleNum<Integer, Double>(2,3.2);
        System.out.println(e4);
        System.out.println("addition : "+e4.additionComp());
        System.out.println("produit : "+ e4.produitComp());
    }



    public static <T,U> Couple<T,U> CreerCouple(T o, U on){
        Couple<T,U> e2 = new Couple<>(o, on);
        return e2;
    }
}

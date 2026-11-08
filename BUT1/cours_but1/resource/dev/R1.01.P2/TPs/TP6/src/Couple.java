public class Couple<T,U>{
    private T left;
    private U right;

    public Couple(T left_n, U right_n){
        this.left = left_n;
        this.right = right_n;
    }

    public T getLeft(){
        return this.left;
    }

    public U getRight(){
        return this.right;
    }

    public void setLeft(T newLeft){
        this.left = newLeft;
    }

    public void getRight(U newRight){
        this.right = newRight;
    }

    public String toString(){
        String res = "("+this.left+", "+this.right+")";
        return res;
    }

    public <V> Couple<V,U> withNewLeft(V o){
        Couple<V,U> e2 = new Couple(o,right);
        return e2;
    }

}
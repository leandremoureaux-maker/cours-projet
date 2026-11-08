public class CoupleNum<T extends Number, U extends Number> {
    private T left;
    private U right;

    public CoupleNum(T left_n, U right_n){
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

    public double additionComp(){
        return this.left.doubleValue() + this.right.doubleValue();
    }

    public double produitComp(){
        return this.left.doubleValue() * this.right.doubleValue();
    }

    
}

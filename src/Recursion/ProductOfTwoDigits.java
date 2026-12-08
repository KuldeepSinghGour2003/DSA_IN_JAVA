package Recursion;

public class ProductOfTwoDigits {
    static int ProductOfTwoDigits(int p,int q){
        if(q==0)
            return 1;
        return  ProductOfTwoDigits(p,q-1)*p;
    }
    public static void main(String[]args){
        int p=2;
        int q=3;
        System.out.printf("Product of %d raised to %d is : %d" ,p,q,ProductOfTwoDigits(p,q));
    }
}

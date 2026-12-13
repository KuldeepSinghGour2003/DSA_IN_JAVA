package Recursion;

public class SumOfDigits {
//    static int SumOfDigits(int n){
//        if(n>= 0 && n<=9) return n;
//
//        return SumOfDigits(n/10) + n%10;
//    }
//    public static void main(String[]args){
//        int n=1234;
//          System.out.printf("Sum of n %d digits : %d" ,n,SumOfDigits(n));
//    }

    static int NumberofDigits(int n) {
        if (n == 0) return 0;

        return    1 + NumberofDigits(n / 10 );


    }
    public static void main(String[]args){
        int n=1234;
          System.out.printf("Number of Digits in %d : %d" ,n,NumberofDigits(n));
    }

    }

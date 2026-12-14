package Recursion;

import java.util.Scanner;

public class ToFindGCD {

//    static int iterativeGCD(int x,int y){
//        while(x % y !=0){
//            int rem = x%y;
//            x = y;
//            y = rem;
//        }
//        return y;
//
//    }
     static int GCD(int x,int y){
        if(y == 0) return x;

        return GCD(y,x%y);    //By Eculid's Algorithm
     }



    public static void main(String[] args) {
        System.out.println("Enter the Number for which we find GCD:");
        Scanner sc = new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
      //  System.out.printf("GCD of %d and %d is:%d\n",x,y,iterativeGCD(x,y));

        System.out.printf("GCD of %d and %d is:%d",x,y,GCD(x,y));
    }
}

package Recursion;

import java.util.Scanner;

public class MultiplesOfDigits {
    static void printMultiples(int n,int p){
        if(p==0) return ;
        printMultiples(n,p-1);
        System.out.println(n*p);
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number:");
        int n = sc.nextInt();
        int k = sc.nextInt();
        printMultiples(n,k);

    }
}

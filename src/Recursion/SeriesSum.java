package Recursion;

import java.util.Scanner;

public class SeriesSum {
    static int sumofSeries(int n){
        if(n==0) return 0;
        if(n%2==0){
            return sumofSeries(n-1) - n;
        }else{
            return sumofSeries(n-1) + n;
        }
    }

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number:");
        int n = sc.nextInt();

        System.out.println("The Sum of Series is :" + sumofSeries(5));

    }
}


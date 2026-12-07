package Recursion;

import java.util.Scanner;

public class PrintNaturalNum {
    public static void printIncrease(int n){
            //Base Case
            if(n == 1){
                System.out.println(1);
                return;
            }

            printIncrease(n-1);   //Recursive Case
            System.out.println(n);    // Self Work
        }

        public static void printDecrease(int n){
            if(n == 1){
                System.out.println(1);
                return;
            }
            System.out.println(n);

            printDecrease(n-1);
        }
        public static void main(String[]args){
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the number of Natural Number:");

            int n = sc.nextInt();
            //printIncrease(n);
            printDecrease(n);


        }
    }


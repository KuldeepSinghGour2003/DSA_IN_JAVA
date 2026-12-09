package Recursion;

import java.util.Scanner;

public class RecursionOnString {
    static String removeOccurances(String s,int idx){
        //Base Case
        if(idx==s.length()) return "";
        char currChar = s.charAt(idx);
        //Recursive Case
        String restString = removeOccurances(s,idx+1);

      //  char currChar = s.charAt(idx);
        //Self work
        if(currChar != 'a') {
            return currChar + restString;
        }else{
            return restString;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.nextLine();
        System.out.println(removeOccurances(s,0));


    }
}

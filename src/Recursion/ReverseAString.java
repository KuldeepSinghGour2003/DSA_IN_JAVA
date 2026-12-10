package Recursion;

import java.util.Scanner;

public class ReverseAString {

    static String ReverseACharacterOfString(String s,int idx){
        if(idx==s.length()) return "";

        String restChar = ReverseACharacterOfString(s,idx+1);
        return restChar + s.charAt(idx);
    }
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.nextLine();
        System.out.println(ReverseACharacterOfString(s,0));
    }
}

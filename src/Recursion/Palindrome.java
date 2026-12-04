package Recursion;

import java.util.Scanner;

public class Palindrome {

    static boolean isPalindrome(String s,int l,int r){
        if(l>=r) return true;

        return (s.charAt(l)==s.charAt(r) && isPalindrome(s,l+1,r-1));
    }


//    static String ReverseACharacterOfString(String s,int idx){
//        if(idx==s.length()) return "";
//
//        String restChar = ReverseACharacterOfString(s,idx+1);
//        return restChar + s.charAt(idx);
//    }
//    public static void main(String[] args) {
//        Scanner sc  = new Scanner(System.in);
//        System.out.println("Enter the String:");
//        String s = sc.nextLine();
//        String rev = ReverseACharacterOfString(s,0);
//        if(rev.equals(s)){
//            System.out.printf("%s is a Palindrome!",s);
//        }else{
//            System.out.printf("%s is not a Palindrome",s);
//        }
//    }



public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.nextLine();
        System.out.println(isPalindrome(s,0,s.length()-1));
}

}

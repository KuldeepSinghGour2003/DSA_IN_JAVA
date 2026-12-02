package Recursion;

public class KeypadKeyCombination {
    static void Combination(String dig,String[] kp,String result){
        if (dig.length() == 0) {

            System.out.print(result + " ");
            return;
        }
        int currNum = dig.charAt(0) - '0';
        String currChoices = kp[currNum];
        for(int i=0;i < currChoices.length();i++){
            Combination(dig.substring(1),kp,result+currChoices.charAt(i));
        }
    }
    public static void main(String[] args) {
    String dig = "253";

    String[] kp = { "", "","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    Combination(dig,kp,"");
    }
}

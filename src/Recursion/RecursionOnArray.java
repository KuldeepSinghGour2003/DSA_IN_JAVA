package Recursion;

public class RecursionOnArray {

    static int SumOfArray(int[] arr,int idx){
        //Base Case
        if(idx==arr.length) return 0;
        // Recursive Case
        int smallSum = SumOfArray(arr,idx+1);
        //Self Work
        return smallSum + arr[idx];
    }

    static int maxElement(int[]arr , int idx){
        if(idx==arr.length-1) return arr[idx];

        int smallwork = maxElement(arr,idx+1);

        return   Math.max(arr[idx],smallwork);
    }

    public static void main(String[] args) {

        int[] arr = {1,2,98,99498};
        System.out.println("Sum of an Array is:" + SumOfArray(arr,0));
        System.out.println("Maximum element from given array:" + maxElement(arr,0));
    }
}

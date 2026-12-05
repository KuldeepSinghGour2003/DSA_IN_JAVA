package Recursion;

import java.util.ArrayList;

public class PrintArrayList {

    static ArrayList<Integer> findAllIndices(int[] arr,int target,int n,int idx){

        ArrayList<Integer> ans = new ArrayList<>();
        if(idx>=n ){
            return ans;
        }
        if(arr[idx]==target){
            ans.add(idx);
        }

        ArrayList<Integer> restAns = findAllIndices(arr,target,n,idx+1);
        ans.addAll(restAns);

        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,2,3,4,8,9,9,9};
        int target = 2;
        int n = arr.length;
        ArrayList<Integer>  ans = findAllIndices(arr,target,n,0);
        System.out.println("ArrayList of Indices where target is found:");
        for(Integer i:ans)
        {
            System.out.print("," + i +" ");
        }


    }
}

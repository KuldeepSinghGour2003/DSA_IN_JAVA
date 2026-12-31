package Hashset;

import java.util.HashSet;

public class DistinctElement {
    public static int distinct(int arr[]){
        HashSet<Integer> set = new HashSet<>();
        for(int ele: arr) {
            set.add(ele);
        }
            return set.size();

    }
    public static void main(String[] args) {
       int []arr = {2,3,6,5,3,2,4,3,2,2,9,8};
       int element  = distinct(arr);
        System.out.println("Distinct Element are:"+ element);
    }
}

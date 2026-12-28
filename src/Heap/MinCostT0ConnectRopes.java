package Heap;

import java.util.PriorityQueue;

public class MinCostT0ConnectRopes {

    public static int minCost(int []nums){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i=0;i<nums.length;i++){
            pq.add(nums[i]);
        }
        int sum=0;
        while(pq.size()>1) {
             int first = pq.remove();
             int second  = pq.remove();
            int cost = first + second;
            sum +=cost;
            pq.add(cost);
        }
        return sum;

    }
    public static void main(String[]args){
        int []arr = {2,6,5,3,9,8,1,4,7};
        int result = minCost(arr);
        System.out.println("Smallest Element is:" + result);
    }
}

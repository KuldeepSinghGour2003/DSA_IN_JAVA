package Heap;

import java.util.Collections;
import java.util.PriorityQueue;

public class KthSmallestElement {

        public static int kthsmallest ( int[] arr, int k){
            PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
            for (int ele : arr) {
                pq.add(ele);
                if (pq.size() > k){
                    pq.remove();
                }
            }
            return pq.peek();
        }
        public static void main(String[]args){
            int []arr = {2,6,5,3,9,8,1,4,7};
            int k = 4;
            int result = kthsmallest(arr,k);
            System.out.println("Smallest Element is:" + result);
        }
    }



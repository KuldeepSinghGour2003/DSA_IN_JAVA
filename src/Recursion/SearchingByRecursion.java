package Recursion;

public class SearchingByRecursion {
    static boolean searchInArray(int[] arr,int target,int n, int idx){
        if(idx>= n)  return false;

        if(arr[idx]==target) return true;

        if(searchInArray(arr,target,n,idx+1)){
            return true;
        }else{
            return false;
        }

    }
      //static int findIndices(int[] arr,int target,int n,int idx){
//        if(idx>=n) return -1;
//
//        if(arr[idx]==target){
//            return idx;
//        }
//        return findIndices(arr,target,n,idx+1);
//    }
//        static void findAllIndices(int[] arr,int target,int n,int idx){
//            if(idx>=n) return ;
//
//            if(arr[idx]==target){
//                System.out.println(idx);
//            }
//            findAllIndices(arr,target,n,idx+1);
//        }
    public static void main(String[] args) {
        int[] arr = {1,2,5,4,8,9};
        int target = 9;
        if(searchInArray(arr,target,arr.length,0)){
            System.out.println("Element is Found!");
        }else{
            System.out.println("Element is not found!");
        }

//        int[] arr = {1,2,2,3,4,8,9,9,9};
//        int target = 2;
//        int n = arr.length;
//        System.out.println("Indice of target is  ;" + findIndices(arr,target,n,0));
//        findAllIndices(arr,target,n,0);

    }
}

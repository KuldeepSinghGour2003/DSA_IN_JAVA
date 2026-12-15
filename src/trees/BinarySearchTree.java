package trees;

import java.util.ArrayList;

public class BinarySearchTree {
    public  static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data= data;
        }
    }
    public static void inorder(Node root,ArrayList<Integer> arr){
        if(root==null) return ;
        inorder(root.left,arr);
        arr.add(root.data);
        inorder(root.right,arr);

    }
    public static boolean isBST(Node root,ArrayList<Integer> arr){
        inorder(root,arr);

        for(int i=0;i<arr.size()-1;i++){
            if(arr.get(i)>arr.get(i+1))  return false;
        }
        return true;
    }

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        Node root = new Node(4);
        root.left = new Node(2);
        root.right = new Node(6);

        root.left.left = new Node(1);
        root.left.right = new Node(3);

        root.right.left = new Node(5);
        root.right.right = new Node(7);
        System.out.println(isBST(root,arr));
    }
}

package trees;

import java.util.ArrayList;

public class SmallestElementInBinarySearhTree {
    public static class Node {
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val = val;
        }

        public static void inOrder(Node root, ArrayList<Integer> arr) {// InOrder Traversal

            if (root == null) return;
            inOrder(root.left, arr);
            arr.add(root.val);
            inOrder(root.right, arr);
            //System.out.println();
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
            inOrder(root, arr);
            System.out.println("Kth Smallest Element of Binary Search Tree is:" + arr.get(2));
        }
    }
}

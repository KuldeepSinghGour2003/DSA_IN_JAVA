package Heap;

import trees.TreeTraversing;

import java.util.ArrayList;

public class BSTtoSpecialMaxHeap {
    static int idx;

    public static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
        }

        public static void convertToMaxHeap(Node root) {
            idx = 0;
            ArrayList<Integer> in = new ArrayList<>();
            inorder(root, in);
            postorder(root, in);
        }

        private static void inorder(Node root, ArrayList<Integer> in) {
            if (root == null) return;
            inorder(root.left, in);
            in.add(root.data);
            inorder(root.right, in);
        }

        private static void postorder(Node root, ArrayList<Integer> in) {
            if (root == null) return;
            postorder(root.left, in);
            postorder(root.right, in);
            root.data = in.get(idx++);
        }

        public static void main(String[] args) {
            Node root = new Node(1);
            Node a = new Node(2);
            Node b = new Node(3);
            root.left = a;
            root.right = b;
            Node c = new Node(4);
            Node d = new Node(5);
            a.left = c;
            a.right = d;
            Node e = new Node(6);
            Node f = new Node(7);
            b.left = e;
            b.right = f;
//            preOrder(root);
//            System.out.println();
            convertToMaxHeap(root);
            System.out.println();
        }

    }
}

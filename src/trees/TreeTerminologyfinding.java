package trees;

public class TreeTerminologyfinding {
    public static class Node{
        int val;
        Node left;
        Node right;

        public Node(int val) {
            this.val= val;
        }
    }

    public static int size(Node root) {
        if (root == null) return 0;
        return 1+size(root.left) +size(root.right);

    }

    public static int sum(Node root){
        if (root == null) return 0;
       return root.val+sum(root.left)+sum(root.right);
    }

    public static int max(Node root){
        if (root == null) return Integer.MIN_VALUE;
       return Math.max(root.val ,Math.max(max(root.left),max(root.right)));
    }

    public static int height(Node root){
        if(root==null) return 0;
        if(root.left == null && root.right==null) return 0;
        return 1+Math.max(height(root.left),height(root.right));
    }

    public static void main(String[] args) {
        Node root = new Node(-10);
        Node a = new Node(-20);
        Node b = new Node(-30);
        root.left=a;
        root.right =b;
        Node c = new Node(-40);
        Node d = new Node(-50);
        a.left = c;
        a.right = d;
        Node e = new Node(-60);
       // Node f = new Node(-9);
        b.left = e;
       // b.right = f;

        System.out.println(size(root));
        System.out.println(sum(root));
        System.out.println(max(root));
        System.out.println(height(root));


    }

}

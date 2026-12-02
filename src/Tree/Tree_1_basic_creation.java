package Tree;
//Java me class ka naam data type ki tarah use hota hai.
class Node{
    int data;
    Node  left;
    Node right;
    Node(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
public class Tree_1_basic_creation {
    static void main(String[] args) {
//           1
//         /   \
//        2     3
//       / \   / \
//      4   5 6   7
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        System.out.println("size = " +size(root));
        System.out.println("sum = "+ sum(root));
        System.out.println("max = "+Max(root));
        System.out.println("level = "+level(root));

    }
    //size of binary tree or total no of node in binary tree
    private static int size(Node root){
        if(root == null) return 0;
        return 1 + size(root.left) + size(root.right);
    }

    //sum of its node in binary tree
    private static int sum(Node root){
        if(root == null)return 0;
        return root.data + sum(root.left)+sum(root.right);
    }

    //Max node in binary tree

    private static int Max(Node root){
        if(root == null) return Integer.MIN_VALUE;
        return Math.max(root.data,Math.max(Max(root.left),Max(root.right)));

    }

    // level or height of binary tree

    private static int level(Node root){
        if(root == null) return 0;
        return 1 + Math.max(level(root.left),level(root.right));
    }
}

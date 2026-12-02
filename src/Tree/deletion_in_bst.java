package Tree;
import java.util.*;
public class deletion_in_bst {

    static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data +" ");
        inorder(root.right);
    }

    static Node deleteNode(Node root, int target) {

        if (root == null) return null;


        if (target > root.data) {
            root.right = deleteNode(root.right, target);
        }
        else if (target < root.data) {
            root.left = deleteNode(root.left, target);
        } else {
            if (root.left == null && root.right == null) {
                return null;
            }
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            Node pred = root.left;
            while (pred.right != null) pred = pred.right;
            root.left = deleteNode(root.left, pred.data);
            pred.left = root.left;
            pred.right = root.right;
            return pred;
        }
        return root;

    }


    static void main(String[] args) {

        Node root = new Node(4);
        root.left = new Node(2);
        root.right = new Node(6);
        root.left.left = new Node(1);
        root.left.right = new Node(3);
        root.right.left = new Node(5);
        root.right.right = new Node(7);
        root =deleteNode(root, 5);
        inorder(root);
    }
}


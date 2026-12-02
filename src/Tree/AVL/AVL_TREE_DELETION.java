package Tree.AVL;
import java.util.*;
import java.util.Scanner;

class AVLNode {
    int data;
    AVLNode left, right;
    int ht;
}

class AVLTree {

    AVLNode root;

    AVLTree() {
        root = null;
    }

    // Create Node
    AVLNode createNode(int item) {
        AVLNode temp = new AVLNode();

        temp.data = item;
        temp.left = null;
        temp.right = null;
        temp.ht = 1;

        return temp;
    }

    // Preorder Traversal
    void preorder(AVLNode root) {

        // INCOMPLETE: Write your code here
        if(root ==  null) return ;
        System.out.print(root.data +" ");
        preorder(root.left);
        preorder(root.right);

    }


    // Delete Node
    AVLNode deleteNode(AVLNode root, int ele) {

        if(root == null)
            return null;

        else if(ele > root.data){
            root.right = deleteNode(root.right,ele);
        }
         else if( ele < root.data){
             root.left = deleteNode(root.left,ele);

        }
         else{
             if(root.left == null &&  root.right == null) return null;

            else if(root.left == null) return root.right;
            else if(root.right == null) return root.left;

            AVLNode temp =  root.left;
            while(temp.right !=  null) temp = temp.right;
            root.data = temp.data;

            root.left = deleteNode(root.left, temp.data);

        }
        if (root == null)
            return root;

         root.ht = 1 + Math.max(height(root.right),height(root.left));
         int b  = balanceFactor(root);

         if(b>1 && balanceFactor(root.left)>= 0){
             return rotateRight(root);
         }
         if(b> 1 && balanceFactor(root.left) <0){
             root.left = rotateLeft(root.left);
             return rotateRight(root);
         }

        if(b<-1 && balanceFactor(root.right)<= 0){
            return rotateLeft(root);
        }
        if(b<-1 && balanceFactor(root.right) >0){
            root.right = rotateRight(root.right);
            return rotateLeft(root);
        }
        return root;

    }

    // Height
    int height(AVLNode root) {
        if (root == null)
            return 0;

        return root.ht;
    }

    // Maximum
    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // Right Rotation
    AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left;
        AVLNode temp = x.right;

        x.right = y;
        y.left = temp;

        y.ht = max(height(y.left), height(y.right)) + 1;
        x.ht = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    // Left Rotation
    AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right;
        AVLNode temp = y.left;

        y.left = x;
        x.right = temp;

        x.ht = max(height(x.left), height(x.right)) + 1;
        y.ht = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // Balance Factor
    int balanceFactor(AVLNode root) {
        if (root == null)
            return 0;

        return height(root.left) - height(root.right);
    }

    // Insert Node
    AVLNode insertNode(AVLNode root, int x) {

        if (root == null) {
            System.out.println("Successfully inserted.");
            return createNode(x);
        }

        if (x < root.data)
            root.left = insertNode(root.left, x);

        else if (x > root.data)
            root.right = insertNode(root.right, x);

        else {
            System.out.println("Element " + x + " already exists in the AVL tree.");
            return root;
        }

        if (root == null)
            return root;

        root.ht = 1 + max(height(root.left), height(root.right));

        int balance = balanceFactor(root);

        // Left Left Case
        if (balance > 1 && x < root.left.data)
            return rotateRight(root);

        // Left Right Case
        if (balance > 1 && x > root.left.data) {
            root.left = rotateLeft(root.left);
            return rotateRight(root);
        }

        // Right Right Case
        if (balance < -1 && x > root.right.data)
            return rotateLeft(root);

        // Right Left Case
        if (balance < -1 && x < root.right.data) {
            root.right = rotateRight(root.right);
            return rotateLeft(root);
        }

        return root;
    }
}

// Main Class
public class AVL_TREE_DELETION {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AVLTree avl = new AVLTree();

        while (true) {

            System.out.println("\n1.Insert 2.Delete 3.Preorder Traversal 4.Exit");
            System.out.print("Enter your option: ");

            int op = sc.nextInt();

            switch (op) {

                case 1:
                    System.out.print("Enter an element to be inserted: ");
                    int x = sc.nextInt();

                    avl.root = avl.insertNode(avl.root, x);
                    break;

                case 2:
                    System.out.print("Enter an element to be deleted: ");
                    x = sc.nextInt();

                    avl.root = avl.deleteNode(avl.root, x);
                    break;

                case 3:
                    if (avl.root == null) {
                        System.out.println("AVL Tree is empty.");
                    } else {
                        System.out.print("Elements of the tree (pre-order traversal): ");
                        avl.preorder(avl.root);
                        System.out.println();
                    }
                    break;

                case 4:
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}

package Tree;
import java.util.Scanner;
    class BSTNode {
        int data;
        BSTNode left, right;
    }

    class BST {
        BSTNode root;

        BST() {
            root = null;
        }

        BSTNode newNode(int ele) {
            BSTNode temp = new BSTNode();
            temp.data = ele;
            temp.left = null;
            temp.right = null;
            return temp;
        }


        BSTNode insertNode(BSTNode root, int ele) {
            if(root == null){
                return newNode(ele);
            }
            if(ele >root.data){
                    root.right = insertNode(root.right,ele);
                }

            else if(ele < root.data){
                root.left = insertNode(root.left,ele);
            }
            return root;
        }

        void inorder(BSTNode root) {
                    if(root == null){
                    return;
                }
                inorder(root.left);
                    System.out.print(root.data+" ");
                inorder(root.right);

            }

        void preorder(BSTNode root) {
            if(root == null){
                return;
            }
            System.out.print(root.data+" ");
            inorder(root.left);

            inorder(root.right);
        }

        void postorder(BSTNode root) {
            if(root == null){
                return;
            }
            inorder(root.left);

            inorder(root.right);
            System.out.print(root.data+" ");

        }
    }

public class insertion_in_bst {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            BST bst = new BST();

            while (true) {
                System.out.println(
                        "1.Insert 2.Inorder Traversal " +
                                "3.Preorder Traversal " +
                                "4.Postorder Traversal 5.Exit"
                );

                System.out.print("Enter your option: ");
                int op = sc.nextInt();

                switch (op) {
                    case 1:
                        System.out.print(
                                "Enter an element to be inserted: "
                        );
                        int x = sc.nextInt();
                        bst.root = bst.insertNode(bst.root, x);
                        break;

                    case 2:
                        if (bst.root == null) {
                            System.out.println(
                                    "Binary Search Tree is empty."
                            );
                        } else {
                            System.out.print(
                                    "Elements of the tree (inorder traversal): "
                            );
                            bst.inorder(bst.root);
                            System.out.println();
                        }
                        break;

                    case 3:
                        if (bst.root == null) {
                            System.out.println(
                                    "Binary Search Tree is empty."
                            );
                        } else {
                            System.out.print(
                                    "Elements of the tree (preorder traversal): "
                            );
                            bst.preorder(bst.root);
                            System.out.println();
                        }
                        break;

                    case 4:
                        if (bst.root == null) {
                            System.out.println(
                                    "Binary Search Tree is empty."
                            );
                        } else {
                            System.out.print(
                                    "Elements of the tree (postorder traversal): "
                            );
                            bst.postorder(bst.root);
                            System.out.println();
                        }
                        break;

                    case 5:
                        sc.close();
                        return;
                }
            }
        }
    }


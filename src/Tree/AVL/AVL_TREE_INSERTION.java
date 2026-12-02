package Tree.AVL;

import org.w3c.dom.CDATASection;

class Node{
    int data,height;
    Node left,right;
    Node(int data){
        this.data = data;
        this.height =1;
    }
}
public class AVL_TREE_INSERTION {

        int height(Node root){
            if(root == null){
                return 0;

            }
            return root.height;
        }

        void inorder(Node root){
            if(root == null){
                return;
            }
            inorder(root.left);
            System.out.println(root.data +" ");
            inorder(root.right);
        }

       int getBalance(Node root){
            if(root == null){
                return 0;
            }
            return height(root.left) - height(root.right);
        }

        Node rightRotate(Node y){
            Node x = y.left;

            Node t = x.right;
            x.right =y;
            y.left = t;

            y.height = 1 + Math.max(height(y.left),height(y.right));
            x.height = 1 + Math.max(height(x.left),height(x.right));
            return x;
        }

        Node leftRotate(Node x){

            Node y = x.right;
            Node t =y.left;
            y.left = x;
            x.right =t;

            x.height = 1 + Math.max(height(x.left),height(x.right));
            y.height = 1 + Math.max(height(y.left),height(y.right));

            return y;
        }
         Node insert(Node root,int val){
            if(root == null){
                return new Node(val);
            }
          if(val > root.data){
                root.right = insert(root.right,val);
            }
            else if(val < root.data){
                root.left = insert(root.left,val);


            }
            else{
                return root;
          }
            root.height =  1+ Math.max(height(root.left),height(root.right));
            return Rotate(root,val);
        }
        private  Node Rotate(Node root,int val){
            int balance = getBalance(root);
            if( balance > 1 && val < root.left.data){
                return rightRotate(root);
            }
            if(balance < -1  && val > root.right.data){
                return leftRotate(root);
            }
            if( balance > 1 && val > root.left.data){
                root.left = leftRotate(root.left);
                return rightRotate(root);
            }
            if(balance <-1 && val < root.right.data)
            {
                root.right = rightRotate(root.right);
                return leftRotate(root);
            }
            return root;
        }

    public static void main(String[] args) {
        AVL_TREE_INSERTION  tree = new AVL_TREE_INSERTION ();
        Node root = null;

        root = tree.insert(root, 30);
        root = tree.insert(root, 20);
        root = tree.insert(root, 10);
        root = tree.insert(root, 25);
        root = tree.insert(root, 40);
        root = tree.insert(root, 50);

        System.out.println("Inorder Traversal:");
        tree.inorder(root);
    }
}
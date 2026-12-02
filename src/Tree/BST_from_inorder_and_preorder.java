package Tree;
import java.util.*;
import javax.swing.tree.TreeNode;

import static Tree.deletion_in_bst.inorder;

public class BST_from_inorder_and_preorder {

    static void main(String[] args) {
        int preorder[] = {1,2,4,5,8,9,3,6,7};
        int inorder[] = {4,2,8,5,9,1,6,3,7};
        int n = preorder.length;
        Node root = buildtree(0,n-1,0,n-1,preorder,inorder);
        inorder(root);
    }
    static Node buildtree(int prelo,int prehi,int inlo,int inhi,int preorder[],int inorder[]){
        if(prelo  > prehi || inlo > inhi) return null;
        int val  = preorder[prelo];
        Node root = new Node(val);
        int r =0;
        for(int  i = inlo;i<= inhi;i++){
            if(inorder[i] == val){
                r = i;
                break;
            }
        }
        int cnt = r - inlo;
                root.left = buildtree(prelo +1,prelo +cnt ,inlo,r-1,preorder,inorder);
                root.right = buildtree(prelo+cnt +1,prehi,r+1,inhi,preorder,inorder);
        return root;
    }
}

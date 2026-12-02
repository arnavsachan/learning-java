package Tree;
import java.util.*;
public class Tree_2_Traversal {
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
        //DFS
//        System.out.print("preorder = ");
//        preorder(root);
//        System.out.println();
//        System.out.print("inorder  = ");
//        Inorder(root);
//        System.out.println();
//        System.out.print("postorder  = ");
//        Postorder(root);
//        System.out.println();
//
//        //BFS
//        System.out.println("BFS Traversal ="+bfs(root));

        //iterative approach
//        System.out.print("iterative apporach of preorder=");
//        Iterative_preorder(root);
//        System.out.println();
//        //Iterative postorder
//        System.out.print ("iterative apporach of postorder = ");
//        ArrayList<Integer> a1 = new ArrayList<>();
//        Iterative_postorder(root,a1);
//        Collections.reverse(a1);
//        System.out.println(a1);

        System.out.println();
        System.out.println("Iterative approach of inorder = ");
        Iterative_inorder(root);

    }

    private static  void Iterative_inorder(Node root){
        Stack <Node>  st = new Stack<>();
        while(true){
            if(root != null){
                st.push(root);
                root = root.left;
            }
            else{
                if(st.isEmpty()) break;
                Node t = st.pop();
                System.out.print(t.data+" ");
                root = t.right;
            }
        }

    }
    private static  void Iterative_postorder(Node root,ArrayList<Integer> arr){
        if(root == null) return;
        Stack <Node> st = new Stack<>();
        st.push(root);
        while(!st.isEmpty()){
            Node t1 = st.pop();
            arr.add(t1.data);
            if(t1.left != null) st.push(t1.left);
            if(t1.right != null) st.push(t1.right);
        }

    }
    private static void Iterative_preorder(Node root) {
        if (root == null) return;

        Stack<Node> st = new Stack<>();
        st.push(root);

        while (!st.isEmpty()) {
            Node top = st.pop();

            System.out.print(top.data + " ");

            if (top.right != null)
                st.push(top.right);

            if (top.left != null)
                st.push(top.left);
        }
    }
    private static void preorder(Node root){
        if(root == null) return;
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    private static  void Inorder(Node root){
        if(root == null) return;
        Inorder(root.left);
        System.out.print(root.data+" ");
        Inorder(root.right);
    }
    private  static  void Postorder(Node root){
        if(root == null)return;
        Postorder(root.left);
        Postorder(root.right);
        System.out.print(root.data+" ");
    }
    private  static List<List<Integer>> bfs(Node root){
        List <List<Integer >> result = new ArrayList<>();
        if(root == null) return result;
        Queue <Node> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            List<Integer> list = new ArrayList<>();
            for(int i =0;i<size;i++){
                Node node = queue.poll();
                list.add(node.data);
                if(node.left != null) queue.offer(node.left);
                if(node.right != null) queue.offer(node.right);

            }
            result.add(list);

        }
        return result;




    }
}

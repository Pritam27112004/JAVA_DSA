import java.util.*;
public class BinaryTree1{

    static class Node{
        int val;
        Node left;
        Node right;
        Node(int v){
            this.val = v;
            this.left = null;
            this.right = null;
        }
    }
    static class BinarryTree{
    static int indx = -1;
    public static Node buildtree(int nodes[]){
        indx++;
        if(nodes[indx]==-1) return null;
        Node newNode = new Node(nodes[indx]);
        newNode.left = buildtree(nodes);
        newNode.right = buildtree(nodes);
        return newNode;
    }
    public static void preorder(Node root){
        if(root == null) return;
    System.out.print(root.val+" ");
    preorder(root.left);
    preorder(root.right);
    }
    public static void inorder(Node root){
        if(root == null) return;
        inorder(root.left);
        System.out.print(root.val+" ");
        inorder(root.right);
    }
    public static void postorder(Node root){
        if(root == null) return ;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }
    public static void level(Node root){
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        while(!q.isEmpty()){
            Node cur = q.poll();
            if(cur == null){
                System.out.println();
                if(q.isEmpty()) break;
                else q.add(null);
            }else{
                System.out.print(cur.val+" ");
                if(cur.left != null) q.add(cur.left);
                if(cur.right != null) q.add(cur.right);
            }
        }
    }
     public static int height(Node root){
        if(root == null) return 0;
        int lh = height(root.left);
        int rh = height(root.right);;
        return Math.max(lh,rh)+1;
     }
     public static int number(Node root){
        if(root == null) return 0;
        int lh = number(root.left);
        int rh = number(root.right);;
        return lh+rh+1;
     }
     public static int sumNode(Node root){
        if(root == null) return 0;
        int lh = sumNode(root.left);
        int rh = sumNode(root.right);;
        return lh+rh+root.val;
     }
     public static int diameter(Node root){
        if(root == null) return 0;
        int ld = diameter(root.left);
        int lh =BinarryTree.height(root.left);
        int rd = diameter(root.right);
        int rh = BinarryTree.height(root.right);
        int self = lh+rh+1;
        return Math.max(self,Math.max(ld,rd));
     }
     public boolean isIdentical(Node root , Node subTree){
         if(root == null && subTree==null) return true;
         if(root == null || subTree == null || root.val != subTree,.val) return false;
         if(!isIdenical(root.left,subTree)) return false;
         if(!isIdentical(root.right,subTree)) return false;
         return true;
         
     }
     public boolean subTree(Node root,Node subTree){
         if(root == null) return false;
         if(root.val == subTree.val){
            if(isIdentical(root,subTree)) return true;
         }

         return subTree(root.left,subTree) ||  subTree(root.right,subTree);
     }

    }
    
    public static void main(String[] args){
        System.out.println("Hello");
        int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinarryTree tree = new BinarryTree();
        Node root = tree.buildtree(nodes);
       // System.out.println(root.val);
        //BinarryTree.preorder(root);
        BinarryTree.level(root);
        System.out.println(BinarryTree.height(root));
        System.out.println(BinarryTree.number(root));
        System.out.println(BinarryTree.sumNode(root));
        System.out.println(BinarryTree.diameter(root));
        
    }
}